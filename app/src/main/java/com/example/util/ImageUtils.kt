package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import android.util.Base64
import android.util.LruCache
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.ByteArrayInputStream
import java.io.File
import java.io.FileOutputStream
import java.util.ArrayDeque
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sqrt

object ImageUtils {

    private val bitmapCache: LruCache<String, Bitmap> = object : LruCache<String, Bitmap>(
        (Runtime.getRuntime().maxMemory() / 1024L / 16L).toInt().coerceIn(2 * 1024, 16 * 1024)
    ) {
        override fun sizeOf(key: String, value: Bitmap): Int = (value.byteCount / 1024).coerceAtLeast(1)
    }

    suspend fun saveCompressedImageFromUri(
        context: Context,
        uri: Uri,
        fileName: String,
        maxSide: Int = 360,
        extraRotationDegrees: Int = 0
    ): String? = withContext(Dispatchers.IO) {
        try {
            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return@withContext null
            val optsBounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, optsBounds)
            var sampleSize = 1
            while (optsBounds.outWidth / sampleSize > maxSide * 2 || optsBounds.outHeight / sampleSize > maxSide * 2) {
                sampleSize *= 2
            }
            val opts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)
                ?: return@withContext null

            val oriented = applyExifOrientation(decoded, readExifOrientation(bytes))
            val rotated = rotateBitmapIfNeeded(oriented, extraRotationDegrees.toFloat())
            val scaled = scaleDown(rotated, maxSide)
            val dir = File(context.filesDir, "images").apply { mkdirs() }
            val safeName = fileName.replace(Regex("[^a-zA-Z0-9._-]"), "_")
            val target = File(dir, safeName)
            FileOutputStream(target).use { out ->
                scaled.compress(Bitmap.CompressFormat.PNG, 95, out)
            }
            if (oriented !== decoded) decoded.recycle()
            if (rotated !== oriented) oriented.recycle()
            if (scaled !== rotated) rotated.recycle()
            scaled.recycle()
            target.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    suspend fun loadBitmapFromUriWithExif(
        context: Context,
        uri: Uri,
        maxSide: Int = 1024
    ): Bitmap? = withContext(Dispatchers.IO) {
        try {
            val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return@withContext null
            val optsBounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, optsBounds)
            var sampleSize = 1
            while (optsBounds.outWidth / sampleSize > maxSide * 2 || optsBounds.outHeight / sampleSize > maxSide * 2) {
                sampleSize *= 2
            }
            val opts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            val decoded = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, opts)
                ?: return@withContext null
            val oriented = applyExifOrientation(decoded, readExifOrientation(bytes))
            if (oriented !== decoded) decoded.recycle()
            val scaled = scaleDown(oriented, maxSide)
            if (scaled !== oriented) oriented.recycle()
            scaled
        } catch (_: Exception) {
            null
        }
    }

    private fun readExifOrientation(bytes: ByteArray): Int {
        return try {
            ByteArrayInputStream(bytes).use { stream ->
                ExifInterface(stream).getAttributeInt(
                    ExifInterface.TAG_ORIENTATION,
                    ExifInterface.ORIENTATION_NORMAL
                )
            }
        } catch (_: Exception) {
            ExifInterface.ORIENTATION_NORMAL
        }
    }

    private fun applyExifOrientation(bitmap: Bitmap, orientation: Int): Bitmap {
        val matrix = Matrix()
        when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> matrix.postRotate(90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> matrix.postRotate(180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> matrix.postRotate(270f)
            ExifInterface.ORIENTATION_FLIP_HORIZONTAL -> matrix.postScale(-1f, 1f)
            ExifInterface.ORIENTATION_FLIP_VERTICAL -> matrix.postScale(1f, -1f)
            ExifInterface.ORIENTATION_TRANSPOSE -> {
                matrix.postRotate(90f)
                matrix.postScale(-1f, 1f)
            }
            ExifInterface.ORIENTATION_TRANSVERSE -> {
                matrix.postRotate(270f)
                matrix.postScale(-1f, 1f)
            }
            else -> return bitmap
        }
        return try {
            Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
        } catch (_: Exception) {
            bitmap
        }
    }

    suspend fun removeBackgroundFloodFill(
        context: Context,
        sourcePath: String,
        outputFileName: String
    ): String? = withContext(Dispatchers.IO) {
        try {
            val srcFile = File(sourcePath)
            if (!srcFile.exists()) return@withContext null
            val raw = BitmapFactory.decodeFile(srcFile.absolutePath) ?: return@withContext null
            val scaled = scaleDown(raw, 360)
            val w = scaled.width
            val h = scaled.height
            val pixels = IntArray(w * h)
            scaled.getPixels(pixels, 0, w, 0, 0, w, h)

            data class Bucket(var count: Int = 0, var r: Long = 0, var g: Long = 0, var b: Long = 0)
            val buckets = HashMap<Int, Bucket>()

            fun sampleEdge(x: Int, y: Int) {
                val p = pixels[y * w + x]
                val a = (p ushr 24) and 0xFF
                if (a <= 24) return
                val r = (p ushr 16) and 0xFF
                val g = (p ushr 8) and 0xFF
                val b = p and 0xFF
                val key = ((r shr 4) shl 8) or ((g shr 4) shl 4) or (b shr 4)
                val bucket = buckets.getOrPut(key) { Bucket() }
                bucket.count++
                bucket.r += r
                bucket.g += g
                bucket.b += b
            }

            for (x in 0 until w) {
                sampleEdge(x, 0)
                if (h > 1) sampleEdge(x, h - 1)
            }
            for (y in 1 until h - 1) {
                sampleEdge(0, y)
                if (w > 1) sampleEdge(w - 1, y)
            }

            val best = buckets.values.maxByOrNull { it.count }
            if (best != null && best.count > 0) {
                val bgR = best.r.toFloat() / best.count
                val bgG = best.g.toFloat() / best.count
                val bgB = best.b.toFloat() / best.count
                val hardTol = 48f
                val softTol = 84f
                val hardDistSq = hardTol * hardTol
                val softDistSq = softTol * softTol

                fun distSq(p: Int): Float {
                    val dr = ((p ushr 16) and 0xFF) - bgR
                    val dg = ((p ushr 8) and 0xFF) - bgG
                    val db = (p and 0xFF) - bgB
                    return dr * dr + dg * dg + db * db
                }

                val visited = BooleanArray(w * h)
                val queue = ArrayDeque<Int>()

                fun trySeed(x: Int, y: Int) {
                    val idx = y * w + x
                    if (visited[idx]) return
                    val p = pixels[idx]
                    val a = (p ushr 24) and 0xFF
                    if (a <= 24 || distSq(p) <= hardDistSq) {
                        visited[idx] = true
                        queue.addLast(idx)
                    }
                }

                for (x in 0 until w) {
                    trySeed(x, 0)
                    if (h > 1) trySeed(x, h - 1)
                }
                for (y in 1 until h - 1) {
                    trySeed(0, y)
                    if (w > 1) trySeed(w - 1, y)
                }

                while (queue.isNotEmpty()) {
                    val idx = queue.removeFirst()
                    val p = pixels[idx]
                    val a = (p ushr 24) and 0xFF
                    if (a > 24 && distSq(p) <= hardDistSq) {
                        pixels[idx] = p and 0x00FFFFFF
                    }
                    val x = idx % w
                    val y = idx / w
                    val neighbors = intArrayOf(
                        if (x > 0) idx - 1 else -1,
                        if (x < w - 1) idx + 1 else -1,
                        if (y > 0) idx - w else -1,
                        if (y < h - 1) idx + w else -1
                    )
                    for (nIdx in neighbors) {
                        if (nIdx == -1 || visited[nIdx]) continue
                        val np = pixels[nIdx]
                        val na = (np ushr 24) and 0xFF
                        val ndSq = distSq(np)
                        if (na <= 24 || ndSq <= hardDistSq) {
                            visited[nIdx] = true
                            queue.addLast(nIdx)
                        } else if (ndSq <= softDistSq) {
                            visited[nIdx] = true
                            val ratio = ((sqrt(ndSq) - hardTol) / (softTol - hardTol)).coerceIn(0f, 1f)
                            val newAlpha = (na * ratio).roundToInt()
                            pixels[nIdx] = (newAlpha shl 24) or (np and 0x00FFFFFF)
                        }
                    }
                }
            }

            val outBitmap = Bitmap.createBitmap(pixels, w, h, Bitmap.Config.ARGB_8888)
            val dir = File(context.filesDir, "images").apply { mkdirs() }
            val target = File(dir, outputFileName)
            FileOutputStream(target).use { out ->
                outBitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
            }
            if (scaled !== raw) raw.recycle()
            scaled.recycle()
            outBitmap.recycle()
            target.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    fun copyFile(context: Context, sourcePath: String, destName: String): String? {
        return try {
            val src = File(sourcePath)
            if (!src.exists()) return null
            val dir = File(context.filesDir, "images").apply { mkdirs() }
            val dest = File(dir, destName)
            src.copyTo(dest, overwrite = true)
            dest.absolutePath
        } catch (_: Exception) {
            null
        }
    }

    fun loadBitmap(path: String): Bitmap? {
        if (path.isBlank()) return null
        bitmapCache.get(path)?.let { cached ->
            if (!cached.isRecycled) return cached
            bitmapCache.remove(path)
        }
        return try {
            val f = File(path)
            if (!f.exists()) null
            else BitmapFactory.decodeFile(f.absolutePath)?.also { decoded ->
                bitmapCache.put(path, decoded)
            }
        } catch (_: Exception) {
            null
        }
    }

    private fun scaleDown(bitmap: Bitmap, maxSide: Int): Bitmap {
        val w = bitmap.width
        val h = bitmap.height
        if (w <= maxSide && h <= maxSide) {
            return if (bitmap.config == Bitmap.Config.ARGB_8888) bitmap
            else bitmap.copy(Bitmap.Config.ARGB_8888, false)
        }
        val ratio = min(maxSide.toFloat() / w, maxSide.toFloat() / h)
        val nw = max(1, (w * ratio).roundToInt())
        val nh = max(1, (h * ratio).roundToInt())
        return Bitmap.createScaledBitmap(bitmap, nw, nh, true)
    }

    fun bitmapToBase64Png(bitmap: Bitmap): String {
        val stream = java.io.ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.PNG, 90, stream)
        return Base64.encodeToString(stream.toByteArray(), Base64.NO_WRAP)
    }

    fun rotateBitmapIfNeeded(bitmap: Bitmap, degrees: Float): Bitmap {
        val norm = ((degrees % 360f) + 360f) % 360f
        if (norm == 0f) return bitmap
        val matrix = Matrix().apply { postRotate(norm) }
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true)
    }
}

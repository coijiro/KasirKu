package com.example.util

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.net.Uri
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.EncodeHintType
import com.google.zxing.MultiFormatReader
import com.google.zxing.RGBLuminanceSource
import com.google.zxing.common.HybridBinarizer
import com.google.zxing.qrcode.QRCodeWriter
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

data class EmvField(val tag: String, val length: Int, val value: String)

data class QrisInfo(
    val merchantName: String,
    val merchantCity: String,
    val nmid: String
)

object QrisUtils {

    fun parseEmvTlv(payload: String): List<EmvField> {
        val str = payload.trim()
        val result = mutableListOf<EmvField>()
        var i = 0
        while (i + 4 <= str.length) {
            val tag = str.substring(i, i + 2)
            val len = str.substring(i + 2, i + 4).toIntOrNull() ?: break
            if (len < 0 || i + 4 + len > str.length) break
            val value = str.substring(i + 4, i + 4 + len)
            result.add(EmvField(tag, len, value))
            i += 4 + len
        }
        return result
    }

    fun extractQrisInfo(payload: String): QrisInfo {
        val fields = parseEmvTlv(payload)
        val map = fields.associate { it.tag to it.value }
        val merchantName = map["59"]?.trim().orEmpty()
        val merchantCity = map["60"]?.trim().orEmpty()
        var nmid = ""
        for (tag in listOf("51", "26", "27", "28", "29", "30")) {
            val subRaw = map[tag] ?: continue
            val sub = parseEmvTlv(subRaw)
            val sub02 = sub.firstOrNull { it.tag == "02" }
            if (sub02 != null && sub02.value.isNotBlank()) {
                nmid = sub02.value.trim()
                break
            }
        }
        return QrisInfo(merchantName, merchantCity, nmid)
    }

    fun crc16Ccitt(str: String): String {
        var crc = 0xFFFF
        for (ch in str) {
            crc = crc xor (ch.code shl 8)
            repeat(8) {
                crc = if ((crc and 0x8000) != 0) {
                    ((crc shl 1) xor 0x1021) and 0xFFFF
                } else {
                    (crc shl 1) and 0xFFFF
                }
            }
        }
        return crc.toString(16).uppercase().padStart(4, '0')
    }

    fun buildDynamicQris(staticPayload: String, amountIdr: Double): String {
        val raw = staticPayload.trim()
        if (raw.isEmpty() || !raw.startsWith("000201")) return raw
        val amt = amountIdr.roundToInt()
        if (amt <= 0) return raw

        val fields = parseEmvTlv(raw).filter { it.tag != "63" && it.tag != "54" }
        val out = StringBuilder()
        var inserted54 = false

        for (f in fields) {
            if (f.tag == "01") {
                out.append("010212")
                continue
            }
            val tagNum = f.tag.toIntOrNull() ?: 0
            if (!inserted54 && (f.tag == "58" || tagNum > 54)) {
                val amtStr = amt.toString()
                out.append("54").append(amtStr.length.toString().padStart(2, '0')).append(amtStr)
                inserted54 = true
            }
            out.append(f.tag).append(f.value.length.toString().padStart(2, '0')).append(f.value)
        }
        if (!inserted54) {
            val amtStr = amt.toString()
            out.append("54").append(amtStr.length.toString().padStart(2, '0')).append(amtStr)
        }

        val withCrcTag = out.append("6304").toString()
        return withCrcTag + crc16Ccitt(withCrcTag)
    }

    fun generateQrBitmap(content: String, sizePx: Int = 512): Bitmap? {
        if (content.isBlank()) return null
        return try {
            val hints = mapOf(
                EncodeHintType.ERROR_CORRECTION to ErrorCorrectionLevel.M,
                EncodeHintType.MARGIN to 2,
                EncodeHintType.CHARACTER_SET to "UTF-8"
            )
            val matrix = QRCodeWriter().encode(content, BarcodeFormat.QR_CODE, sizePx, sizePx, hints)
            val width = matrix.width
            val height = matrix.height
            val pixels = IntArray(width * height)
            for (y in 0 until height) {
                val offset = y * width
                for (x in 0 until width) {
                    pixels[offset + x] = if (matrix.get(x, y)) Color.BLACK else Color.WHITE
                }
            }
            Bitmap.createBitmap(pixels, width, height, Bitmap.Config.ARGB_8888)
        } catch (_: Exception) {
            null
        }
    }

    private val CODE39_MAP = mapOf(
        '0' to "nnnwwnwnn", '1' to "wnnwnnnnw", '2' to "nnwwnnnnw", '3' to "wnwwnnnnn",
        '4' to "nnnwwnnnw", '5' to "wnnwwnnnn", '6' to "nnwwwnnnn", '7' to "nnnwnnwnw",
        '8' to "wnnwnnwnn", '9' to "nnwwnnwnn", 'A' to "wnnnnwnnw", 'B' to "nnwnnwnnw",
        'C' to "wnwnnwnnn", 'D' to "nnnnwwnnw", 'E' to "wnnnwwnnn", 'F' to "nnwnwwnnn",
        'G' to "nnnnnwwnw", 'H' to "wnnnnwwnn", 'I' to "nnwnnwwnn", 'J' to "nnnnwwwnn",
        'K' to "wnnnnnnww", 'L' to "nnwnnnnww", 'M' to "wnwnnnnwn", 'N' to "nnnnwnnww",
        'O' to "wnnnwnnwn", 'P' to "nnwnwnnwn", 'Q' to "nnnnnnwww", 'R' to "wnnnnnwwn",
        'S' to "nnwnnnwwn", 'T' to "nnnnwnwwn", 'U' to "wwnnnnnnw", 'V' to "nwwnnnnnw",
        'W' to "wwwnnnnnn", 'X' to "nwnnwnnnw", 'Y' to "wwnnwnnnn", 'Z' to "nwwnwnnnn",
        '-' to "nwnnnnwnw", '.' to "wwnnnnwnn", ' ' to "nwwnnnwnn", '*' to "nwnnwnwnn"
    )

    data class BarcodeBar(val x: Float, val w: Float)

    data class Code39Layout(val bars: List<BarcodeBar>, val totalWidth: Float)

    fun buildCode39Bars(text: String): Code39Layout {
        val payload = "*${Formatters.sanitizeCode39(text)}*"
        val bars = mutableListOf<BarcodeBar>()
        var cursor = 0f
        for (ch in payload) {
            val pattern = CODE39_MAP[ch] ?: CODE39_MAP.getValue('-')
            for (j in 0 until 9) {
                val w = if (pattern[j] == 'w') 2.6f else 1f
                if (j % 2 == 0) {
                    bars.add(BarcodeBar(cursor, w))
                }
                cursor += w
            }
            cursor += 1f
        }
        return Code39Layout(bars, max(1f, cursor - 1f))
    }

    fun generateCode39Bitmap(text: String, widthPx: Int = 520, heightPx: Int = 96): Bitmap {
        val layout = buildCode39Bars(text)
        val bmp = Bitmap.createBitmap(widthPx, heightPx, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bmp)
        canvas.drawColor(Color.WHITE)
        val paint = android.graphics.Paint().apply {
            color = Color.BLACK
            style = android.graphics.Paint.Style.FILL
            isAntiAlias = false
        }
        val scale = widthPx / layout.totalWidth
        for (bar in layout.bars) {
            val left = bar.x * scale
            val right = (bar.x + bar.w) * scale
            canvas.drawRect(left, 0f, right, heightPx.toFloat(), paint)
        }
        return bmp
    }

    fun decodeQrPayloadFromUri(context: Context, uri: Uri): Result<String> {
        return try {
            val rawBitmap = context.contentResolver.openInputStream(uri)?.use { stream ->
                BitmapFactory.decodeStream(stream)
            } ?: return Result.failure(IllegalArgumentException("Gambar tidak valid"))

            val maxDim = 1000
            val w = rawBitmap.width
            val h = rawBitmap.height
            val bitmap = if (w > maxDim || h > maxDim) {
                val ratio = min(maxDim.toFloat() / w, maxDim.toFloat() / h)
                Bitmap.createScaledBitmap(
                    rawBitmap,
                    max(1, (w * ratio).roundToInt()),
                    max(1, (h * ratio).roundToInt()),
                    true
                )
            } else rawBitmap

            val intArray = IntArray(bitmap.width * bitmap.height)
            bitmap.getPixels(intArray, 0, bitmap.width, 0, 0, bitmap.width, bitmap.height)
            val source = RGBLuminanceSource(bitmap.width, bitmap.height, intArray)
            val binaryBitmap = BinaryBitmap(HybridBinarizer(source))
            val hints = mapOf(
                DecodeHintType.TRY_HARDER to true,
                DecodeHintType.POSSIBLE_FORMATS to listOf(BarcodeFormat.QR_CODE)
            )
            val result = try {
                MultiFormatReader().decode(binaryBitmap, hints)
            } catch (_: Exception) {
                // Retry inverted for dark-background QR codes
                MultiFormatReader().decode(BinaryBitmap(HybridBinarizer(source.invert())), hints)
            }
            val payload = result.text?.trim().orEmpty()
            if (!payload.startsWith("000201")) {
                return Result.failure(IllegalArgumentException("Payload bukan standar QRIS EMVCo (000201)"))
            }
            Result.success(payload)
        } catch (e: Exception) {
            Result.failure(IllegalArgumentException("QR Code tidak terbaca pada gambar"))
        }
    }
}

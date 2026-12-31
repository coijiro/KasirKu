package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.ImageFormat
import android.util.Size
import android.view.Surface
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.Camera
import androidx.camera.core.CameraSelector
import androidx.camera.core.FocusMeteringAction
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.core.resolutionselector.ResolutionSelector
import androidx.camera.core.resolutionselector.ResolutionStrategy
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.ui.icons.PhosphorPack
import com.example.ui.theme.Indigo400
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate900
import com.google.zxing.BarcodeFormat
import com.google.zxing.BinaryBitmap
import com.google.zxing.DecodeHintType
import com.google.zxing.MultiFormatReader
import com.google.zxing.PlanarYUVLuminanceSource
import com.google.zxing.common.GlobalHistogramBinarizer
import com.google.zxing.common.HybridBinarizer
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean

@Composable
fun BarcodeScannerDialog(
    title: String,
    hint: String,
    grantPermLabel: String,
    onResult: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val haptic = LocalHapticFeedback.current

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var cameraError by remember { mutableStateOf<String?>(null) }
    var torchEnabled by remember { mutableStateOf(false) }
    var hasFlashUnit by remember { mutableStateOf(false) }
    var activeCamera by remember { mutableStateOf<Camera?>(null) }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            hasCameraPermission = granted
            if (granted) cameraError = null
        }
    )

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = PureWhite,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = PhosphorPack.Duotone.Barcode,
                            contentDescription = null,
                            tint = Indigo600,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (hasCameraPermission && hasFlashUnit) {
                            IconButton(
                                onClick = {
                                    val next = !torchEnabled
                                    torchEnabled = next
                                    activeCamera?.cameraControl?.enableTorch(next)
                                }
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(CircleShape)
                                        .background(if (torchEnabled) Indigo600 else Color(0xFFF1F5F9)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    TorchBoltIcon(
                                        tint = if (torchEnabled) PureWhite else Slate500,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                        IconButton(onClick = onDismiss) {
                            Icon(
                                PhosphorPack.Bold.X,
                                contentDescription = "Close",
                                tint = Slate500,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1.9f)
                        .heightIn(min = 148.dp, max = 210.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Slate900),
                    contentAlignment = Alignment.Center
                ) {
                    if (hasCameraPermission && cameraError == null) {
                        CameraBarcodePreview(
                            lifecycleOwner = lifecycleOwner,
                            onCameraReady = { cam ->
                                activeCamera = cam
                                hasFlashUnit = cam.cameraInfo.hasFlashUnit()
                                if (torchEnabled && hasFlashUnit) {
                                    cam.cameraControl.enableTorch(true)
                                }
                            },
                            onError = { msg -> cameraError = msg },
                            onDetected = { code ->
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onResult(code)
                            }
                        )
                        ScannerViewfinderOverlay(
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = PhosphorPack.Light.Camera,
                                contentDescription = null,
                                tint = PureWhite.copy(alpha = 0.7f),
                                modifier = Modifier.size(44.dp)
                            )
                            Text(
                                text = cameraError ?: hint,
                                color = PureWhite.copy(alpha = 0.85f),
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
                            if (!hasCameraPermission) {
                                Button(
                                    onClick = { permLauncher.launch(Manifest.permission.CAMERA) },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Indigo600,
                                        contentColor = PureWhite
                                    ),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(grantPermLabel, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Surface(
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .clip(RoundedCornerShape(10.dp))
                                        .clickable { cameraError = null },
                                    color = Indigo600,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "Coba Lagi",
                                        color = PureWhite,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                Text(
                    text = hint,
                    fontSize = 11.5.sp,
                    color = Slate500,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun TorchBoltIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val path = Path().apply {
            moveTo(w * 0.58f, h * 0.08f)
            lineTo(w * 0.22f, h * 0.54f)
            lineTo(w * 0.49f, h * 0.54f)
            lineTo(w * 0.42f, h * 0.92f)
            lineTo(w * 0.78f, h * 0.46f)
            lineTo(w * 0.51f, h * 0.46f)
            close()
        }
        drawPath(path = path, color = tint)
    }
}

@Composable
private fun ScannerViewfinderOverlay(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "scanLaser")
    val laserProgress by infiniteTransition.animateFloat(
        initialValue = 0.08f,
        targetValue = 0.92f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "laserY"
    )

    Canvas(modifier = modifier) {
        val boxW = size.width * 0.84f
        val boxH = size.height * 0.68f
        val left = (size.width - boxW) / 2f
        val top = (size.height - boxH) / 2f
        val right = left + boxW
        val bottom = top + boxH

        // Dim outer area softly so the barcode zone pops
        val scrim = Color.Black.copy(alpha = 0.35f)
        drawRect(scrim, Offset.Zero, androidx.compose.ui.geometry.Size(size.width, top))
        drawRect(scrim, Offset(0f, bottom), androidx.compose.ui.geometry.Size(size.width, size.height - bottom))
        drawRect(scrim, Offset(0f, top), androidx.compose.ui.geometry.Size(left, boxH))
        drawRect(scrim, Offset(right, top), androidx.compose.ui.geometry.Size(size.width - right, boxH))

        // Corner brackets
        val cornerLen = 22.dp.toPx()
        val strokeW = 3.dp.toPx()
        val bracketColor = Indigo400
        // Top-left
        drawLine(bracketColor, Offset(left, top + cornerLen), Offset(left, top), strokeW, StrokeCap.Round)
        drawLine(bracketColor, Offset(left, top), Offset(left + cornerLen, top), strokeW, StrokeCap.Round)
        // Top-right
        drawLine(bracketColor, Offset(right - cornerLen, top), Offset(right, top), strokeW, StrokeCap.Round)
        drawLine(bracketColor, Offset(right, top), Offset(right, top + cornerLen), strokeW, StrokeCap.Round)
        // Bottom-left
        drawLine(bracketColor, Offset(left, bottom - cornerLen), Offset(left, bottom), strokeW, StrokeCap.Round)
        drawLine(bracketColor, Offset(left, bottom), Offset(left + cornerLen, bottom), strokeW, StrokeCap.Round)
        // Bottom-right
        drawLine(bracketColor, Offset(right - cornerLen, bottom), Offset(right, bottom), strokeW, StrokeCap.Round)
        drawLine(bracketColor, Offset(right, bottom), Offset(right, bottom - cornerLen), strokeW, StrokeCap.Round)

        // Subtle animated scan line
        val ly = top + boxH * laserProgress
        drawLine(
            color = Indigo500.copy(alpha = 0.88f),
            start = Offset(left + 10.dp.toPx(), ly),
            end = Offset(right - 10.dp.toPx(), ly),
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

@Composable
private fun CameraBarcodePreview(
    lifecycleOwner: androidx.lifecycle.LifecycleOwner,
    onCameraReady: (Camera) -> Unit,
    onError: (String) -> Unit,
    onDetected: (String) -> Unit
) {
    val context = LocalContext.current
    val view = LocalView.current
    val displayRotation = view.display?.rotation ?: Surface.ROTATION_0
    val previewView = remember {
        PreviewView(context).apply {
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
            scaleType = PreviewView.ScaleType.FILL_CENTER
        }
    }
    val executor = remember { Executors.newSingleThreadExecutor() }
    val delivered = remember { AtomicBoolean(false) }
    var boundCamera by remember { mutableStateOf<Camera?>(null) }

    val reader = remember {
        MultiFormatReader().apply {
            setHints(
                mapOf(
                    DecodeHintType.POSSIBLE_FORMATS to listOf(
                        BarcodeFormat.EAN_13,
                        BarcodeFormat.EAN_8,
                        BarcodeFormat.UPC_A,
                        BarcodeFormat.UPC_E,
                        BarcodeFormat.CODE_128,
                        BarcodeFormat.CODE_39,
                        BarcodeFormat.CODE_93,
                        BarcodeFormat.ITF,
                        BarcodeFormat.CODABAR,
                        BarcodeFormat.QR_CODE,
                        BarcodeFormat.DATA_MATRIX
                    ),
                    DecodeHintType.TRY_HARDER to true,
                    DecodeHintType.CHARACTER_SET to "UTF-8"
                )
            )
        }
    }

    DisposableEffect(lifecycleOwner) {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            try {
                val provider = future.get()
                val hdSelector = ResolutionSelector.Builder()
                    .setResolutionStrategy(
                        ResolutionStrategy(
                            Size(1280, 720),
                            ResolutionStrategy.FALLBACK_RULE_CLOSEST_HIGHER_THEN_LOWER
                        )
                    )
                    .build()

                val preview = Preview.Builder()
                    .setTargetRotation(displayRotation)
                    .setResolutionSelector(hdSelector)
                    .build()
                    .apply {
                        surfaceProvider = previewView.surfaceProvider
                    }

                val analysis = ImageAnalysis.Builder()
                    .setTargetRotation(displayRotation)
                    .setResolutionSelector(hdSelector)
                    .setBackpressureStrategy(ImageAnalysis.STRATEGY_KEEP_ONLY_LATEST)
                    .setOutputImageFormat(ImageAnalysis.OUTPUT_IMAGE_FORMAT_YUV_420_888)
                    .build()

                analysis.setAnalyzer(executor) { imageProxy ->
                    try {
                        if (!delivered.get()) {
                            val decoded = decodeProxy(imageProxy, reader)
                            if (!decoded.isNullOrBlank() && delivered.compareAndSet(false, true)) {
                                ContextCompat.getMainExecutor(context).execute {
                                    onDetected(decoded)
                                }
                            }
                        }
                    } finally {
                        imageProxy.close()
                    }
                }

                provider.unbindAll()
                val cam = provider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    analysis
                )
                boundCamera = cam
                onCameraReady(cam)

                // Kick off center autofocus for macro retail barcode sharpness
                previewView.post {
                    try {
                        if (previewView.width > 0 && previewView.height > 0) {
                            val point = previewView.meteringPointFactory.createPoint(
                                previewView.width / 2f,
                                previewView.height / 2f
                            )
                            val action = FocusMeteringAction.Builder(
                                point,
                                FocusMeteringAction.FLAG_AF or FocusMeteringAction.FLAG_AE
                            )
                                .setAutoCancelDuration(3, TimeUnit.SECONDS)
                                .build()
                            cam.cameraControl.startFocusAndMetering(action)
                        }
                    } catch (_: Exception) {
                    }
                }
            } catch (e: Exception) {
                onError(e.localizedMessage ?: "Kamera tidak tersedia")
            }
        }, ContextCompat.getMainExecutor(context))

        onDispose {
            try {
                boundCamera?.cameraControl?.enableTorch(false)
            } catch (_: Exception) {
            }
            try {
                if (future.isDone) {
                    future.get().unbindAll()
                }
            } catch (_: Exception) {
            }
            executor.shutdownNow()
        }
    }

    AndroidView(
        factory = { previewView },
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(boundCamera) {
                detectTapGestures { offset ->
                    val cam = boundCamera ?: return@detectTapGestures
                    try {
                        val point = previewView.meteringPointFactory.createPoint(offset.x, offset.y)
                        val action = FocusMeteringAction.Builder(
                            point,
                            FocusMeteringAction.FLAG_AF or FocusMeteringAction.FLAG_AE
                        )
                            .setAutoCancelDuration(3, TimeUnit.SECONDS)
                            .build()
                        cam.cameraControl.startFocusAndMetering(action)
                    } catch (_: Exception) {
                    }
                }
            }
    )
}

/**
 * Extracts a tightly packed Y luminance plane (respecting rowStride & pixelStride),
 * rotates it to match the display orientation, and attempts ZXing decoding across:
 * 1. Center crop (matching viewfinder) with HybridBinarizer and GlobalHistogramBinarizer
 * 2. Full rotated frame
 * 3. 90-degree rotated center crop (for vertical barcodes)
 * 4. Inverted center crop (for light-on-dark packaging)
 */
private fun decodeProxy(proxy: ImageProxy, reader: MultiFormatReader): String? {
    if (proxy.format != ImageFormat.YUV_420_888 &&
        proxy.format != ImageFormat.YUV_422_888 &&
        proxy.format != ImageFormat.YUV_444_888
    ) return null

    val width = proxy.width
    val height = proxy.height
    if (width <= 0 || height <= 0) return null

    val plane = proxy.planes[0]
    val buffer = plane.buffer
    val rowStride = plane.rowStride
    val pixelStride = plane.pixelStride

    val tightY = ByteArray(width * height)
    try {
        buffer.rewind()
        if (pixelStride == 1 && rowStride == width) {
            buffer.get(tightY, 0, minOf(tightY.size, buffer.remaining()))
        } else {
            val rowData = ByteArray(rowStride)
            val totalRemaining = buffer.remaining()
            var offset = 0
            for (row in 0 until height) {
                val readLen = if (row < height - 1) rowStride else width
                val available = buffer.remaining()
                if (available <= 0) break
                val toRead = minOf(readLen, available, rowData.size)
                buffer.get(rowData, 0, toRead)
                for (col in 0 until width) {
                    val srcIdx = col * pixelStride
                    if (srcIdx < toRead && offset < tightY.size) {
                        tightY[offset++] = rowData[srcIdx]
                    } else if (offset < tightY.size) {
                        offset++
                    }
                }
                if (offset >= totalRemaining && pixelStride == 1 && rowStride == width) break
            }
        }
    } catch (_: Exception) {
        return null
    }

    val rotation = ((proxy.imageInfo.rotationDegrees % 360) + 360) % 360
    val (yData, w, h) = when (rotation) {
        90 -> Triple(rotateY90CW(tightY, width, height), height, width)
        180 -> Triple(rotateY180(tightY, width, height), width, height)
        270 -> Triple(rotateY270CW(tightY, width, height), height, width)
        else -> Triple(tightY, width, height)
    }

    // 1. Center crop matching the compact horizontal viewfinder strip
    val cropW = (w * 0.90f).toInt().coerceIn(1, w)
    val cropH = (h * 0.65f).toInt().coerceIn(1, h)
    val cropLeft = (w - cropW) / 2
    val cropTop = (h - cropH) / 2

    val croppedSource = PlanarYUVLuminanceSource(yData, w, h, cropLeft, cropTop, cropW, cropH, false)
    tryDecode(croppedSource, reader, useGlobal = false)?.let { return it }
    tryDecode(croppedSource, reader, useGlobal = true)?.let { return it }

    // 2. Full upright frame fallback (large QR or off-center barcode)
    val fullSource = PlanarYUVLuminanceSource(yData, w, h, 0, 0, w, h, false)
    tryDecode(fullSource, reader, useGlobal = false)?.let { return it }

    // 3. Inverted center crop (white bars on dark glossy packaging)
    tryDecode(croppedSource.invert(), reader, useGlobal = false)?.let { return it }

    // 4. 90-degree rotated center crop (bottles/boxes held vertically)
    val rotData = rotateY90CW(yData, w, h)
    val rw = h
    val rh = w
    val rCropW = (rw * 0.80f).toInt().coerceIn(1, rw)
    val rCropH = (rh * 0.60f).toInt().coerceIn(1, rh)
    val rLeft = (rw - rCropW) / 2
    val rTop = (rh - rCropH) / 2
    val rotatedCrop = PlanarYUVLuminanceSource(rotData, rw, rh, rLeft, rTop, rCropW, rCropH, false)
    tryDecode(rotatedCrop, reader, useGlobal = false)?.let { return it }
    tryDecode(rotatedCrop, reader, useGlobal = true)?.let { return it }

    return null
}

private fun tryDecode(
    source: com.google.zxing.LuminanceSource,
    reader: MultiFormatReader,
    useGlobal: Boolean
): String? {
    return try {
        val binarizer = if (useGlobal) GlobalHistogramBinarizer(source) else HybridBinarizer(source)
        reader.decodeWithState(BinaryBitmap(binarizer)).text
    } catch (_: Exception) {
        null
    } finally {
        reader.reset()
    }
}

private fun rotateY90CW(src: ByteArray, width: Int, height: Int): ByteArray {
    val dst = ByteArray(src.size)
    for (y in 0 until height) {
        val srcRow = y * width
        val dstCol = height - 1 - y
        for (x in 0 until width) {
            dst[x * height + dstCol] = src[srcRow + x]
        }
    }
    return dst
}

private fun rotateY180(src: ByteArray, width: Int, height: Int): ByteArray {
    val size = width * height
    val dst = ByteArray(size)
    for (i in 0 until minOf(size, src.size)) {
        dst[size - 1 - i] = src[i]
    }
    return dst
}

private fun rotateY270CW(src: ByteArray, width: Int, height: Int): ByteArray {
    val dst = ByteArray(src.size)
    for (y in 0 until height) {
        val srcRow = y * width
        for (x in 0 until width) {
            dst[(width - 1 - x) * height + y] = src[srcRow + x]
        }
    }
    return dst
}

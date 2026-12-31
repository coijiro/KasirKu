package com.example.ui.components

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.view.Surface
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.ui.icons.PhosphorPack
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo600
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate300
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.util.ImageUtils
import java.io.File

@Composable
fun ProductCameraDialog(
    title: String,
    hint: String,
    grantPermLabel: String,
    galleryLabel: String,
    captureLabel: String,
    onPhotoSelected: (Uri, Int) -> Unit,
    onError: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val view = LocalView.current
    val displayRotation = view.display?.rotation ?: Surface.ROTATION_0

    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) ==
                PackageManager.PERMISSION_GRANTED
        )
    }
    var isCapturing by remember { mutableStateOf(false) }
    var capturedUri by remember { mutableStateOf<Uri?>(null) }
    var previewBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var rotationDegrees by remember { mutableIntStateOf(0) }
    var isLoadingPreview by remember { mutableStateOf(false) }

    val imageCapture = remember(displayRotation) {
        ImageCapture.Builder()
            .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
            .setTargetRotation(displayRotation)
            .build()
    }

    val permLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted -> hasCameraPermission = granted }
    )

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            if (uri != null) {
                capturedUri = uri
                rotationDegrees = 0
            }
        }
    )

    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    LaunchedEffect(capturedUri) {
        val uri = capturedUri
        if (uri == null) {
            previewBitmap = null
            isLoadingPreview = false
            return@LaunchedEffect
        }
        isLoadingPreview = true
        val bmp = ImageUtils.loadBitmapFromUriWithExif(context, uri, maxSide = 1024)
        if (bmp != null) {
            previewBitmap = bmp
        } else {
            capturedUri = null
            onError()
        }
        isLoadingPreview = false
    }

    val triggerCapture = {
        if (hasCameraPermission && !isCapturing) {
            isCapturing = true
            try {
                imageCapture.targetRotation = view.display?.rotation ?: displayRotation
                val dir = File(context.cacheDir, "camera_photos").apply { mkdirs() }
                val file = File(dir, "photo_${System.currentTimeMillis()}.jpg")
                val outputOptions = ImageCapture.OutputFileOptions.Builder(file).build()
                imageCapture.takePicture(
                    outputOptions,
                    ContextCompat.getMainExecutor(context),
                    object : ImageCapture.OnImageSavedCallback {
                        override fun onImageSaved(outputFileResults: ImageCapture.OutputFileResults) {
                            isCapturing = false
                            try {
                                val uri = FileProvider.getUriForFile(
                                    context,
                                    "${context.packageName}.fileprovider",
                                    file
                                )
                                rotationDegrees = 0
                                capturedUri = uri
                            } catch (_: Exception) {
                                onError()
                            }
                        }

                        override fun onError(exception: ImageCaptureException) {
                            isCapturing = false
                            onError()
                        }
                    }
                )
            } catch (_: Exception) {
                isCapturing = false
                onError()
            }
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
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = PhosphorPack.Duotone.Camera,
                            contentDescription = null,
                            tint = Indigo600,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Slate900)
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

                // Preview / Review Container
                val animatedRotation by animateFloatAsState(
                    targetValue = rotationDegrees.toFloat(),
                    animationSpec = tween(durationMillis = 180),
                    label = "photoRotate"
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Slate900),
                    contentAlignment = Alignment.Center
                ) {
                    if (capturedUri != null) {
                        when {
                            isLoadingPreview -> {
                                CircularProgressIndicator(color = PureWhite, strokeWidth = 2.5.dp)
                            }
                            previewBitmap != null -> {
                                val bmp = previewBitmap!!
                                Image(
                                    bitmap = bmp.asImageBitmap(),
                                    contentDescription = title,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .graphicsLayer {
                                            rotationZ = animatedRotation
                                        }
                                )
                                // Angle badge when rotated
                                val displayAngle = ((rotationDegrees % 360) + 360) % 360
                                if (displayAngle != 0) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(10.dp)
                                            .background(Color.Black.copy(alpha = 0.6f), CircleShape)
                                            .padding(horizontal = 10.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            text = "$displayAngle°",
                                            color = PureWhite,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    } else if (hasCameraPermission) {
                        ProductCameraPreview(
                            lifecycleOwner = lifecycleOwner,
                            imageCapture = imageCapture,
                            displayRotation = displayRotation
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
                                text = hint,
                                color = PureWhite.copy(alpha = 0.85f),
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center
                            )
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
                        }
                    }
                }

                // Controls
                if (capturedUri != null) {
                    // Review & Rotate controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                capturedUri = null
                                previewBitmap = null
                                rotationDegrees = 0
                            },
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Slate200),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = PureWhite,
                                contentColor = Slate700
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("camera_retake_button")
                        ) {
                            Text("Ulang", fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                        }

                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    rotationDegrees = (rotationDegrees + 90) % 360
                                }
                                .testTag("camera_rotate_button"),
                            shape = RoundedCornerShape(12.dp),
                            color = Indigo50,
                            border = BorderStroke(1.dp, Indigo200)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                RotateClockwiseIcon(
                                    tint = Indigo600,
                                    modifier = Modifier.size(21.dp)
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val uri = capturedUri ?: return@Button
                                onPhotoSelected(uri, ((rotationDegrees % 360) + 360) % 360)
                            },
                            enabled = previewBitmap != null && !isLoadingPreview,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Indigo600,
                                contentColor = PureWhite
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("camera_confirm_button")
                        ) {
                            Text("Gunakan", fontWeight = FontWeight.Bold, fontSize = 12.5.sp)
                        }
                    }
                } else {
                    // Live camera bottom controls: Rotate quick hint (left), Capture (center), Gallery (right)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Spacer(modifier = Modifier.size(48.dp))

                        // Center Capture Shutter Button
                        val shutterInteraction = remember { MutableInteractionSource() }
                        val shutterPressed by shutterInteraction.collectIsPressedAsState()
                        val shutterScale by animateFloatAsState(
                            targetValue = if (shutterPressed) 0.92f else 1f,
                            animationSpec = tween(durationMillis = 120),
                            label = "shutterScale"
                        )
                        val captureEnabled = hasCameraPermission && !isCapturing

                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .graphicsLayer {
                                    scaleX = shutterScale
                                    scaleY = shutterScale
                                }
                                .clip(CircleShape)
                                .border(
                                    width = 3.dp,
                                    color = if (captureEnabled) Indigo600 else Slate300,
                                    shape = CircleShape
                                )
                                .padding(5.dp)
                                .clip(CircleShape)
                                .background(if (captureEnabled) Indigo600 else Slate200)
                                .clickable(
                                    enabled = captureEnabled,
                                    interactionSource = shutterInteraction,
                                    indication = ripple(bounded = true, color = PureWhite.copy(alpha = 0.35f)),
                                    onClick = triggerCapture
                                )
                                .testTag("camera_capture_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isCapturing) {
                                CircularProgressIndicator(
                                    color = PureWhite,
                                    strokeWidth = 2.5.dp,
                                    modifier = Modifier.size(22.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = PhosphorPack.Fill.Camera,
                                    contentDescription = captureLabel,
                                    tint = if (captureEnabled) PureWhite else Slate500,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }

                        // Right Gallery Icon Button (zero-permission Photo Picker)
                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable(
                                    onClick = {
                                        galleryLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    }
                                )
                                .testTag("camera_gallery_button"),
                            shape = CircleShape,
                            color = Indigo50,
                            border = BorderStroke(1.dp, Indigo200)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = PhosphorPack.Regular.Images,
                                    contentDescription = galleryLabel,
                                    tint = Indigo600,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RotateClockwiseIcon(
    tint: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val stroke = 2.dp.toPx()
        // Circular arc sweeping ~270 degrees ending top-right
        drawArc(
            color = tint,
            startAngle = -55f,
            sweepAngle = 295f,
            useCenter = false,
            topLeft = Offset(w * 0.14f, h * 0.14f),
            size = Size(w * 0.72f, h * 0.72f),
            style = Stroke(width = stroke, cap = StrokeCap.Round)
        )
        // Arrow head at top-right of the arc
        val arrow = Path().apply {
            moveTo(w * 0.62f, h * 0.10f)
            lineTo(w * 0.80f, h * 0.24f)
            lineTo(w * 0.58f, h * 0.31f)
        }
        drawPath(
            path = arrow,
            color = tint,
            style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    }
}

@Composable
private fun ProductCameraPreview(
    lifecycleOwner: androidx.lifecycle.LifecycleOwner,
    imageCapture: ImageCapture,
    displayRotation: Int
) {
    val context = LocalContext.current
    val previewView = remember {
        PreviewView(context).apply {
            implementationMode = PreviewView.ImplementationMode.COMPATIBLE
            scaleType = PreviewView.ScaleType.FILL_CENTER
        }
    }

    DisposableEffect(lifecycleOwner, displayRotation) {
        val future = ProcessCameraProvider.getInstance(context)
        future.addListener({
            try {
                val provider = future.get()
                val preview = Preview.Builder()
                    .setTargetRotation(displayRotation)
                    .build()
                    .apply {
                        surfaceProvider = previewView.surfaceProvider
                    }
                provider.unbindAll()
                provider.bindToLifecycle(
                    lifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    imageCapture
                )
            } catch (_: Exception) {
            }
        }, ContextCompat.getMainExecutor(context))

        onDispose {
            try {
                if (future.isDone) {
                    future.get().unbindAll()
                }
            } catch (_: Exception) {
            }
        }
    }

    AndroidView(
        factory = { previewView },
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    )
}

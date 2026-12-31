package com.example.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object PhosphorFill {
    val Barcode: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Barcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 40f)
                lineTo(32f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                lineTo(24f, 208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(232f, 48f)
                arcTo(8f, 8f, 0f, false, false, 224f, 40f)
                close()
                moveTo(40f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                lineTo(80f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                lineTo(56f, 72f)
                lineTo(56f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(80f, 200f)
                lineTo(48f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                lineTo(40f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(24f)
                lineTo(80f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveTo(104f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(88f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(136f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(120f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(160f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                lineTo(152f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 160f, 160f)
                close()
                moveTo(216f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(176f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                lineTo(200f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(216f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(200f, 72f)
                lineTo(176f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
            }
        }.build()
    }
    val Camera: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Camera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(208f, 56f)
                lineTo(180.28f, 56f)
                lineTo(166.65f, 35.56f)
                arcTo(8f, 8f, 0f, false, false, 160f, 32f)
                lineTo(96f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -6.65f, 3.56f)
                lineTo(75.71f, 56f)
                lineTo(48f, 56f)
                arcTo(24f, 24f, 0f, false, false, 24f, 80f)
                lineTo(24f, 192f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                lineTo(208f, 216f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                lineTo(232f, 80f)
                arcTo(24f, 24f, 0f, false, false, 208f, 56f)
                close()
                moveTo(164f, 132f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 164f, 132f)
                close()
            }
        }.build()
    }
    val ChartBar: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.ChartBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(64f)
                horizontalLineTo(96f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(200f)
                horizontalLineToRelative(16f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(200f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
            }
        }.build()
    }
    val CheckCircle: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.CheckCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(173.66f, 109.66f)
                lineTo(117.66f, 165.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(112f, 148.69f)
                lineToRelative(50.34f, -50.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
            }
        }.build()
    }
    val ClockCounterClockwise: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.ClockCounterClockwise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 128f)
                arcTo(96f, 96f, 0f, false, true, 62.11f, 197.82f)
                arcToRelative(8f, 8f, 0f, true, true, 11f, -11.64f)
                arcTo(80f, 80f, 0f, true, false, 71.43f, 71.43f)
                curveTo(67.9f, 75f, 64.58f, 78.51f, 61.35f, 82f)
                lineTo(77.66f, 98.34f)
                arcTo(8f, 8f, 0f, false, true, 72f, 112f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(50f, 70.7f)
                curveToRelative(3.22f, -3.49f, 6.54f, -7f, 10.06f, -10.55f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
                moveTo(128f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 3.88f, 6.86f)
                lineToRelative(40f, 24f)
                arcToRelative(8f, 8f, 0f, true, false, 8.24f, -13.72f)
                lineTo(136f, 123.47f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 128f, 72f)
                close()
            }
        }.build()
    }
    val FilePdf: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.FilePdf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(44f, 120f)
                lineTo(212f, 120f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                lineTo(216f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                lineTo(56f, 24f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(76f)
                arcTo(4f, 4f, 0f, false, false, 44f, 120f)
                close()
                moveTo(152f, 44f)
                lineToRelative(44f, 44f)
                lineTo(152f, 88f)
                close()
                moveTo(224f, 152.53f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, -8.25f, 7.47f)
                lineTo(192f, 160f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(15.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 8.25f, 7.47f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8.53f)
                lineTo(192f, 192f)
                verticalLineToRelative(15.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, -7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, -8f)
                lineTo(176f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 224f, 152.53f)
                close()
                moveTo(64f, 144f)
                lineTo(48f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(55.73f)
                arcTo(8.17f, 8.17f, 0f, false, false, 47.47f, 216f)
                arcTo(8f, 8f, 0f, false, false, 56f, 208f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(7.4f)
                curveToRelative(15.24f, 0f, 28.14f, -11.92f, 28.59f, -27.15f)
                arcTo(28f, 28f, 0f, false, false, 64f, 144f)
                close()
                moveTo(63.65f, 184f)
                lineTo(56f, 184f)
                lineTo(56f, 160f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 13.16f)
                arcTo(12.25f, 12.25f, 0f, false, true, 63.65f, 184f)
                close()
                moveTo(128f, 144f)
                lineTo(112f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(15.32f)
                curveToRelative(19.66f, 0f, 36.21f, -15.48f, 36.67f, -35.13f)
                arcTo(36f, 36f, 0f, false, false, 128f, 144f)
                close()
                moveTo(127.51f, 200f)
                lineTo(120f, 200f)
                lineTo(120f, 160f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20.77f)
                curveTo(147.58f, 191.59f, 138.34f, 200f, 127.51f, 200f)
                close()
            }
        }.build()
    }
    val Image: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Image",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(216f, 40f)
                lineTo(40f, 40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                lineTo(24f, 200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                lineTo(216f, 216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(232f, 56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(156f, 88f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 156f, 88f)
                close()
                moveTo(216f, 200f)
                lineTo(40f, 200f)
                lineTo(40f, 160.69f)
                lineToRelative(46.34f, -46.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                horizontalLineToRelative(0f)
                lineTo(165f, 181.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineToRelative(-17.66f, -17.65f)
                lineTo(173f, 138.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineTo(216f, 170.07f)
                lineTo(216f, 200f)
                close()
            }
        }.build()
    }
    val Info: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Info",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(124f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 124f, 72f)
                close()
                moveTo(136f, 184f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                lineTo(120f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
            }
        }.build()
    }
    val Package: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Package",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(223.68f, 66.15f)
                lineTo(135.68f, 18f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, -15.36f, 0f)
                lineToRelative(-88f, 48.17f)
                arcToRelative(16f, 16f, 0f, false, false, -8.32f, 14f)
                verticalLineToRelative(95.64f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, 14f)
                lineToRelative(88f, 48.17f)
                arcToRelative(15.88f, 15.88f, 0f, false, false, 15.36f, 0f)
                lineToRelative(88f, -48.17f)
                arcToRelative(16f, 16f, 0f, false, false, 8.32f, -14f)
                lineTo(232f, 80.18f)
                arcTo(16f, 16f, 0f, false, false, 223.68f, 66.15f)
                close()
                moveTo(128f, 32f)
                lineToRelative(80.35f, 44f)
                lineTo(178.57f, 92.29f)
                lineToRelative(-80.35f, -44f)
                close()
                moveTo(128f, 120f)
                lineTo(47.65f, 76f)
                lineTo(81.56f, 57.43f)
                lineToRelative(80.35f, 44f)
                close()
                moveTo(216f, 175.85f)
                horizontalLineToRelative(0f)
                lineToRelative(-80f, 43.79f)
                lineTo(136f, 133.83f)
                lineToRelative(32f, -17.51f)
                lineTo(168f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(184f, 107.56f)
                lineToRelative(32f, -17.51f)
                verticalLineToRelative(85.76f)
                close()
            }
        }.build()
    }
    val User: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.User",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(230.93f, 220f)
                arcToRelative(8f, 8f, 0f, false, true, -6.93f, 4f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -6.92f, -12f)
                curveToRelative(15.23f, -26.33f, 38.7f, -45.21f, 66.09f, -54.16f)
                arcToRelative(72f, 72f, 0f, true, true, 73.66f, 0f)
                curveToRelative(27.39f, 8.95f, 50.86f, 27.83f, 66.09f, 54.16f)
                arcTo(8f, 8f, 0f, false, true, 230.93f, 220f)
                close()
            }
        }.build()
    }
    val Warning: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.Warning",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(236.8f, 188.09f)
                lineTo(149.35f, 36.22f)
                horizontalLineToRelative(0f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, -42.7f, 0f)
                lineTo(19.2f, 188.09f)
                arcToRelative(23.51f, 23.51f, 0f, false, false, 0f, 23.72f)
                arcTo(24.35f, 24.35f, 0f, false, false, 40.55f, 224f)
                horizontalLineToRelative(174.9f)
                arcToRelative(24.35f, 24.35f, 0f, false, false, 21.33f, -12.19f)
                arcTo(23.51f, 23.51f, 0f, false, false, 236.8f, 188.09f)
                close()
                moveTo(120f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(128f, 192f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 192f)
                close()
            }
        }.build()
    }
    val XCircle: ImageVector by lazy {
        ImageVector.Builder(
            name = "Fill.XCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(165.66f, 154.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 139.31f)
                lineToRelative(-26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(116.69f, 128f)
                lineTo(90.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 116.69f)
                lineToRelative(26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(139.31f, 128f)
                close()
            }
        }.build()
    }
}

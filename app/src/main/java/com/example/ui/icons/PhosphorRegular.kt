package com.example.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object PhosphorRegular {
    val Barcode: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.Barcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 48f)
                lineTo(232f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(216f, 56f)
                lineTo(184f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 232f, 48f)
                close()
                moveTo(72f, 200f)
                lineTo(40f, 200f)
                lineTo(40f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineTo(72f, 216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(224f, 160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                lineTo(184f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(232f, 168f)
                arcTo(8f, 8f, 0f, false, false, 224f, 160f)
                close()
                moveTo(32f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(40f, 56f)
                lineTo(72f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(32f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                lineTo(24f, 88f)
                arcTo(8f, 8f, 0f, false, false, 32f, 96f)
                close()
                moveTo(80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(88f, 88f)
                arcTo(8f, 8f, 0f, false, false, 80f, 80f)
                close()
                moveTo(184f, 168f)
                lineTo(184f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveTo(144f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(152f, 88f)
                arcTo(8f, 8f, 0f, false, false, 144f, 80f)
                close()
                moveTo(112f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(120f, 88f)
                arcTo(8f, 8f, 0f, false, false, 112f, 80f)
                close()
            }
        }.build()
    }
    val Camera: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.Camera",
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
                moveTo(216f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(48f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                lineTo(40f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                lineTo(80f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 6.66f, -3.56f)
                lineTo(100.28f, 48f)
                horizontalLineToRelative(55.43f)
                lineToRelative(13.63f, 20.44f)
                arcTo(8f, 8f, 0f, false, false, 176f, 72f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(128f, 88f)
                arcToRelative(44f, 44f, 0f, true, false, 44f, 44f)
                arcTo(44.05f, 44.05f, 0f, false, false, 128f, 88f)
                close()
                moveTo(128f, 160f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 160f)
                close()
            }
        }.build()
    }
    val ChartBar: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.ChartBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 200f)
                horizontalLineToRelative(-8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(160f, 48f)
                horizontalLineToRelative(40f)
                verticalLineTo(200f)
                horizontalLineTo(160f)
                close()
                moveTo(104f, 96f)
                horizontalLineToRelative(40f)
                verticalLineTo(200f)
                horizontalLineTo(104f)
                close()
                moveTo(56f, 144f)
                horizontalLineTo(88f)
                verticalLineToRelative(56f)
                horizontalLineTo(56f)
                close()
            }
        }.build()
    }
    val ClockCounterClockwise: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.ClockCounterClockwise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(136f, 80f)
                verticalLineToRelative(43.47f)
                lineToRelative(36.12f, 21.67f)
                arcToRelative(8f, 8f, 0f, false, true, -8.24f, 13.72f)
                lineToRelative(-40f, -24f)
                arcTo(8f, 8f, 0f, false, true, 120f, 128f)
                lineTo(120f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(128f, 32f)
                arcTo(95.44f, 95.44f, 0f, false, false, 60.08f, 60.15f)
                curveTo(52.81f, 67.51f, 46.35f, 74.59f, 40f, 82f)
                lineTo(40f, 64f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineTo(72f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(49f, 96f)
                curveToRelative(7.15f, -8.42f, 14.27f, -16.35f, 22.39f, -24.57f)
                arcToRelative(80f, 80f, 0f, true, true, 1.66f, 114.75f)
                arcToRelative(8f, 8f, 0f, true, false, -11f, 11.64f)
                arcTo(96f, 96f, 0f, true, false, 128f, 32f)
                close()
            }
        }.build()
    }
    val Images: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.Images",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(216f, 40f)
                lineTo(72f, 40f)
                arcTo(16f, 16f, 0f, false, false, 56f, 56f)
                lineTo(56f, 72f)
                lineTo(40f, 72f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                lineTo(24f, 200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                lineTo(184f, 216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(200f, 184f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(232f, 56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(72f, 56f)
                lineTo(216f, 56f)
                verticalLineToRelative(62.75f)
                lineToRelative(-10.07f, -10.06f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineToRelative(-20f, 20f)
                lineToRelative(-44f, -44f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineTo(72f, 109.37f)
                close()
                moveTo(184f, 200f)
                lineTo(40f, 200f)
                lineTo(40f, 88f)
                lineTo(56f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                lineTo(184f, 184f)
                close()
                moveTo(216f, 168f)
                lineTo(72f, 168f)
                lineTo(72f, 132f)
                lineToRelative(36f, -36f)
                lineToRelative(49.66f, 49.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 0f)
                lineTo(194.63f, 120f)
                lineTo(216f, 141.38f)
                lineTo(216f, 168f)
                close()
                moveTo(160f, 84f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 160f, 84f)
                close()
            }
        }.build()
    }
    val MagnifyingGlass: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.MagnifyingGlass",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(229.66f, 218.34f)
                lineToRelative(-50.07f, -50.06f)
                arcToRelative(88.11f, 88.11f, 0f, true, false, -11.31f, 11.31f)
                lineToRelative(50.06f, 50.07f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(40f, 112f)
                arcToRelative(72f, 72f, 0f, true, true, 72f, 72f)
                arcTo(72.08f, 72.08f, 0f, false, true, 40f, 112f)
                close()
            }
        }.build()
    }
    val Package: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.Package",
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
                lineToRelative(80.34f, 44f)
                lineToRelative(-29.77f, 16.3f)
                lineToRelative(-80.35f, -44f)
                close()
                moveTo(128f, 120f)
                lineTo(47.66f, 76f)
                lineToRelative(33.9f, -18.56f)
                lineToRelative(80.34f, 44f)
                close()
                moveTo(40f, 90f)
                lineToRelative(80f, 43.78f)
                verticalLineToRelative(85.79f)
                lineTo(40f, 175.82f)
                close()
                moveTo(216f, 175.78f)
                horizontalLineToRelative(0f)
                lineToRelative(-80f, 43.79f)
                lineTo(136f, 133.82f)
                lineToRelative(32f, -17.51f)
                lineTo(168f, 152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(184f, 107.55f)
                lineTo(216f, 90f)
                verticalLineToRelative(85.77f)
                close()
            }
        }.build()
    }
    val Prohibit: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.Prohibit",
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
                moveTo(216f, 128f)
                arcToRelative(87.56f, 87.56f, 0f, false, true, -20.41f, 56.28f)
                lineTo(71.72f, 60.4f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
                moveTo(40f, 128f)
                arcTo(87.56f, 87.56f, 0f, false, true, 60.41f, 71.72f)
                lineTo(184.28f, 195.6f)
                arcTo(88f, 88f, 0f, false, true, 40f, 128f)
                close()
            }
        }.build()
    }
    val QrCode: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.QrCode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(104f, 40f)
                lineTo(56f, 40f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(120f, 56f)
                arcTo(16f, 16f, 0f, false, false, 104f, 40f)
                close()
                moveTo(104f, 104f)
                lineTo(56f, 104f)
                lineTo(56f, 56f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveTo(104f, 136f)
                lineTo(56f, 136f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(120f, 152f)
                arcTo(16f, 16f, 0f, false, false, 104f, 136f)
                close()
                moveTo(104f, 200f)
                lineTo(56f, 200f)
                lineTo(56f, 152f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveTo(200f, 40f)
                lineTo(152f, 40f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(216f, 56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
                moveTo(200f, 104f)
                lineTo(152f, 104f)
                lineTo(152f, 56f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveTo(136f, 176f)
                lineTo(136f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveTo(216f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(184f, 168f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(144f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                lineTo(168f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(24f)
                arcTo(8f, 8f, 0f, false, true, 216f, 160f)
                close()
                moveTo(216f, 192f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(200f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
    }
    val User: ImageVector by lazy {
        ImageVector.Builder(
            name = "Regular.User",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(230.92f, 212f)
                curveToRelative(-15.23f, -26.33f, -38.7f, -45.21f, -66.09f, -54.16f)
                arcToRelative(72f, 72f, 0f, true, false, -73.66f, 0f)
                curveTo(63.78f, 166.78f, 40.31f, 185.66f, 25.08f, 212f)
                arcToRelative(8f, 8f, 0f, true, false, 13.85f, 8f)
                curveToRelative(18.84f, -32.56f, 52.14f, -52f, 89.07f, -52f)
                reflectiveCurveToRelative(70.23f, 19.44f, 89.07f, 52f)
                arcToRelative(8f, 8f, 0f, true, false, 13.85f, -8f)
                close()
                moveTo(72f, 96f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, 56f)
                arcTo(56.06f, 56.06f, 0f, false, true, 72f, 96f)
                close()
            }
        }.build()
    }
}

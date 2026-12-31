package com.example.ui.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object PhosphorDuotone {
    val Bank: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Bank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 96f)
                horizontalLineTo(24f)
                lineTo(128f, 32f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(24f, 104f)
                lineTo(48f, 104f)
                verticalLineToRelative(64f)
                lineTo(32f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                lineTo(224f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(208f, 168f)
                lineTo(208f, 104f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 4.19f, -14.81f)
                lineToRelative(-104f, -64f)
                arcToRelative(8f, 8f, 0f, false, false, -8.38f, 0f)
                lineToRelative(-104f, 64f)
                arcTo(8f, 8f, 0f, false, false, 24f, 104f)
                close()
                moveTo(64f, 104f)
                lineTo(96f, 104f)
                verticalLineToRelative(64f)
                lineTo(64f, 168f)
                close()
                moveTo(144f, 104f)
                verticalLineToRelative(64f)
                lineTo(112f, 168f)
                lineTo(112f, 104f)
                close()
                moveTo(192f, 168f)
                lineTo(160f, 168f)
                lineTo(160f, 104f)
                horizontalLineToRelative(32f)
                close()
                moveTo(128f, 41.39f)
                lineTo(203.74f, 88f)
                lineTo(52.26f, 88f)
                close()
                moveTo(248f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(16f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                lineTo(240f, 200f)
                arcTo(8f, 8f, 0f, false, true, 248f, 208f)
                close()
            }
        }.build()
    }
    val Barcode: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Barcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                verticalLineTo(48f)
                close()
            }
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
            name = "Duotone.Camera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(208f, 64f)
                horizontalLineTo(176f)
                lineTo(160f, 40f)
                horizontalLineTo(96f)
                lineTo(80f, 64f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 80f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 208f, 64f)
                close()
                moveTo(128f, 168f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 168f)
                close()
            }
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
            name = "Duotone.ChartBar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(208f, 40f)
                verticalLineTo(208f)
                horizontalLineTo(152f)
                verticalLineTo(40f)
                close()
            }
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
            name = "Duotone.ClockCounterClockwise",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(216f, 128f)
                arcToRelative(88f, 88f, 0f, true, true, -88f, -88f)
                arcTo(88f, 88f, 0f, false, true, 216f, 128f)
                close()
            }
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
    val CreditCard: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.CreditCard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 96f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 48f)
                lineTo(32f, 48f)
                arcTo(16f, 16f, 0f, false, false, 16f, 64f)
                lineTo(16f, 192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                lineTo(224f, 208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(240f, 64f)
                arcTo(16f, 16f, 0f, false, false, 224f, 48f)
                close()
                moveTo(224f, 64f)
                lineTo(224f, 88f)
                lineTo(32f, 88f)
                lineTo(32f, 64f)
                close()
                moveTo(224f, 192f)
                lineTo(32f, 192f)
                lineTo(32f, 104f)
                lineTo(224f, 104f)
                verticalLineToRelative(88f)
                close()
                moveTo(208f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(168f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 208f, 168f)
                close()
                moveTo(144f, 168f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(120f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 144f, 168f)
                close()
            }
        }.build()
    }
    val Database: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Database",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(216f, 80f)
                curveToRelative(0f, 26.51f, -39.4f, 48f, -88f, 48f)
                reflectiveCurveTo(40f, 106.51f, 40f, 80f)
                reflectiveCurveToRelative(39.4f, -48f, 88f, -48f)
                reflectiveCurveTo(216f, 53.49f, 216f, 80f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 24f)
                curveTo(74.17f, 24f, 32f, 48.6f, 32f, 80f)
                verticalLineToRelative(96f)
                curveToRelative(0f, 31.4f, 42.17f, 56f, 96f, 56f)
                reflectiveCurveToRelative(96f, -24.6f, 96f, -56f)
                lineTo(224f, 80f)
                curveTo(224f, 48.6f, 181.83f, 24f, 128f, 24f)
                close()
                moveTo(208f, 128f)
                curveToRelative(0f, 9.62f, -7.88f, 19.43f, -21.61f, 26.92f)
                curveTo(170.93f, 163.35f, 150.19f, 168f, 128f, 168f)
                reflectiveCurveToRelative(-42.93f, -4.65f, -58.39f, -13.08f)
                curveTo(55.88f, 147.43f, 48f, 137.62f, 48f, 128f)
                lineTo(48f, 111.36f)
                curveToRelative(17.06f, 15f, 46.23f, 24.64f, 80f, 24.64f)
                reflectiveCurveToRelative(62.94f, -9.68f, 80f, -24.64f)
                close()
                moveTo(69.61f, 53.08f)
                curveTo(85.07f, 44.65f, 105.81f, 40f, 128f, 40f)
                reflectiveCurveToRelative(42.93f, 4.65f, 58.39f, 13.08f)
                curveTo(200.12f, 60.57f, 208f, 70.38f, 208f, 80f)
                reflectiveCurveToRelative(-7.88f, 19.43f, -21.61f, 26.92f)
                curveTo(170.93f, 115.35f, 150.19f, 120f, 128f, 120f)
                reflectiveCurveToRelative(-42.93f, -4.65f, -58.39f, -13.08f)
                curveTo(55.88f, 99.43f, 48f, 89.62f, 48f, 80f)
                reflectiveCurveTo(55.88f, 60.57f, 69.61f, 53.08f)
                close()
                moveTo(186.39f, 202.92f)
                curveTo(170.93f, 211.35f, 150.19f, 216f, 128f, 216f)
                reflectiveCurveToRelative(-42.93f, -4.65f, -58.39f, -13.08f)
                curveTo(55.88f, 195.43f, 48f, 185.62f, 48f, 176f)
                lineTo(48f, 159.36f)
                curveToRelative(17.06f, 15f, 46.23f, 24.64f, 80f, 24.64f)
                reflectiveCurveToRelative(62.94f, -9.68f, 80f, -24.64f)
                lineTo(208f, 176f)
                curveTo(208f, 185.62f, 200.12f, 195.43f, 186.39f, 202.92f)
                close()
            }
        }.build()
    }
    val Globe: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Globe",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 24f)
                horizontalLineToRelative(0f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.12f, 104.12f, 0f, false, false, 128f, 24f)
                close()
                moveTo(216f, 128f)
                arcToRelative(87.61f, 87.61f, 0f, false, true, -3.33f, 24f)
                lineTo(174.16f, 152f)
                arcToRelative(157.44f, 157.44f, 0f, false, false, 0f, -48f)
                horizontalLineToRelative(38.51f)
                arcTo(87.61f, 87.61f, 0f, false, true, 216f, 128f)
                close()
                moveTo(102f, 168f)
                lineTo(154f, 168f)
                arcToRelative(115.11f, 115.11f, 0f, false, true, -26f, 45f)
                arcTo(115.27f, 115.27f, 0f, false, true, 102f, 168f)
                close()
                moveTo(98.1f, 152f)
                arcToRelative(140.84f, 140.84f, 0f, false, true, 0f, -48f)
                horizontalLineToRelative(59.88f)
                arcToRelative(140.84f, 140.84f, 0f, false, true, 0f, 48f)
                close()
                moveTo(40f, 128f)
                arcToRelative(87.61f, 87.61f, 0f, false, true, 3.33f, -24f)
                lineTo(81.84f, 104f)
                arcToRelative(157.44f, 157.44f, 0f, false, false, 0f, 48f)
                lineTo(43.33f, 152f)
                arcTo(87.61f, 87.61f, 0f, false, true, 40f, 128f)
                close()
                moveTo(154f, 88f)
                lineTo(102f, 88f)
                arcToRelative(115.11f, 115.11f, 0f, false, true, 26f, -45f)
                arcTo(115.27f, 115.27f, 0f, false, true, 154f, 88f)
                close()
                moveTo(206.33f, 88f)
                lineTo(170.71f, 88f)
                arcToRelative(135.28f, 135.28f, 0f, false, false, -22.3f, -45.6f)
                arcTo(88.29f, 88.29f, 0f, false, true, 206.37f, 88f)
                close()
                moveTo(107.59f, 42.4f)
                arcTo(135.28f, 135.28f, 0f, false, false, 85.29f, 88f)
                lineTo(49.63f, 88f)
                arcTo(88.29f, 88.29f, 0f, false, true, 107.59f, 42.4f)
                close()
                moveTo(49.63f, 168f)
                lineTo(85.29f, 168f)
                arcToRelative(135.28f, 135.28f, 0f, false, false, 22.3f, 45.6f)
                arcTo(88.29f, 88.29f, 0f, false, true, 49.63f, 168f)
                close()
                moveTo(148.41f, 213.6f)
                arcToRelative(135.28f, 135.28f, 0f, false, false, 22.3f, -45.6f)
                horizontalLineToRelative(35.66f)
                arcTo(88.29f, 88.29f, 0f, false, true, 148.41f, 213.6f)
                close()
            }
        }.build()
    }
    val MagicWand: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.MagicWand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(176f, 112f)
                lineTo(74.34f, 213.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, 0f)
                lineTo(42.34f, 193f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineTo(144f, 80f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(248f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(224f, 160f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                lineTo(208f, 160f)
                lineTo(192f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(16f)
                lineTo(208f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 248f, 152f)
                close()
                moveTo(56f, 72f)
                lineTo(72f, 72f)
                lineTo(72f, 88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                lineTo(88f, 72f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(88f, 56f)
                lineTo(88f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                lineTo(72f, 56f)
                lineTo(56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(184f, 192f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(219.31f, 80f)
                lineTo(80f, 219.31f)
                arcToRelative(16f, 16f, 0f, false, true, -22.62f, 0f)
                lineTo(36.68f, 198.63f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -22.63f)
                lineTo(176f, 36.69f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                lineToRelative(20.68f, 20.68f)
                arcTo(16f, 16f, 0f, false, true, 219.31f, 80f)
                close()
                moveTo(164.68f, 112f)
                lineTo(144f, 91.31f)
                lineToRelative(-96f, 96f)
                lineTo(68.68f, 208f)
                close()
                moveTo(208f, 68.69f)
                lineTo(187.31f, 48f)
                lineToRelative(-32f, 32f)
                lineTo(176f, 100.69f)
                close()
            }
        }.build()
    }
    val Money: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Money",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(160f, 128f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 160f, 128f)
                close()
                moveTo(200f, 64f)
                arcToRelative(48.85f, 48.85f, 0f, false, false, 40f, 40f)
                lineTo(240f, 64f)
                close()
                moveTo(200f, 192f)
                horizontalLineToRelative(40f)
                lineTo(240f, 152f)
                arcTo(48.85f, 48.85f, 0f, false, false, 200f, 192f)
                close()
                moveTo(16f, 152f)
                verticalLineToRelative(40f)
                lineTo(56f, 192f)
                arcTo(48.85f, 48.85f, 0f, false, false, 16f, 152f)
                close()
                moveTo(16f, 104f)
                arcTo(48.85f, 48.85f, 0f, false, false, 56f, 64f)
                lineTo(16f, 64f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 88f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 88f)
                close()
                moveTo(128f, 152f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 152f)
                close()
                moveTo(240f, 56f)
                lineTo(16f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                lineTo(8f, 192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineTo(240f, 200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(248f, 64f)
                arcTo(8f, 8f, 0f, false, false, 240f, 56f)
                close()
                moveTo(24f, 72f)
                lineTo(45.37f, 72f)
                arcTo(40.81f, 40.81f, 0f, false, true, 24f, 93.37f)
                close()
                moveTo(24f, 184f)
                lineTo(24f, 162.63f)
                arcTo(40.81f, 40.81f, 0f, false, true, 45.37f, 184f)
                close()
                moveTo(232f, 184f)
                lineTo(210.63f, 184f)
                arcTo(40.81f, 40.81f, 0f, false, true, 232f, 162.63f)
                close()
                moveTo(232f, 145.65f)
                arcTo(56.78f, 56.78f, 0f, false, false, 193.65f, 184f)
                lineTo(62.35f, 184f)
                arcTo(56.78f, 56.78f, 0f, false, false, 24f, 145.65f)
                verticalLineToRelative(-35.3f)
                arcTo(56.78f, 56.78f, 0f, false, false, 62.35f, 72f)
                horizontalLineToRelative(131.3f)
                arcTo(56.78f, 56.78f, 0f, false, false, 232f, 110.35f)
                close()
                moveTo(232f, 93.37f)
                arcTo(40.81f, 40.81f, 0f, false, true, 210.63f, 72f)
                lineTo(232f, 72f)
                close()
            }
        }.build()
    }
    val Package: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Package",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 129.09f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, -3.84f, -1f)
                lineToRelative(-88f, -48.18f)
                arcToRelative(8f, 8f, 0f, false, true, -4.16f, -7f)
                verticalLineTo(80.18f)
                arcToRelative(8f, 8f, 0f, false, true, 0.7f, -3.25f)
                close()
            }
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
    val QrCode: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.QrCode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(112f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                lineTo(56f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                lineTo(48f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 112f, 56f)
                close()
                moveTo(104f, 144f)
                lineTo(56f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(112f, 152f)
                arcTo(8f, 8f, 0f, false, false, 104f, 144f)
                close()
                moveTo(200f, 48f)
                lineTo(152f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(208f, 56f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                close()
            }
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
    val Receipt: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Receipt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 56f)
                verticalLineTo(208f)
                lineToRelative(-32f, -16f)
                lineToRelative(-32f, 16f)
                lineToRelative(-32f, -16f)
                lineTo(96f, 208f)
                lineTo(64f, 192f)
                lineTo(32f, 208f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(72f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                lineTo(80f, 112f)
                arcTo(8f, 8f, 0f, false, true, 72f, 104f)
                close()
                moveTo(80f, 144f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(80f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(232f, 56f)
                lineTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -11.58f, 7.15f)
                lineTo(192f, 200.94f)
                lineToRelative(-28.42f, 14.21f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(128f, 200.94f)
                lineTo(99.58f, 215.15f)
                arcToRelative(8f, 8f, 0f, false, true, -7.16f, 0f)
                lineTo(64f, 200.94f)
                lineTo(35.58f, 215.15f)
                arcTo(8f, 8f, 0f, false, true, 24f, 208f)
                lineTo(24f, 56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                lineTo(216f, 40f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveTo(216f, 56f)
                lineTo(40f, 56f)
                lineTo(40f, 195.06f)
                lineToRelative(20.42f, -10.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(96f, 199.06f)
                lineToRelative(28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(160f, 199.06f)
                lineToRelative(28.42f, -14.22f)
                arcToRelative(8f, 8f, 0f, false, true, 7.16f, 0f)
                lineTo(216f, 195.06f)
                close()
            }
        }.build()
    }
    val Scissors: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Scissors",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(40.2f, 95.8f)
                arcToRelative(28f, 28f, 0f, true, true, 39.6f, 0f)
                arcTo(28f, 28f, 0f, false, true, 40.2f, 95.8f)
                close()
                moveTo(40.2f, 160.2f)
                arcToRelative(28f, 28f, 0f, true, false, 39.6f, 0f)
                arcTo(28f, 28f, 0f, false, false, 40.2f, 160.2f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(157.73f, 113.13f)
                arcTo(8f, 8f, 0f, false, true, 159.82f, 102f)
                lineTo(227.48f, 55.7f)
                arcToRelative(8f, 8f, 0f, false, true, 9f, 13.21f)
                lineToRelative(-67.67f, 46.3f)
                arcToRelative(7.92f, 7.92f, 0f, false, true, -4.51f, 1.4f)
                arcTo(8f, 8f, 0f, false, true, 157.73f, 113.13f)
                close()
                moveTo(238.6f, 198.22f)
                arcToRelative(8f, 8f, 0f, false, true, -11.12f, 2.08f)
                lineTo(136f, 137.7f)
                lineTo(93.49f, 166.78f)
                arcToRelative(36f, 36f, 0f, true, true, -9f, -13.19f)
                lineTo(121.83f, 128f)
                lineTo(84.44f, 102.41f)
                arcToRelative(35.86f, 35.86f, 0f, true, true, 9f, -13.19f)
                lineToRelative(143f, 97.87f)
                arcTo(8f, 8f, 0f, false, true, 238.6f, 198.22f)
                close()
                moveTo(80f, 180f)
                arcToRelative(20f, 20f, 0f, true, false, -5.86f, 14.14f)
                arcTo(19.85f, 19.85f, 0f, false, false, 80f, 180f)
                close()
                moveTo(74.14f, 90.13f)
                arcToRelative(20f, 20f, 0f, true, false, -28.28f, 0f)
                arcTo(19.85f, 19.85f, 0f, false, false, 74.14f, 90.13f)
                close()
            }
        }.build()
    }
    val ShoppingBag: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.ShoppingBag",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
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
                moveTo(216f, 200f)
                lineTo(40f, 200f)
                lineTo(40f, 56f)
                lineTo(216f, 56f)
                lineTo(216f, 200f)
                close()
                moveTo(176f, 88f)
                arcToRelative(48f, 48f, 0f, false, true, -96f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
    }
    val SlidersHorizontal: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.SlidersHorizontal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(128f, 80f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 80f)
                close()
                moveTo(168f, 152f)
                arcToRelative(24f, 24f, 0f, true, false, 24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 168f, 152f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(40f, 88f)
                lineTo(73f, 88f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(81f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(135f, 72f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                lineTo(40f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(104f, 64f)
                arcTo(16f, 16f, 0f, true, true, 88f, 80f)
                arcTo(16f, 16f, 0f, false, true, 104f, 64f)
                close()
                moveTo(216f, 168f)
                lineTo(199f, 168f)
                arcToRelative(32f, 32f, 0f, false, false, -62f, 0f)
                lineTo(40f, 168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(97f)
                arcToRelative(32f, 32f, 0f, false, false, 62f, 0f)
                horizontalLineToRelative(17f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(168f, 192f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 168f, 192f)
                close()
            }
        }.build()
    }
    val Storefront: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Storefront",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 96f)
                verticalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineTo(96f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                verticalLineTo(96f)
                lineTo(46.34f, 45.8f)
                arcTo(8f, 8f, 0f, false, true, 54f, 40f)
                horizontalLineTo(202f)
                arcToRelative(8f, 8f, 0f, false, true, 7.69f, 5.8f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(231.69f, 93.81f)
                lineTo(217.35f, 43.6f)
                arcTo(16.07f, 16.07f, 0f, false, false, 202f, 32f)
                lineTo(54f, 32f)
                arcTo(16.07f, 16.07f, 0f, false, false, 38.65f, 43.6f)
                lineTo(24.31f, 93.81f)
                arcTo(7.94f, 7.94f, 0f, false, false, 24f, 96f)
                verticalLineToRelative(16f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, 32f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                lineTo(208f, 224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                lineTo(216f, 144f)
                arcToRelative(40f, 40f, 0f, false, false, 16f, -32f)
                lineTo(232f, 96f)
                arcTo(7.94f, 7.94f, 0f, false, false, 231.69f, 93.81f)
                close()
                moveTo(54f, 48f)
                lineTo(202f, 48f)
                lineToRelative(11.42f, 40f)
                lineTo(42.61f, 88f)
                close()
                moveTo(152f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineToRelative(-8f)
                close()
                moveTo(51.06f, 132.2f)
                arcTo(24f, 24f, 0f, false, true, 40f, 112f)
                verticalLineToRelative(-8f)
                lineTo(88f, 104f)
                verticalLineToRelative(8f)
                arcToRelative(24f, 24f, 0f, false, true, -35.12f, 21.26f)
                arcTo(7.88f, 7.88f, 0f, false, false, 51.06f, 132.2f)
                close()
                moveTo(200f, 208f)
                lineTo(56f, 208f)
                lineTo(56f, 151.2f)
                arcToRelative(40.57f, 40.57f, 0f, false, false, 8f, 0.8f)
                arcToRelative(40f, 40f, 0f, false, false, 32f, -16f)
                arcToRelative(40f, 40f, 0f, false, false, 64f, 0f)
                arcToRelative(40f, 40f, 0f, false, false, 32f, 16f)
                arcToRelative(40.57f, 40.57f, 0f, false, false, 8f, -0.8f)
                close()
                moveTo(216f, 112f)
                arcToRelative(24f, 24f, 0f, false, true, -11.07f, 20.2f)
                arcToRelative(8.08f, 8.08f, 0f, false, false, -1.8f, 1.05f)
                arcTo(24f, 24f, 0f, false, true, 168f, 112f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
    }
    val TrendUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.TrendUp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 56f)
                verticalLineToRelative(64f)
                lineTo(168f, 56f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(232f, 48f)
                lineTo(168f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(188.69f, 88f)
                lineTo(136f, 140.69f)
                lineToRelative(-34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(96f, 123.31f)
                lineToRelative(34.34f, 34.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(200f, 99.31f)
                lineToRelative(26.34f, 26.35f)
                arcTo(8f, 8f, 0f, false, false, 240f, 120f)
                lineTo(240f, 56f)
                arcTo(8f, 8f, 0f, false, false, 232f, 48f)
                close()
                moveTo(224f, 100.69f)
                lineTo(187.31f, 64f)
                lineTo(224f, 64f)
                close()
            }
        }.build()
    }
    val User: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.User",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(192f, 96f)
                arcToRelative(64f, 64f, 0f, true, true, -64f, -64f)
                arcTo(64f, 64f, 0f, false, true, 192f, 96f)
                close()
            }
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
    val Wallet: ImageVector by lazy {
        ImageVector.Builder(
            name = "Duotone.Wallet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 256f,
            viewportHeight = 256f
        ).apply {
            path(fill = SolidColor(Color.Black), fillAlpha = 0.20f, pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(224f, 80f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 56f, 72f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 80f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.NonZero, strokeLineCap = StrokeCap.Butt, strokeLineJoin = StrokeJoin.Miter, strokeLineMiter = 4f) {
                moveTo(216f, 64f)
                lineTo(56f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                lineTo(192f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                lineTo(56f, 32f)
                arcTo(24f, 24f, 0f, false, false, 32f, 56f)
                lineTo(32f, 184f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                lineTo(216f, 208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                lineTo(232f, 80f)
                arcTo(16f, 16f, 0f, false, false, 216f, 64f)
                close()
                moveTo(216f, 192f)
                lineTo(56f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                lineTo(48f, 78.63f)
                arcTo(23.84f, 23.84f, 0f, false, false, 56f, 80f)
                lineTo(216f, 80f)
                close()
                moveTo(168f, 132f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 168f, 132f)
                close()
            }
        }.build()
    }
}

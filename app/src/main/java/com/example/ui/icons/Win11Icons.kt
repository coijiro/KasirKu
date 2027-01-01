package com.example.ui.icons

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.vector.group
import androidx.compose.ui.unit.dp

/**
 * Full-color Microsoft Fluent System Icons adapted verbatim from
 * https://github.com/microsoft/fluentui-system-icons (`24_color` SVGs with official
 * Microsoft gradients, plus `24_filled` SVGs styled with cohesive Fluent 2 palettes).
 */
object Win11Icons {

    val History: ImageVector by lazy {
        ImageVector.Builder("FluentColor.History", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12 7C12.5523 7 13 7.44772 13 8V11H15C15.5523 11 16 11.4477 16 12C16 12.5523 15.5523 13 15 13H12C11.4477 13 11 12.5523 11 12V8C11 7.44772 11.4477 7 12 7Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFD373FC), 1.0000f to Color(0xFF6D37CD), start = Offset(10.156f, 18.450f), end = Offset(22.094f, 13.414f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M12 5C15.866 5 19 8.13401 19 12C19 15.866 15.866 19 12 19C8.13401 19 5 15.866 5 12C5 11.7028 5.01846 11.4104 5.05421 11.1237C5.12255 10.5757 4.73367 10.076 4.18563 10.0077C3.63759 9.93935 3.13792 10.3282 3.06958 10.8763C3.02362 11.2448 3 11.6199 3 12C3 16.9706 7.02944 21 12 21C16.9706 21 21 16.9706 21 12C21 7.02944 16.9706 3 12 3C10.15 3 8.42985 3.5588 7 4.51575V4C7 3.44772 6.55228 3 6 3C5.44772 3 5 3.44772 5 4V7C5 7.55228 5.44772 8 6 8H9C9.55228 8 10 7.55228 10 7C10 6.44772 9.55228 6 9 6H8.39202C9.4458 5.36484 10.68 5 12 5Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF0FAFFF), 1.0000f to Color(0xFF0067BF), start = Offset(3.000f, 4.059f), end = Offset(7.831f, 24.288f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Chart: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Chart", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M20.5 5.25C20.5 4.00736 19.4926 3 18.25 3C17.0074 3 16 4.00736 16 5.25L16 18.75C16 19.9926 17.0074 21 18.25 21C19.4926 21 20.5 19.9926 20.5 18.75V5.25Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF16BBDA), 1.0000f to Color(0xFF0067BF), start = Offset(19.908f, -2.529f), end = Offset(31.994f, 3.112f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M14 9.25C14 8.00736 12.9926 7 11.75 7C10.5074 7 9.5 8.00736 9.5 9.25V18.75C9.5 19.9926 10.5074 21 11.75 21C12.9926 21 14 19.9926 14 18.75V9.25Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF16BBDA), 1.0000f to Color(0xFF0067BF), start = Offset(9.934f, 3.580f), end = Offset(20.859f, 10.018f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M7.5 13.25C7.5 12.0074 6.49264 11 5.25 11C4.00736 11 3 12.0074 3 13.25V18.75C3 19.9926 4.00736 21 5.25 21C6.49264 21 7.5 19.9926 7.5 18.75V13.25Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF16BBDA), 1.0000f to Color(0xFF0067BF), start = Offset(2.719f, 5.375f), end = Offset(11.477f, 12.600f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Person: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Person", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M17.7541 14C18.9961 14 20.0029 15.0069 20.0029 16.2489V17.1673C20.0029 17.7407 19.8237 18.2997 19.4903 18.7662C17.9445 20.9295 15.4202 22.0012 11.9999 22.0012C8.57891 22.0012 6.05595 20.929 4.51379 18.7646C4.18182 18.2987 4.00342 17.7409 4.00342 17.1689V16.2489C4.00342 15.0069 5.01027 14 6.25229 14H17.7541Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.1253f to Color(0xFF9C6CFE), 1.0000f to Color(0xFF7A41DC), start = Offset(7.808f, 15.064f), end = Offset(10.394f, 23.319f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M17.7541 14C18.9961 14 20.0029 15.0069 20.0029 16.2489V17.1673C20.0029 17.7407 19.8237 18.2997 19.4903 18.7662C17.9445 20.9295 15.4202 22.0012 11.9999 22.0012C8.57891 22.0012 6.05595 20.929 4.51379 18.7646C4.18182 18.2987 4.00342 17.7409 4.00342 17.1689V16.2489C4.00342 15.0069 5.01027 14 6.25229 14H17.7541Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0x00885EDB), 1.0000f to Color(0xFFE362F8), start = Offset(12.003f, 13.047f), end = Offset(15.623f, 26.573f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M12.0005 2.00464C14.7619 2.00464 17.0005 4.24321 17.0005 7.00464C17.0005 9.76606 14.7619 12.0046 12.0005 12.0046C9.23906 12.0046 7.00049 9.76606 7.00049 7.00464C7.00049 4.24321 9.23906 2.00464 12.0005 2.00464Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.1253f to Color(0xFF9C6CFE), 1.0000f to Color(0xFF7A41DC), start = Offset(9.379f, 3.334f), end = Offset(14.475f, 11.472f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Settings: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Settings", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12.0122 2.25C12.7462 2.25846 13.4773 2.34326 14.1937 2.50304C14.5064 2.57279 14.7403 2.83351 14.7758 3.15196L14.946 4.67881C15.0231 5.37986 15.615 5.91084 16.3206 5.91158C16.5103 5.91188 16.6979 5.87238 16.8732 5.79483L18.2738 5.17956C18.5651 5.05159 18.9055 5.12136 19.1229 5.35362C20.1351 6.43464 20.8889 7.73115 21.3277 9.14558C21.4223 9.45058 21.3134 9.78203 21.0564 9.9715L19.8149 10.8866C19.4607 11.1468 19.2516 11.56 19.2516 11.9995C19.2516 12.4389 19.4607 12.8521 19.8157 13.1129L21.0582 14.0283C21.3153 14.2177 21.4243 14.5492 21.3297 14.8543C20.8911 16.2685 20.1377 17.5649 19.1261 18.6461C18.9089 18.8783 18.5688 18.9483 18.2775 18.8206L16.8712 18.2045C16.4688 18.0284 16.0068 18.0542 15.6265 18.274C15.2463 18.4937 14.9933 18.8812 14.945 19.3177L14.7759 20.8444C14.741 21.1592 14.5122 21.4182 14.204 21.4915C12.7556 21.8361 11.2465 21.8361 9.79803 21.4915C9.48991 21.4182 9.26105 21.1592 9.22618 20.8444L9.05736 19.32C9.00777 18.8843 8.75434 18.498 8.37442 18.279C7.99451 18.06 7.5332 18.0343 7.1322 18.2094L5.72557 18.8256C5.43422 18.9533 5.09403 18.8833 4.87678 18.6509C3.86462 17.5685 3.11119 16.2705 2.6732 14.8548C2.57886 14.5499 2.68786 14.2186 2.94485 14.0293L4.18818 13.1133C4.54232 12.8531 4.75147 12.4399 4.75147 12.0005C4.75147 11.561 4.54232 11.1478 4.18771 10.8873L2.94516 9.97285C2.6878 9.78345 2.5787 9.45178 2.67337 9.14658C3.11212 7.73215 3.86594 6.43564 4.87813 5.35462C5.09559 5.12236 5.43594 5.05259 5.72724 5.18056L7.12762 5.79572C7.53056 5.97256 7.9938 5.94585 8.37577 5.72269C8.75609 5.50209 9.00929 5.11422 9.05817 4.67764L9.22824 3.15196C9.26376 2.83335 9.49786 2.57254 9.8108 2.50294C10.5281 2.34342 11.26 2.25865 12.0122 2.25ZM11.9997 8.99995C10.3428 8.99995 8.9997 10.3431 8.9997 12C8.9997 13.6568 10.3428 15 11.9997 15C13.6565 15 14.9997 13.6568 14.9997 12C14.9997 10.3431 13.6565 8.99995 11.9997 8.99995Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF70777D), 1.0000f to Color(0xFFB9C0C7), start = Offset(16.682f, 20.995f), end = Offset(5.785f, 3.996f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Storefront: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Storefront", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M3 9.75C3 9.33579 3.33579 9 3.75 9H20.25C20.6642 9 21 9.33579 21 9.75V21.25C21 21.6642 20.6642 22 20.25 22H3.75C3.33579 22 3 21.6642 3 21.25V9.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.3123f to Color(0xFF29C3FF), 1.0000f to Color(0xFF0094F0), start = Offset(7.500f, 10.182f), end = Offset(9.684f, 22.659f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6 13.75C6 13.3358 6.33579 13 6.75 13H11.25C11.6642 13 12 13.3358 12 13.75V22H6V13.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF0067BF), 1.0000f to Color(0xFF003580), start = Offset(6.214f, 14.688f), end = Offset(12.033f, 18.718f)),
                fillAlpha = 0.800f
            )
            addPath(
                pathData = PathParser().parsePathString("M13 13.75C13 13.3358 13.3358 13 13.75 13H17.25C17.6642 13 18 13.3358 18 13.75V17.25C18 17.6642 17.6642 18 17.25 18H13.75C13.3358 18 13 17.6642 13 17.25V13.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFDFDFD), 1.0000f to Color(0xFFB3E0FF), start = Offset(14.500f, 12.444f), end = Offset(16.327f, 19.020f)),
                fillAlpha = 0.800f
            )
            addPath(
                pathData = PathParser().parsePathString("M14 6L13 2H17.9087C18.1898 2 18.458 2.11831 18.6474 2.32595L21.7387 5.71363C21.9068 5.89786 22 6.13827 22 6.38768V8C22 10.2091 20.2091 12 18 12C15.7909 12 14 10.2091 14 8V6Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFB6F7B), 1.0000f to Color(0xFFD7257D), start = Offset(17.154f, 2.000f), end = Offset(17.154f, 6.375f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M2 6.38768C2 6.13827 2.0932 5.89786 2.26131 5.71363L5.35257 2.32595C5.54204 2.11831 5.81016 2 6.09126 2H11L10 6V8C10 10.2091 8.20914 12 6 12C3.79086 12 2 10.2091 2 8V6.38768Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFB6F7B), 1.0000f to Color(0xFFD7257D), start = Offset(6.154f, 2.000f), end = Offset(6.154f, 6.375f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M8 6.17601C8 6.05962 8.02093 5.94418 8.0618 5.83519L9.5 2H14.5L15.9382 5.83519C15.9791 5.94418 16 6.05962 16 6.17601V8C16 10.2091 14.2091 12 12 12C9.79086 12 8 10.2091 8 8V6.17601Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.3036f to Color(0xFFFF9FB2), 1.0000f to Color(0xFFF97DBD), start = Offset(12.000f, 2.000f), end = Offset(12.000f, 6.375f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Receipt: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Receipt", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M15 14H21V17.75C21 19.5449 19.5449 21 17.75 21H15V14Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFE8401), 1.0000f to Color(0xFFCA6407), start = Offset(21.000f, 16.800f), end = Offset(15.346f, 18.199f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M3 5.25C3 4.00736 4.00736 3 5.25 3H14.75C15.9926 3 17 4.00736 17 5.25V21H6.25C4.45507 21 3 19.5449 3 17.75V5.25Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFFE06B), 0.6447f to Color(0xFFFFB357), 1.0000f to Color(0xFFFF921F), start = Offset(5.545f, 3.643f), end = Offset(11.378f, 20.965f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 7.75C6.5 7.33579 6.83579 7 7.25 7H12.75C13.1642 7 13.5 7.33579 13.5 7.75C13.5 8.16421 13.1642 8.5 12.75 8.5H7.25C6.83579 8.5 6.5 8.16421 6.5 7.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.600f, 15.000f), end = Offset(6.383f, 17.818f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 7.75C6.5 7.33579 6.83579 7 7.25 7H12.75C13.1642 7 13.5 7.33579 13.5 7.75C13.5 8.16421 13.1642 8.5 12.75 8.5H7.25C6.83579 8.5 6.5 8.16421 6.5 7.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.100f, 7.000f), end = Offset(14.641f, 15.436f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 11.75C6.5 11.3358 6.83579 11 7.25 11H12.75C13.1642 11 13.5 11.3358 13.5 11.75C13.5 12.1642 13.1642 12.5 12.75 12.5H7.25C6.83579 12.5 6.5 12.1642 6.5 11.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.600f, 15.000f), end = Offset(6.383f, 17.818f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 11.75C6.5 11.3358 6.83579 11 7.25 11H12.75C13.1642 11 13.5 11.3358 13.5 11.75C13.5 12.1642 13.1642 12.5 12.75 12.5H7.25C6.83579 12.5 6.5 12.1642 6.5 11.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.100f, 7.000f), end = Offset(14.641f, 15.436f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 15.75C6.5 15.3358 6.83579 15 7.25 15H10.25C10.6642 15 11 15.3358 11 15.75C11 16.1642 10.6642 16.5 10.25 16.5H7.25C6.83579 16.5 6.5 16.1642 6.5 15.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.600f, 15.000f), end = Offset(6.383f, 17.818f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M6.5 15.75C6.5 15.3358 6.83579 15 7.25 15H10.25C10.6642 15 11 15.3358 11 15.75C11 16.1642 10.6642 16.5 10.25 16.5H7.25C6.83579 16.5 6.5 16.1642 6.5 15.75Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFF921F), 1.0000f to Color(0xFFCA6407), start = Offset(5.100f, 7.000f), end = Offset(14.641f, 15.436f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Database: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Database", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M18.3277 7.11673C18.9156 6.82277 19.4979 6.45065 20 6.00003V18C20 20.2091 16.4183 22 12 22C7.58172 22 4 20.2091 4 18V6.00003C4.50211 6.45065 5.08441 6.82277 5.67233 7.11673C7.36922 7.96518 9.60849 8.44666 12 8.44666C14.3915 8.44666 16.6308 7.96518 18.3277 7.11673Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF29C3FF), 1.0000f to Color(0xFF367AF2), start = Offset(7.777f, 2.396f), end = Offset(16.435f, 20.577f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M18.3277 7.11673C18.9156 6.82277 19.4979 6.45065 20 6.00003V18C20 20.2091 16.4183 22 12 22C7.58172 22 4 20.2091 4 18V6.00003C4.50211 6.45065 5.08441 6.82277 5.67233 7.11673C7.36922 7.96518 9.60849 8.44666 12 8.44666C14.3915 8.44666 16.6308 7.96518 18.3277 7.11673Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.5329f to Color(0x00FF6CE8), 1.0000f to Color(0xFFFF6CE8), start = Offset(14.476f, 7.965f), end = Offset(17.647f, 23.721f)),
                fillAlpha = 0.700f
            )
            addPath(
                pathData = PathParser().parsePathString("M12 10C16.4183 10 20 8.20914 20 6C20 3.79086 16.4183 2 12 2C7.58172 2 4 3.79086 4 6C4 8.20914 7.58172 10 12 10Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF58AAFE), 1.0000f to Color(0xFF6CE0FF), start = Offset(26.000f, 14.000f), end = Offset(16.755f, -2.828f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val Globe: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Globe", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12 22C17.5229 22 22 17.5228 22 12C22 6.47715 17.5229 2 12 2C6.47715 2 2 6.47715 2 12C2 17.5228 6.47715 22 12 22Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF29C3FF), 1.0000f to Color(0xFF2052CB), start = Offset(6.444f, 5.333f), end = Offset(20.889f, 18.667f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M9.11536 2.42239C8.79436 2.9207 8.51137 3.49638 8.26573 4.12602C7.78572 5.35643 7.42673 6.84886 7.21597 8.5H2.62977C2.44914 8.98338 2.30484 9.48449 2.2002 10H7.06886C7.02353 10.6505 7.00016 11.319 7.00016 12C7.00016 13.0354 7.05419 14.0418 7.15722 15H2.45796C2.62114 15.5196 2.82559 16.0208 3.06745 16.5H7.36498C7.57989 17.7553 7.88468 18.8972 8.26573 19.874C8.51137 20.5036 8.79436 21.0793 9.11536 21.5776C10.0288 21.8524 10.9972 22 12.0002 22C13.0031 22 13.9715 21.8524 14.885 21.5776C15.206 21.0793 15.4889 20.5036 15.7346 19.874C16.1156 18.8972 16.4204 17.7553 16.6353 16.5H20.9329C21.1747 16.0208 21.3792 15.5196 21.5424 15H16.8431C16.9461 14.0418 17.0002 13.0354 17.0002 12C17.0002 11.319 16.9768 10.6505 16.9315 10H21.8001C21.6955 9.48449 21.5512 8.98338 21.3706 8.5H16.7843C16.5736 6.84886 16.2146 5.35643 15.7346 4.12602C15.4889 3.49638 15.206 2.9207 14.885 2.42239C13.9715 2.14765 13.0031 2 12.0002 2C10.9972 2 10.0288 2.14765 9.11536 2.42239ZM8.72894 8.5C8.92888 7.03063 9.25148 5.72645 9.66316 4.67118C10.0221 3.75104 10.4339 3.05889 10.8575 2.60897C11.2776 2.16296 11.6622 2 12.0002 2C12.3381 2 12.7228 2.16296 13.1428 2.60897C13.5665 3.05889 13.9782 3.75104 14.3372 4.67118C14.7488 5.72645 15.0714 7.03063 15.2714 8.5H8.72894ZM12.0002 22C12.3381 22 12.7228 21.837 13.1428 21.391C13.5665 20.9411 13.9782 20.249 14.3372 19.3288C14.6528 18.5197 14.9161 17.5641 15.1119 16.5H8.88841C9.08419 17.5641 9.34749 18.5197 9.66316 19.3288C10.0221 20.249 10.4339 20.9411 10.8575 21.391C11.2776 21.837 11.6622 22 12.0002 22ZM8.50016 12C8.50016 13.0476 8.55834 14.0545 8.6664 15H15.3339C15.442 14.0545 15.5002 13.0476 15.5002 12C15.5002 11.3139 15.4752 10.6453 15.4276 10H8.57268C8.52511 10.6453 8.50016 11.3139 8.50016 12Z").toNodes(),
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.radialGradient(0.0000f to Color(0xFF25A2F0), 0.9740f to Color(0xFF3BD5FF), center = Offset(0.000f, 0.000f), radius = 1.000f),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val TrendUp: ImageVector by lazy {
        ImageVector.Builder("FluentColor.TrendUp", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M15 6C14.4477 6 14 6.44772 14 7C14 7.55228 14.4477 8 15 8H17.0858L13.25 11.8358L11.4571 10.0429C11.0666 9.65237 10.4334 9.65237 10.0429 10.0429L6.79289 13.2929C6.40237 13.6834 6.40237 14.3166 6.79289 14.7071C7.18342 15.0976 7.81658 15.0976 8.20711 14.7071L10.75 12.1642L12.5429 13.9571C12.9334 14.3476 13.5666 14.3476 13.9571 13.9571L18.5007 9.41353L18.5 11.4997C18.4998 12.052 18.9474 12.4998 19.4997 12.5C20.052 12.5002 20.4998 12.0526 20.5 11.5003L20.5015 7.00033C20.5016 6.73505 20.3962 6.48062 20.2087 6.29301C20.0211 6.1054 19.7667 6 19.5015 6H15Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF0FAFFF), 0.4455f to Color(0xFF9C6CFE), 0.9569f to Color(0xFFE656EB), start = Offset(5.423f, 14.500f), end = Offset(24.458f, 7.097f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M5 4C5 3.44772 4.55228 3 4 3C3.44772 3 3 3.44772 3 4V17.5C3 19.433 4.567 21 6.5 21H20C20.5523 21 21 20.5523 21 20C21 19.4477 20.5523 19 20 19H6.5C5.67157 19 5 18.3284 5 17.5V4Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF70777D), 1.0000f to Color(0xFFB9C0C7), start = Offset(19.312f, 4.125f), end = Offset(3.560f, 27.580f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val AvgMetric: ImageVector by lazy {
        ImageVector.Builder("FluentColor.AvgMetric", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2C17.5228 2 22 6.47715 22 12Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFF4F4F4), 1.0000f to Color(0xFFCBCBCB), start = Offset(9.143f, 2.000f), end = Offset(16.805f, 20.922f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M7.93414 16.0659C8.22703 16.3588 8.22703 16.8336 7.93414 17.1265C7.64124 17.4194 7.16637 17.4194 6.87348 17.1265C4.04217 14.2952 4.04217 9.70478 6.87348 6.87348C8.71833 5.02862 11.3099 4.38674 13.6724 4.94459C14.0755 5.03978 14.3251 5.44375 14.2299 5.84688C14.1347 6.25 13.7308 6.49964 13.3276 6.40444C11.45 5.96107 9.39622 6.47205 7.93414 7.93414C5.68862 10.1797 5.68862 13.8204 7.93414 16.0659ZM17.8879 9.14151C18.2789 9.00477 18.7067 9.21089 18.8435 9.60189C19.7333 12.1463 19.1624 15.0907 17.1265 17.1265C16.8336 17.4194 16.3588 17.4194 16.0659 17.1265C15.773 16.8336 15.773 16.3588 16.0659 16.0659C17.6791 14.4526 18.1344 12.1183 17.4276 10.097C17.2908 9.70605 17.497 9.27824 17.8879 9.14151Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.radialGradient(0.0000f to Color(0xFF42B870), 0.5014f to Color(0xFFFF921F), 1.0000f to Color(0xFFE82C41), center = Offset(0.000f, 0.000f), radius = 1.000f),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M7.93414 16.0659C8.22703 16.3588 8.22703 16.8336 7.93414 17.1265C7.64124 17.4194 7.16637 17.4194 6.87348 17.1265C4.04217 14.2952 4.04217 9.70478 6.87348 6.87348C8.71833 5.02862 11.3099 4.38674 13.6724 4.94459C14.0755 5.03978 14.3251 5.44375 14.2299 5.84688C14.1347 6.25 13.7308 6.49964 13.3276 6.40444C11.45 5.96107 9.39622 6.47205 7.93414 7.93414C5.68862 10.1797 5.68862 13.8204 7.93414 16.0659ZM17.8879 9.14151C18.2789 9.00477 18.7067 9.21089 18.8435 9.60189C19.7333 12.1463 19.1624 15.0907 17.1265 17.1265C16.8336 17.4194 16.3588 17.4194 16.0659 17.1265C15.773 16.8336 15.773 16.3588 16.0659 16.0659C17.6791 14.4526 18.1344 12.1183 17.4276 10.097C17.2908 9.70605 17.497 9.27824 17.8879 9.14151Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0x0042B870), 0.5799f to Color(0xFF42B870), start = Offset(8.500f, 14.000f), end = Offset(6.179f, 16.715f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M7.93414 16.0659C8.22703 16.3588 8.22703 16.8336 7.93414 17.1265C7.64124 17.4194 7.16637 17.4194 6.87348 17.1265C4.04217 14.2952 4.04217 9.70478 6.87348 6.87348C8.71833 5.02862 11.3099 4.38674 13.6724 4.94459C14.0755 5.03978 14.3251 5.44375 14.2299 5.84688C14.1347 6.25 13.7308 6.49964 13.3276 6.40444C11.45 5.96107 9.39622 6.47205 7.93414 7.93414C5.68862 10.1797 5.68862 13.8204 7.93414 16.0659ZM17.8879 9.14151C18.2789 9.00477 18.7067 9.21089 18.8435 9.60189C19.7333 12.1463 19.1624 15.0907 17.1265 17.1265C16.8336 17.4194 16.3588 17.4194 16.0659 17.1265C15.773 16.8336 15.773 16.3588 16.0659 16.0659C17.6791 14.4526 18.1344 12.1183 17.4276 10.097C17.2908 9.70605 17.497 9.27824 17.8879 9.14151Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0x00E82C41), 0.5625f to Color(0xFFE82C41), start = Offset(15.480f, 14.395f), end = Offset(17.818f, 16.714f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M15.8793 6.66724C16.1063 6.47289 16.4392 6.46645 16.6736 6.65188C16.9079 6.83731 16.9782 7.1627 16.8413 7.42835L16.7121 7.67855C16.6297 7.83794 16.5114 8.06617 16.3683 8.34171C16.082 8.89271 15.6956 9.63332 15.2957 10.3912C14.896 11.1485 14.4816 11.9253 14.1396 12.5478C13.9688 12.8588 13.8144 13.1343 13.688 13.3509C13.5705 13.5523 13.455 13.742 13.369 13.8507C12.7265 14.6628 11.5473 14.8003 10.7352 14.1579C9.92306 13.5154 9.78556 12.3362 10.428 11.524C10.514 11.4154 10.6721 11.2593 10.8411 11.0985C11.0228 10.9257 11.2554 10.7121 11.5187 10.4743C12.0459 9.99823 12.7065 9.41624 13.3516 8.85308C13.9971 8.28953 14.6289 7.74314 15.0993 7.33775C15.3345 7.13502 15.5294 6.96748 15.6656 6.85058L15.8793 6.66724Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF0FAFFF), 1.0000f to Color(0xFF2764E7), start = Offset(10.023f, 6.517f), end = Offset(15.173f, 13.140f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val StatusSuccess: ImageVector by lazy {
        ImageVector.Builder("FluentColor.StatusSuccess", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12 2C17.5228 2 22 6.47715 22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF52D17C), 1.0000f to Color(0xFF22918B), start = Offset(2.714f, 5.750f), end = Offset(16.517f, 20.090f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M15.2197 8.96967L10.75 13.4393L8.78033 11.4697C8.48744 11.1768 8.01256 11.1768 7.71967 11.4697C7.42678 11.7626 7.42678 12.2374 7.71967 12.5303L10.2197 15.0303C10.5126 15.3232 10.9874 15.3232 11.2803 15.0303L16.2803 10.0303C16.5732 9.73744 16.5732 9.26256 16.2803 8.96967C15.9874 8.67678 15.5126 8.67678 15.2197 8.96967Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFFFFFF), 1.0000f to Color(0xFFE3FFD9), start = Offset(9.188f, 9.413f), end = Offset(10.681f, 16.713f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val StatusWarning: ImageVector by lazy {
        ImageVector.Builder("FluentColor.StatusWarning", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M10.0297 3.65893C10.8859 2.1111 13.1111 2.11108 13.9673 3.65888L21.7131 17.6603C22.5427 19.16 21.4581 20.9995 19.7443 20.9995H4.25323C2.53945 20.9995 1.45483 19.16 2.28438 17.6604L10.0297 3.65893Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFFCD0F), 1.0000f to Color(0xFFFE8401), start = Offset(5.125f, -0.393f), end = Offset(16.719f, 23.477f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M12.9973 17.0009C12.9973 16.4494 12.5502 16.0022 11.9987 16.0022C11.4471 16.0022 11 16.4494 11 17.0009C11 17.5524 11.4471 17.9996 11.9987 17.9996C12.5502 17.9996 12.9973 17.5524 12.9973 17.0009ZM12.7381 9.14764C12.6882 8.7816 12.3742 8.4997 11.9945 8.5C11.5802 8.50033 11.2447 8.83639 11.2451 9.2506L11.2487 13.7522L11.2556 13.854C11.3055 14.22 11.6196 14.5019 11.9993 14.5016C12.4135 14.5013 12.749 14.1652 12.7487 13.751L12.7451 9.2494L12.7381 9.14764Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFF4A4A4A), 1.0000f to Color(0xFF212121), start = Offset(9.336f, 8.500f), end = Offset(13.752f, 18.405f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val StatusError: ImageVector by lazy {
        ImageVector.Builder("FluentColor.StatusError", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12 2C17.5228 2 22 6.47715 22 12C22 17.5228 17.5228 22 12 22C6.47715 22 2 17.5228 2 12C2 6.47715 6.47715 2 12 2Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFF83F54), 1.0000f to Color(0xFFCA2134), start = Offset(5.125f, 3.250f), end = Offset(18.250f, 22.625f)),
                fillAlpha = 1.000f
            )
            addPath(
                pathData = PathParser().parsePathString("M15.5303 8.46967L15.4462 8.39705C15.1852 8.2034 14.827 8.20101 14.5636 8.38988L14.4697 8.46967L12 10.939L9.53033 8.46967L9.44621 8.39705C9.18522 8.2034 8.82701 8.20101 8.56362 8.38988L8.46967 8.46967L8.39705 8.55379C8.2034 8.81478 8.20101 9.17299 8.38988 9.43638L8.46967 9.53033L10.939 12L8.46967 14.4697L8.39705 14.5538C8.2034 14.8148 8.20101 15.173 8.38988 15.4364L8.46967 15.5303L8.55379 15.6029C8.81478 15.7966 9.17299 15.799 9.43638 15.6101L9.53033 15.5303L12 13.061L14.4697 15.5303L14.5538 15.6029C14.8148 15.7966 15.173 15.799 15.4364 15.6101L15.5303 15.5303L15.6029 15.4462C15.7966 15.1852 15.799 14.827 15.6101 14.5636L15.5303 14.4697L13.061 12L15.5303 9.53033L15.6029 9.44621C15.7966 9.18522 15.799 8.82701 15.6101 8.56362L15.5303 8.46967Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(0.0000f to Color(0xFFFDFDFD), 1.0000f to Color(0xFFFECBE6), start = Offset(8.685f, 12.332f), end = Offset(12.591f, 16.392f)),
                fillAlpha = 1.000f
            )
        }.build()
    }

    val ExplorerBox: ImageVector by lazy {
        ImageVector.Builder("FluentColor.ExplorerBox", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M13.4089 2.51301C12.5053 2.14671 11.4947 2.14671 10.5911 2.51301L8.40058 3.40106L17.9928 7.13136L21.3671 5.82763C21.2312 5.7149 21.0769 5.62165 20.9075 5.55298L13.4089 2.51301ZM22 7.19118L12.7498 10.7651V21.6883C12.9736 21.6426 13.1943 21.5762 13.4089 21.4892L20.9075 18.4493C21.5679 18.1815 22 17.5401 22 16.8275V7.19118ZM11.2498 21.6882V10.7651L2 7.19134V16.8275C2 17.5401 2.43211 18.1815 3.09252 18.4493L10.5911 21.4892C10.8056 21.5762 11.0261 21.6425 11.2498 21.6882ZM2.63273 5.82774L11.9998 9.44684L15.9168 7.93346L6.37434 4.22251L3.09252 5.55298C2.92308 5.62167 2.76867 5.71496 2.63273 5.82774Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFFF5B83D), Color(0xFFC47A12)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val Scan: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Scan", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M6,2H18A4,4 0 0 1 22,6V18A4,4 0 0 1 18,22H6A4,4 0 0 1 2,18V6A4,4 0 0 1 6,2Z").toNodes(),
                fill = Brush.linearGradient(colors = listOf(Color(0xFF1B8FE8), Color(0xFF005FB8)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
            group(scaleX = 0.72f, scaleY = 0.72f, pivotX = 12f, pivotY = 12f) {
                addPath(
                    pathData = PathParser().parsePathString("M2 6C2 4.34315 3.34315 3 5 3H6.5C7.05228 3 7.5 3.44772 7.5 4C7.5 4.55228 7.05228 5 6.5 5H5C4.44772 5 4 5.44772 4 6V7.5C4 8.05228 3.55228 8.5 3 8.5C2.44772 8.5 2 8.05228 2 7.5V6ZM16.5 4C16.5 3.44772 16.9477 3 17.5 3H19C20.6569 3 22 4.34315 22 6V7.5C22 8.05228 21.5523 8.5 21 8.5C20.4477 8.5 20 8.05228 20 7.5V6C20 5.44772 19.5523 5 19 5H17.5C16.9477 5 16.5 4.55228 16.5 4ZM3 15.5C3.55228 15.5 4 15.9477 4 16.5V18C4 18.5523 4.44772 19 5 19H6.5C7.05228 19 7.5 19.4477 7.5 20C7.5 20.5523 7.05228 21 6.5 21H5C3.34315 21 2 19.6569 2 18V16.5C2 15.9477 2.44772 15.5 3 15.5ZM21 15.5C21.5523 15.5 22 15.9477 22 16.5V18C22 19.6569 20.6569 21 19 21H17.5C16.9477 21 16.5 20.5523 16.5 20C16.5 19.4477 16.9477 19 17.5 19H19C19.5523 19 20 18.5523 20 18V16.5C20 15.9477 20.4477 15.5 21 15.5ZM6 6.75C6.55228 6.75 7 7.19772 7 7.75V16.25C7 16.8023 6.55228 17.25 6 17.25C5.44772 17.25 5 16.8023 5 16.25V7.75C5 7.19772 5.44772 6.75 6 6.75ZM11 7.75C11 7.19772 10.5523 6.75 10 6.75C9.44772 6.75 9 7.19772 9 7.75V16.25C9 16.8023 9.44772 17.25 10 17.25C10.5523 17.25 11 16.8023 11 16.25V7.75ZM14 6.75C14.5523 6.75 15 7.19772 15 7.75V16.25C15 16.8023 14.5523 17.25 14 17.25C13.4477 17.25 13 16.8023 13 16.25V7.75C13 7.19772 13.4477 6.75 14 6.75ZM19 7.75C19 7.19772 18.5523 6.75 18 6.75C17.4477 6.75 17 7.19772 17 7.75V16.25C17 16.8023 17.4477 17.25 18 17.25C18.5523 17.25 19 16.8023 19 16.25V7.75Z").toNodes(),
                    pathFillType = PathFillType.NonZero,
                    fill = SolidColor(Color.White)
                )
            }
        }.build()
    }

    val Excel: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Excel", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M8.5 13.25C8.5 13.1119 8.61193 13 8.75 13H10V14.5H8.5V13.25ZM8.5 16H10V17.5H8.75C8.61193 17.5 8.5 17.3881 8.5 17.25V16ZM15.5 17.25V16H11.5V17.5H15.25C15.3881 17.5 15.5 17.3881 15.5 17.25ZM11.5 13V14.5H15.5V13.25C15.5 13.1119 15.3881 13 15.25 13H11.5ZM12 8V2H6C4.89543 2 4 2.89543 4 4V20C4 21.1046 4.89543 22 6 22H18C19.1046 22 20 21.1046 20 20V10H14C12.8954 10 12 9.10457 12 8ZM8.75 11.5H15.25C16.2165 11.5 17 12.2835 17 13.25V17.25C17 18.2165 16.2165 19 15.25 19H8.75C7.7835 19 7 18.2165 7 17.25V13.25C7 12.2835 7.7835 11.5 8.75 11.5ZM13.5 8V2.5L19.5 8.5H14C13.7239 8.5 13.5 8.27614 13.5 8Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF21A366), Color(0xFF107C41)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val Bag: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Bag", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M7 5V7H5.5C4.67157 7 4 7.67157 4 8.5V18C4 20.2091 5.79086 22 8 22H14.0095C13.3799 21.2588 13 20.2988 13 19.25V5C13 4.66563 12.9453 4.34403 12.8443 4.04367C13.1195 3.71156 13.535 3.5 14 3.5C14.8284 3.5 15.5 4.17157 15.5 5V7H14.5V19.25C14.5 20.7688 15.7312 22 17.25 22C18.7688 22 20 20.7688 20 19.25V8.5C20 7.67157 19.3284 7 18.5 7H17V5C17 3.34315 15.6569 2 14 2C13.2317 2 12.5308 2.28886 12 2.7639C11.4692 2.28886 10.7684 2 10 2C8.34315 2 7 3.34315 7 5ZM8.5 5C8.5 4.17157 9.17157 3.5 10 3.5C10.8284 3.5 11.5 4.17157 11.5 5V7H8.5V5Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF3AA0F3), Color(0xFF005FB8)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val Wallet: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Wallet", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M3 5V17.75C3 19.5449 4.45508 21 6.25 21H18.25C20.0449 21 21.5 19.5449 21.5 17.75V9.25C21.5 7.71321 20.4333 6.42555 19 6.08697V5.25C19 4.00736 17.9926 3 16.75 3H5.25C4.09186 3 3.13809 3.87501 3.01373 5H3ZM5.25 6C4.83579 6 4.5 5.66421 4.5 5.25C4.5 4.83579 4.83579 4.5 5.25 4.5H16.75C17.1642 4.5 17.5 4.83579 17.5 5.25V6H5.25ZM16.25 13H18.25C18.6642 13 19 13.3358 19 13.75C19 14.1642 18.6642 14.5 18.25 14.5H16.25C15.8358 14.5 15.5 14.1642 15.5 13.75C15.5 13.3358 15.8358 13 16.25 13Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF2886DE), Color(0xFF005FB8)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val Money: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Money", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M2 6.75C2 5.7835 2.7835 5 3.75 5H17.25C18.2165 5 19 5.7835 19 6.75V15.25C19 16.2165 18.2165 17 17.25 17H3.75C2.7835 17 2 16.2165 2 15.25V6.75ZM5 6.25V7.25C5 7.66421 4.66421 8 4.25 8H3.25V9.5H4.25C5.49264 9.5 6.5 8.49264 6.5 7.25V6.25H5ZM10.5 13.5C11.7426 13.5 12.75 12.4926 12.75 11.25C12.75 10.0074 11.7426 9 10.5 9C9.25736 9 8.25 10.0074 8.25 11.25C8.25 12.4926 9.25736 13.5 10.5 13.5ZM3.25 14H4.25C4.66421 14 5 14.3358 5 14.75V15.75H6.5V14.75C6.5 13.5074 5.49264 12.5 4.25 12.5H3.25V14ZM16 14.75C16 14.3358 16.3358 14 16.75 14H17.75V12.5H16.75C15.5074 12.5 14.5 13.5074 14.5 14.75V15.75H16V14.75ZM16 7.25V6.25H14.5V7.25C14.5 8.49264 15.5074 9.5 16.75 9.5H17.75V8H16.75C16.3358 8 16 7.66421 16 7.25ZM4.40135 18.5C4.92006 19.3967 5.88958 20 7 20H17.25C19.8734 20 22 17.8734 22 15.25V10C22 8.88958 21.3967 7.92006 20.5 7.40135V15.25C20.5 17.0449 19.0449 18.5 17.25 18.5H4.40135Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF27AE60), Color(0xFF107C10)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val Bank: ImageVector by lazy {
        ImageVector.Builder("FluentColor.Bank", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M10.9684 2.32465C11.583 1.87616 12.417 1.87616 13.0316 2.32465L20.4534 7.7406C21.4299 8.45315 20.9268 9.99835 19.7189 10.0003H4.28108C3.07318 9.99835 2.57011 8.45315 3.54657 7.7406L10.9684 2.32465ZM13 6.25034C13 5.69805 12.5523 5.25034 12 5.25034C11.4477 5.25034 11 5.69805 11 6.25034C11 6.80262 11.4477 7.25034 12 7.25034C12.5523 7.25034 13 6.80262 13 6.25034ZM11.25 16.0003H9.25V11.0003H11.25V16.0003ZM14.75 16.0003H12.75V11.0003H14.75V16.0003ZM18.5 16.0003H16.25V11.0003H18.5V16.0003ZM18.75 17.0003H5.25C4.00736 17.0003 3 18.0077 3 19.2503V19.7503C3 20.1645 3.33579 20.5003 3.75 20.5003H20.25C20.6642 20.5003 21 20.1645 21 19.7503V19.2503C21 18.0077 19.9926 17.0003 18.75 17.0003ZM7.75 16.0003H5.5V11.0003H7.75V16.0003Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF00A3B4), Color(0xFF006B78)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val QrCode: ImageVector by lazy {
        ImageVector.Builder("FluentColor.QrCode", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M8 6H6V8H8V6ZM3 5.5C3 4.11929 4.11929 3 5.5 3H8.5C9.88071 3 11 4.11929 11 5.5V8.5C11 9.88071 9.88071 11 8.5 11H5.5C4.11929 11 3 9.88071 3 8.5V5.5ZM5.5 5C5.22386 5 5 5.22386 5 5.5V8.5C5 8.77614 5.22386 9 5.5 9H8.5C8.77614 9 9 8.77614 9 8.5V5.5C9 5.22386 8.77614 5 8.5 5H5.5ZM6 16H8V18H6V16ZM3 15.5C3 14.1193 4.11929 13 5.5 13H8.5C9.88071 13 11 14.1193 11 15.5V18.5C11 19.8807 9.88071 21 8.5 21H5.5C4.11929 21 3 19.8807 3 18.5V15.5ZM5.5 15C5.22386 15 5 15.2239 5 15.5V18.5C5 18.7761 5.22386 19 5.5 19H8.5C8.77614 19 9 18.7761 9 18.5V15.5C9 15.2239 8.77614 15 8.5 15H5.5ZM18 6H16V8H18V6ZM15.5 3C14.1193 3 13 4.11929 13 5.5V8.5C13 9.88071 14.1193 11 15.5 11H18.5C19.8807 11 21 9.88071 21 8.5V5.5C21 4.11929 19.8807 3 18.5 3H15.5ZM15 5.5C15 5.22386 15.2239 5 15.5 5H18.5C18.7761 5 19 5.22386 19 5.5V8.5C19 8.77614 18.7761 9 18.5 9H15.5C15.2239 9 15 8.77614 15 8.5V5.5ZM13 13H15.75V15.75H13V13ZM18.25 15.75H15.75V18.25H13V21H15.75V18.25H18.25V21H21V18.25H18.25V15.75ZM18.25 15.75V13H21V15.75H18.25Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF1B8FE8), Color(0xFF005FB8)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

    val StatusInfo: ImageVector by lazy {
        ImageVector.Builder("FluentColor.StatusInfo", 24.dp, 24.dp, 24f, 24f).apply {
            addPath(
                pathData = PathParser().parsePathString("M12.0016 1.99902C17.5253 1.99902 22.0031 6.47687 22.0031 12.0006C22.0031 17.5243 17.5253 22.0021 12.0016 22.0021C6.47785 22.0021 2 17.5243 2 12.0006C2 6.47687 6.47785 1.99902 12.0016 1.99902ZM12 10.5C11.5858 10.5 11.25 10.8358 11.25 11.25V16.25C11.25 16.6642 11.5858 17 12 17C12.4142 17 12.75 16.6642 12.75 16.25V11.25C12.75 10.8358 12.4142 10.5 12 10.5ZM12 9C12.5523 9 13 8.55228 13 8C13 7.44772 12.5523 7 12 7C11.4477 7 11 7.44772 11 8C11 8.55228 11.4477 9 12 9Z").toNodes(),
                pathFillType = PathFillType.NonZero,
                fill = Brush.linearGradient(colors = listOf(Color(0xFF2B88D8), Color(0xFF005FB8)), start = Offset(2f, 2f), end = Offset(22f, 22f))
            )
        }.build()
    }

}

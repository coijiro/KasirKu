package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import com.example.ui.icons.PhosphorPack
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppTab
import com.example.data.ToastKind
import com.example.data.ToastMessage
import com.example.ui.theme.Amber600
import com.example.ui.theme.CanvasEnd
import com.example.ui.theme.CanvasMid
import com.example.ui.theme.CanvasStart
import com.example.ui.theme.CardBorder
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald500
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo800
import com.example.ui.theme.Indigo900
import com.example.ui.theme.Indigo950
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Rose600
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate50
import com.example.ui.theme.Slate500
import com.example.ui.theme.Slate600
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate900
import com.example.ui.theme.SpaceGroteskFontFamily
import kotlinx.coroutines.delay
import java.util.Calendar

@Composable
fun KasirCoreBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier.background(
            brush = Brush.linearGradient(
                colors = listOf(CanvasStart, CanvasMid, CanvasEnd),
                start = Offset(0f, 0f),
                end = Offset(900f, 1800f)
            )
        )
    ) {
        content()
    }
}

@Composable
fun KasirCoreAnimatedLogo(modifier: Modifier = Modifier.size(40.dp)) {
    var hh by remember { mutableStateOf("12") }
    var mm by remember { mutableStateOf("00") }
    var colonOn by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        while (true) {
            val cal = Calendar.getInstance()
            hh = cal.get(Calendar.HOUR_OF_DAY).toString().padStart(2, '0')
            mm = cal.get(Calendar.MINUTE).toString().padStart(2, '0')
            colonOn = !colonOn
            delay(500L)
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "paperPrint")
    val paperOffset by infiniteTransition.animateFloat(
        initialValue = 3f,
        targetValue = -2.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "paperY"
    )

    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val s = size.width / 48f
            // Animated printing paper
            clipRect(left = 13f * s, top = 0f, right = 35f * s, bottom = 15f * s) {
                val dy = paperOffset * s
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        listOf(PureWhite, Indigo100),
                        startY = 2f * s + dy,
                        endY = 16f * s + dy
                    ),
                    topLeft = Offset(16.5f * s, 2.5f * s + dy),
                    size = Size(15f * s, 14f * s),
                    cornerRadius = CornerRadius(2f * s, 2f * s)
                )
                drawRoundRect(
                    color = Indigo500,
                    topLeft = Offset(16.5f * s, 2.5f * s + dy),
                    size = Size(15f * s, 14f * s),
                    cornerRadius = CornerRadius(2f * s, 2f * s),
                    style = Stroke(width = 1.3f * s)
                )
                drawLine(
                    color = Indigo500,
                    start = Offset(19.5f * s, 6.5f * s + dy),
                    end = Offset(28.5f * s, 6.5f * s + dy),
                    strokeWidth = 1.4f * s,
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = Slate400,
                    start = Offset(19.5f * s, 9.8f * s + dy),
                    end = Offset(25.5f * s, 9.8f * s + dy),
                    strokeWidth = 1.4f * s,
                    cap = StrokeCap.Round
                )
            }
            // Paper slot
            drawRoundRect(
                color = Indigo950,
                topLeft = Offset(14.5f * s, 13.2f * s),
                size = Size(19f * s, 2.6f * s),
                cornerRadius = CornerRadius(1.3f * s, 1.3f * s)
            )
            // Body
            drawRoundRect(
                brush = Brush.linearGradient(
                    colors = listOf(Indigo600, Indigo900),
                    start = Offset(11f * s, 12f * s),
                    end = Offset(37f * s, 44f * s)
                ),
                topLeft = Offset(11f * s, 14.5f * s),
                size = Size(26f * s, 30f * s),
                cornerRadius = CornerRadius(5.5f * s, 5.5f * s)
            )
            drawRoundRect(
                color = Indigo950,
                topLeft = Offset(11f * s, 14.5f * s),
                size = Size(26f * s, 30f * s),
                cornerRadius = CornerRadius(5.5f * s, 5.5f * s),
                style = Stroke(width = 0.9f * s)
            )
            // Screen
            drawRoundRect(
                color = Slate900,
                topLeft = Offset(14f * s, 18f * s),
                size = Size(20f * s, 12.5f * s),
                cornerRadius = CornerRadius(2.5f * s, 2.5f * s)
            )
            drawRoundRect(
                color = Indigo500,
                topLeft = Offset(14f * s, 18f * s),
                size = Size(20f * s, 12.5f * s),
                cornerRadius = CornerRadius(2.5f * s, 2.5f * s),
                style = Stroke(width = 0.8f * s)
            )
            // Keypad row 1
            val keyColor1 = Indigo200.copy(alpha = 0.92f)
            val keyColor2 = Indigo200.copy(alpha = 0.82f)
            listOf(14.5f, 21.75f, 29f).forEach { kx ->
                drawRoundRect(
                    color = keyColor1,
                    topLeft = Offset(kx * s, 33f * s),
                    size = Size(4.5f * s, 2.8f * s),
                    cornerRadius = CornerRadius(1f * s, 1f * s)
                )
            }
            // Keypad row 2
            listOf(14.5f, 21.75f).forEach { kx ->
                drawRoundRect(
                    color = keyColor2,
                    topLeft = Offset(kx * s, 37.6f * s),
                    size = Size(4.5f * s, 2.8f * s),
                    cornerRadius = CornerRadius(1f * s, 1f * s)
                )
            }
            // Emerald enter key
            drawRoundRect(
                color = Emerald500,
                topLeft = Offset(29f * s, 37.6f * s),
                size = Size(4.5f * s, 2.8f * s),
                cornerRadius = CornerRadius(1f * s, 1f * s)
            )
        }
        // Live digital clock inside terminal screen
        Row(
            modifier = Modifier.padding(top = 0.5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = hh,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 4.9.sp,
                color = Emerald400,
                lineHeight = 5.sp
            )
            Text(
                text = ":",
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 4.9.sp,
                color = Emerald400.copy(alpha = if (colonOn) 1f else 0.25f),
                lineHeight = 5.sp
            )
            Text(
                text = mm,
                fontFamily = JetBrainsMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 4.9.sp,
                color = Emerald400,
                lineHeight = 5.sp
            )
        }
    }
}

private val FrostedNavbarColors = listOf(
    Indigo50.copy(alpha = 0.94f),
    Slate100.copy(alpha = 0.96f),
    Indigo100.copy(alpha = 0.94f)
)
private val FrostedNavbarBrush = Brush.linearGradient(colors = FrostedNavbarColors)
private val FrostedNavbarBorderColor = Indigo500.copy(alpha = 0.16f)
private val FrostedNavbarShadowColor = Indigo600.copy(alpha = 0.14f)

@Composable
fun KasirTopNavbar(tagline: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                ambientColor = FrostedNavbarShadowColor,
                spotColor = FrostedNavbarShadowColor
            )
            .background(brush = FrostedNavbarBrush)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            KasirCoreAnimatedLogo(modifier = Modifier.size(40.dp))
            Spacer(Modifier.width(10.dp))
            Column {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.ExtraBold,
                                color = Slate900,
                                fontSize = 18.sp
                            )
                        ) { append("Kasir") }
                        withStyle(
                            SpanStyle(
                                fontFamily = SpaceGroteskFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = Indigo600,
                                fontSize = 18.sp
                            )
                        ) { append("Ku") }
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 20.sp
                )
                Text(
                    text = tagline,
                    fontFamily = InterFontFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 10.5.sp,
                    color = Slate600,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 13.sp
                )
            }
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(FrostedNavbarBorderColor)
        )
    }
}

@Composable
fun FloatingGlassDock(
    activeTab: AppTab,
    labelHistory: String,
    labelProducts: String,
    labelPos: String,
    labelReports: String,
    labelProfile: String,
    onSelect: (AppTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = remember(labelHistory, labelProducts, labelPos, labelReports, labelProfile) {
        listOf(
            Triple(AppTab.HISTORY, labelHistory, PhosphorPack.Fill.ClockCounterClockwise to PhosphorPack.Regular.ClockCounterClockwise),
            Triple(AppTab.PRODUCTS, labelProducts, PhosphorPack.Fill.Package to PhosphorPack.Regular.Package),
            Triple(AppTab.POS, labelPos, PhosphorPack.Fill.Barcode to PhosphorPack.Regular.Barcode),
            Triple(AppTab.REPORTS, labelReports, PhosphorPack.Fill.ChartBar to PhosphorPack.Regular.ChartBar),
            Triple(AppTab.PROFILE, labelProfile, PhosphorPack.Fill.User to PhosphorPack.Regular.User)
        )
    }
    val dockShape = RoundedCornerShape(24.dp)
    val itemShape = RoundedCornerShape(18.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.navigationBars)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 580.dp)
                .shadow(
                    elevation = 10.dp,
                    shape = dockShape,
                    ambientColor = FrostedNavbarShadowColor,
                    spotColor = Indigo600.copy(alpha = 0.18f)
                )
                .clip(dockShape)
                .background(brush = FrostedNavbarBrush, shape = dockShape)
                .border(
                    border = BorderStroke(1.dp, FrostedNavbarBorderColor),
                    shape = dockShape
                )
        ) {
            // Subtle top specular highlight matching frosted glass navbar sheen
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 18.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color.Transparent,
                                PureWhite.copy(alpha = 0.72f),
                                Color.Transparent
                            )
                        )
                    )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(6.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEach { (tab, label, icons) ->
                    val isActive = tab == activeTab
                    val interactionSource = remember { MutableInteractionSource() }
                    val isPressed by interactionSource.collectIsPressedAsState()

                    val pressScale by animateFloatAsState(
                        targetValue = if (isPressed) 0.95f else 1f,
                        animationSpec = tween(durationMillis = 150, easing = EaseInOut),
                        label = "dockItemScale_${tab.route}"
                    )
                    val activeAlpha by animateFloatAsState(
                        targetValue = if (isActive) 1f else 0f,
                        animationSpec = tween(durationMillis = 180, easing = EaseInOut),
                        label = "dockItemActiveAlpha_${tab.route}"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = when {
                            isActive -> PureWhite
                            isPressed -> Indigo800
                            else -> Slate600
                        },
                        animationSpec = tween(durationMillis = 180, easing = EaseInOut),
                        label = "dockItemContentColor_${tab.route}"
                    )

                    val bgModifier = when {
                        activeAlpha > 0.01f -> Modifier.background(
                            brush = Brush.linearGradient(
                                listOf(
                                    Indigo600.copy(alpha = activeAlpha),
                                    Indigo500.copy(alpha = activeAlpha)
                                )
                            ),
                            shape = itemShape
                        )
                        isPressed -> Modifier.background(
                            color = Indigo500.copy(alpha = 0.10f),
                            shape = itemShape
                        )
                        else -> Modifier.background(Color.Transparent, itemShape)
                    }

                    val shadowStrength = ((activeAlpha - 0.55f) / 0.45f).coerceIn(0f, 1f)
                    val shadowModifier = if (shadowStrength > 0.01f) {
                        Modifier.shadow(
                            elevation = (5f * shadowStrength).dp,
                            shape = itemShape,
                            clip = false,
                            ambientColor = Indigo600.copy(alpha = 0.22f * shadowStrength),
                            spotColor = Indigo600.copy(alpha = 0.28f * shadowStrength)
                        )
                    } else {
                        Modifier
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 52.dp)
                            .graphicsLayer {
                                scaleX = pressScale
                                scaleY = pressScale
                            }
                            .then(shadowModifier)
                            .clip(itemShape)
                            .then(bgModifier)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(
                                    bounded = true,
                                    color = if (isActive) PureWhite.copy(alpha = 0.25f)
                                    else Indigo500.copy(alpha = 0.16f)
                                ),
                                onClick = { onSelect(tab) }
                            )
                            .testTag("nav_${tab.route}")
                            .padding(vertical = 6.dp, horizontal = 2.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (isActive) icons.first else icons.second,
                            contentDescription = label,
                            tint = contentColor,
                            modifier = Modifier.size(21.dp)
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = label,
                            color = contentColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            lineHeight = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MobileCartBar(
    itemCount: Int,
    totalText: String,
    labelViewCart: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(16.dp),
                ambientColor = Indigo900.copy(alpha = 0.25f),
                spotColor = Indigo900.copy(alpha = 0.28f)
            )
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag("mobile_cart_bar"),
        shape = RoundedCornerShape(16.dp),
        color = Indigo600
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .background(PureWhite.copy(alpha = 0.22f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = itemCount.toString(),
                        color = PureWhite,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.width(10.dp))
                Text(
                    text = labelViewCart,
                    color = PureWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = totalText,
                    color = PureWhite,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 14.sp
                )
                Spacer(Modifier.width(4.dp))
                Icon(
                    imageVector = PhosphorPack.Bold.CaretRight,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
fun ToastBanner(
    toast: ToastMessage?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = toast != null,
        enter = slideInVertically { -it } + fadeIn(),
        exit = slideOutVertically { -it } + fadeOut(),
        modifier = modifier
    ) {
        toast?.let { msg ->
            val (bg, icon, iconTint) = when (msg.kind) {
                ToastKind.SUCCESS -> Triple(PureWhite, PhosphorPack.Fill.CheckCircle, Emerald500)
                ToastKind.WARNING -> Triple(PureWhite, PhosphorPack.Fill.Warning, Amber600)
                ToastKind.ERROR -> Triple(PureWhite, PhosphorPack.Fill.XCircle, Rose600)
                ToastKind.INFO -> Triple(PureWhite, PhosphorPack.Fill.Info, Indigo600)
            }
            Surface(
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .shadow(12.dp, RoundedCornerShape(16.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss
                    ),
                shape = RoundedCornerShape(16.dp),
                color = bg,
                border = BorderStroke(1.dp, Slate200)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = msg.message,
                        color = Slate900,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.sp,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun ViewHeader(
    icon: ImageVector,
    title: String,
    subtitle: String,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .shadow(
                        elevation = 6.dp,
                        shape = RoundedCornerShape(13.dp),
                        ambientColor = Indigo600.copy(alpha = 0.35f),
                        spotColor = Indigo600.copy(alpha = 0.35f)
                    )
                    .background(
                        brush = Brush.linearGradient(listOf(Indigo600, Indigo500)),
                        shape = RoundedCornerShape(13.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = PureWhite,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Slate900,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = Slate600,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (trailing != null) {
            Spacer(Modifier.width(8.dp))
            trailing()
        }
    }
}

@Composable
fun SectionHeader(
    icon: ImageVector,
    title: String,
    subtitle: String? = null,
    iconBg: Color = Indigo50,
    iconBorder: Color = Indigo200,
    iconTint: Color = Indigo600
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .background(iconBg, RoundedCornerShape(11.dp))
                .border(1.dp, iconBorder, RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Slate900
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = Slate500
                )
            }
        }
    }
}

@Composable
fun SurfaceCard(
    modifier: Modifier = Modifier,
    padding: Dp = 16.dp,
    containerColor: Color = PureWhite,
    borderColor: Color = CardBorder,
    elevation: Dp = 5.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = elevation,
                shape = RoundedCornerShape(20.dp),
                ambientColor = Indigo900.copy(alpha = 0.08f),
                spotColor = Slate900.copy(alpha = 0.10f)
            ),
        shape = RoundedCornerShape(20.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding),
            content = content
        )
    }
}

@Composable
fun KasirSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    testTag: String = "search_input",
    onImeSearch: (() -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null
) {
    var focused by remember { mutableStateOf(false) }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .background(if (focused) PureWhite else Indigo50.copy(alpha = 0.65f), RoundedCornerShape(12.dp))
            .border(
                width = if (focused) 1.5.dp else 1.dp,
                color = if (focused) Indigo500 else Indigo200,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(start = 12.dp, end = if (trailing != null) 2.dp else 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = PhosphorPack.Regular.MagnifyingGlass,
            contentDescription = null,
            tint = if (focused) Indigo600 else Indigo500,
            modifier = Modifier.size(19.dp)
        )
        Spacer(Modifier.width(8.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            if (value.isEmpty()) {
                Text(
                    text = placeholder,
                    color = Slate500,
                    fontSize = 13.5.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                singleLine = true,
                textStyle = TextStyle(
                    fontFamily = InterFontFamily,
                    color = Slate900,
                    fontSize = 13.5.sp
                ),
                cursorBrush = SolidColor(Indigo600),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onImeSearch?.invoke() }),
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { focused = it.isFocused }
                    .testTag(testTag)
            )
        }
        trailing?.invoke()
    }
}

@Composable
fun CategoryChipsRow(
    allLabel: String,
    categories: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    val chips = remember(allLabel, categories) {
        listOf("__all__" to allLabel) + categories.map { it to it }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        chips.forEach { (key, label) ->
            val active = key == selected
            Surface(
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .clip(CircleShape)
                    .clickable { onSelect(key) },
                shape = CircleShape,
                color = if (active) Indigo600 else Indigo50.copy(alpha = 0.72f),
                border = if (active) null else BorderStroke(1.dp, Indigo200),
                shadowElevation = if (active) 3.dp else 0.dp
            ) {
                Text(
                    text = label,
                    color = if (active) PureWhite else Slate700,
                    fontSize = 12.sp,
                    fontWeight = if (active) FontWeight.Bold else FontWeight.SemiBold,
                    maxLines = 1,
                    modifier = Modifier.padding(horizontal = 13.dp, vertical = 7.dp)
                )
            }
        }
    }
}

@Composable
fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    description: String
) {
    SurfaceCard(padding = 28.dp) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .background(Indigo50, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Indigo500,
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = title,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Slate900
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = description,
                fontSize = 12.sp,
                color = Slate500
            )
        }
    }
}

@Composable
fun IndigoSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        colors = SwitchDefaults.colors(
            checkedThumbColor = PureWhite,
            checkedTrackColor = Indigo600,
            checkedBorderColor = Indigo600,
            uncheckedThumbColor = PureWhite,
            uncheckedTrackColor = Slate200,
            uncheckedBorderColor = Slate200
        )
    )
}

@Composable
fun FlagBadge(code: String, modifier: Modifier = Modifier.size(width = 20.dp, height = 14.dp)) {
    Canvas(
        modifier = modifier
            .clip(RoundedCornerShape(2.dp))
            .border(0.5.dp, Color.Black.copy(alpha = 0.12f), RoundedCornerShape(2.dp))
    ) {
        val w = size.width
        val h = size.height
        when (code.uppercase()) {
            "ID", "IDR" -> {
                drawRect(Color(0xFFE11D48), size = Size(w, h / 2f))
                drawRect(PureWhite, topLeft = Offset(0f, h / 2f), size = Size(w, h / 2f))
            }
            "EN" -> {
                drawRect(Color(0xFF012169))
                drawLine(PureWhite, Offset(0f, 0f), Offset(w, h), strokeWidth = h * 0.22f)
                drawLine(PureWhite, Offset(w, 0f), Offset(0f, h), strokeWidth = h * 0.22f)
                drawLine(Color(0xFFC8102E), Offset(0f, 0f), Offset(w, h), strokeWidth = h * 0.10f)
                drawLine(Color(0xFFC8102E), Offset(w, 0f), Offset(0f, h), strokeWidth = h * 0.10f)
                drawRect(PureWhite, topLeft = Offset(w * 0.38f, 0f), size = Size(w * 0.24f, h))
                drawRect(PureWhite, topLeft = Offset(0f, h * 0.34f), size = Size(w, h * 0.32f))
                drawRect(Color(0xFFC8102E), topLeft = Offset(w * 0.43f, 0f), size = Size(w * 0.14f, h))
                drawRect(Color(0xFFC8102E), topLeft = Offset(0f, h * 0.41f), size = Size(w, h * 0.18f))
            }
            "USD" -> {
                drawRect(PureWhite)
                for (i in 0..3) {
                    drawRect(Color(0xFFB22234), topLeft = Offset(0f, h * (i * 0.25f)), size = Size(w, h * 0.125f))
                }
                drawRect(Color(0xFF3C3B6E), size = Size(w * 0.42f, h * 0.5f))
            }
            "SGD" -> {
                drawRect(Color(0xFFEF3340), size = Size(w, h / 2f))
                drawRect(PureWhite, topLeft = Offset(0f, h / 2f), size = Size(w, h / 2f))
                drawCircle(PureWhite, radius = h * 0.15f, center = Offset(w * 0.25f, h * 0.25f))
                drawCircle(Color(0xFFEF3340), radius = h * 0.13f, center = Offset(w * 0.30f, h * 0.25f))
            }
            "MYR" -> {
                drawRect(PureWhite)
                for (i in 0..3) {
                    drawRect(Color(0xFFCC0001), topLeft = Offset(0f, h * (i * 0.25f)), size = Size(w, h * 0.125f))
                }
                drawRect(Color(0xFF010066), size = Size(w * 0.46f, h * 0.56f))
                drawCircle(Color(0xFFFFCC00), radius = h * 0.15f, center = Offset(w * 0.21f, h * 0.28f))
                drawCircle(Color(0xFF010066), radius = h * 0.12f, center = Offset(w * 0.25f, h * 0.28f))
            }
            "EUR" -> {
                drawRect(Color(0xFF003399))
                drawCircle(
                    color = Color(0xFFFFCC00),
                    radius = h * 0.28f,
                    center = Offset(w / 2f, h / 2f),
                    style = Stroke(width = 1.2f)
                )
            }
            else -> {
                val p = Path()
                drawRect(Indigo600)
                p.close()
            }
        }
    }
}

@Composable
fun CheckerboardBackground(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cell = 6.dp.toPx()
        val cols = (size.width / cell).toInt() + 1
        val rows = (size.height / cell).toInt() + 1
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                drawRect(
                    color = if ((r + c) % 2 == 0) PureWhite else Slate200,
                    topLeft = Offset(c * cell, r * cell),
                    size = Size(cell, cell)
                )
            }
        }
    }
}

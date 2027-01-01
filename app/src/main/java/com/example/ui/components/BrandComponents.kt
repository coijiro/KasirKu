package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOut
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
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
import com.example.ui.icons.FluentIcons
import com.example.ui.icons.Win11Icons
import com.example.ui.theme.Amber50
import com.example.ui.theme.Amber200
import com.example.ui.theme.CardBorder
import com.example.ui.theme.Emerald50
import com.example.ui.theme.Emerald200
import com.example.ui.theme.Emerald400
import com.example.ui.theme.Emerald500
import com.example.ui.theme.FluentBrand50
import com.example.ui.theme.FluentBrand70
import com.example.ui.theme.FluentBrand80
import com.example.ui.theme.FluentBrand150
import com.example.ui.theme.FluentBrand160
import com.example.ui.theme.FluentNeutralBg1
import com.example.ui.theme.FluentNeutralBg3
import com.example.ui.theme.FluentNeutralBg4
import com.example.ui.theme.FluentNeutralFg1
import com.example.ui.theme.FluentNeutralFg2
import com.example.ui.theme.FluentNeutralFg3
import com.example.ui.theme.FluentNeutralFgDisabled
import com.example.ui.theme.FluentStroke1
import com.example.ui.theme.FluentStroke2
import com.example.ui.theme.Indigo100
import com.example.ui.theme.Indigo200
import com.example.ui.theme.Indigo50
import com.example.ui.theme.Indigo500
import com.example.ui.theme.Indigo600
import com.example.ui.theme.Indigo900
import com.example.ui.theme.Indigo950
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LocalGradientColors
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Rose50
import com.example.ui.theme.Rose200
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate900
import com.example.ui.theme.SpaceGroteskFontFamily
import com.example.ui.theme.Win11BloomBlue
import com.example.ui.theme.Win11BloomBlueStrong
import com.example.ui.theme.Win11BloomCyanSoft
import com.example.ui.theme.Win11BloomLavender
import com.example.ui.theme.Win11BloomLavenderStrong
import com.example.ui.theme.Win11ControlBevel
import com.example.ui.theme.Win11InputBg
import com.example.ui.theme.Win11InputDisabledBg
import com.example.ui.theme.Win11LayerSurface
import com.example.ui.theme.Win11MicaBase
import com.example.ui.theme.Win11RailBg
import com.example.ui.theme.Win11TaskbarBg
import com.example.ui.theme.Win11TaskbarBorder
import com.example.ui.theme.Win11TaskbarTileBorder
import com.example.ui.theme.Win11TaskbarWashEnd
import com.example.ui.theme.Win11TaskbarWashStart
import com.example.ui.theme.Win11TextBoxBottom
import com.example.ui.theme.Win11TitleBarBg
import com.example.ui.theme.Win11TitleBarEnd
import com.example.ui.theme.Win11TitleBarMid
import com.microsoft.fluentui.theme.token.StateBrush
import com.microsoft.fluentui.theme.token.controlTokens.CardType
import com.microsoft.fluentui.theme.token.controlTokens.TabBarInfo
import com.microsoft.fluentui.theme.token.controlTokens.TabBarTokens
import com.microsoft.fluentui.theme.token.controlTokens.TabItemInfo
import com.microsoft.fluentui.theme.token.controlTokens.TabItemTokens
import com.microsoft.fluentui.theme.token.controlTokens.TabTextAlignment
import com.microsoft.fluentui.tokenized.controls.BasicCard
import com.microsoft.fluentui.tokenized.controls.BasicChip
import com.microsoft.fluentui.tokenized.controls.ToggleSwitch
import com.microsoft.fluentui.tokenized.navigation.TabBar as FluentTabBar
import com.microsoft.fluentui.tokenized.navigation.TabData

/**
 * Authentic Windows 11 (WinUI 3) control radius for TextBox, Buttons, and Chips.
 */
val FluentInputShape = RoundedCornerShape(4.dp)

/**
 * Authentic Windows 11 WinUI 3 TextBox: crisp white surface (`#FFFFFF`), `4.dp` corners,
 * `1.dp` hairline border (`#E5E5E5`), and bottom elevation lip (`#868686` unfocused ->
 * `2.dp` WinUI 3 Accent Blue `#005FB8` on focus).
 */
@Composable
fun FluentTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    enabled: Boolean = true,
    readOnly: Boolean = false,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = if (singleLine) 1 else 4,
    textColor: Color = FluentNeutralFg1,
    fontSizeSp: Float = 13.5f,
    fontWeight: FontWeight = FontWeight.Normal,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    leading: (@Composable () -> Unit)? = null,
    trailing: (@Composable () -> Unit)? = null,
    testTag: String? = null
) {
    var focused by remember { mutableStateOf(false) }
    val bgColor = when {
        !enabled -> Win11InputDisabledBg
        focused -> PureWhite
        else -> Win11InputBg
    }
    val bottomBarColor = when {
        !enabled -> FluentStroke2
        focused -> FluentBrand80
        else -> Win11TextBoxBottom
    }
    val bottomBarHeight = if (focused) 2.dp else 1.dp

    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = if (minLines > 1) 68.dp else 48.dp)
            .clip(FluentInputShape)
            .background(bgColor, FluentInputShape)
            .border(1.dp, if (focused) FluentStroke1 else FluentStroke2, FluentInputShape)
            .drawBehind {
                val barPx = bottomBarHeight.toPx()
                drawRect(
                    color = bottomBarColor,
                    topLeft = Offset(0f, size.height - barPx),
                    size = Size(size.width, barPx)
                )
            }
            .padding(
                start = if (leading != null) 4.dp else 12.dp,
                end = if (trailing != null) 2.dp else 12.dp
            ),
        verticalAlignment = if (minLines > 1) Alignment.Top else Alignment.CenterVertically
    ) {
        if (leading != null) {
            Box(
                modifier = Modifier.padding(end = 4.dp),
                contentAlignment = Alignment.Center
            ) { leading() }
        }
        Box(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = if (minLines > 1) 12.dp else 10.dp),
            contentAlignment = if (minLines > 1) Alignment.TopStart else Alignment.CenterStart
        ) {
            if (value.isEmpty() && placeholder.isNotEmpty()) {
                Text(
                    text = placeholder,
                    color = if (enabled) FluentNeutralFg3 else FluentNeutralFgDisabled,
                    fontSize = fontSizeSp.sp,
                    maxLines = if (singleLine) 1 else 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
            BasicTextField(
                value = value,
                onValueChange = onValueChange,
                enabled = enabled,
                readOnly = readOnly,
                singleLine = singleLine,
                minLines = minLines,
                maxLines = maxLines,
                textStyle = TextStyle(
                    fontFamily = InterFontFamily,
                    color = if (enabled) textColor else FluentNeutralFgDisabled,
                    fontSize = fontSizeSp.sp,
                    fontWeight = fontWeight,
                    lineHeight = (fontSizeSp * 1.38f).sp
                ),
                cursorBrush = SolidColor(FluentBrand80),
                keyboardOptions = keyboardOptions,
                keyboardActions = keyboardActions,
                modifier = Modifier
                    .fillMaxWidth()
                    .onFocusChanged { focused = it.isFocused }
                    .let { base -> if (testTag != null) base.testTag(testTag) else base }
            )
        }
        if (trailing != null) {
            Box(contentAlignment = Alignment.Center) { trailing() }
        }
    }
}

/**
 * Authentic Windows 11 Mica Bloom backdrop: cool `#F3F3F3` base washed with soft sky-blue
 * and gentle lavender radial blooms like the Windows 11 desktop wallpaper peeking through Mica.
 */
@Composable
fun KasirCoreBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val gradientColors = LocalGradientColors.current
    val baseColor = if (gradientColors.container == Color.Unspecified) {
        Win11MicaBase
    } else {
        gradientColors.container
    }

    Box(
        modifier = modifier
            .background(baseColor)
            .drawBehind {
                val w = size.width
                val h = size.height
                drawRect(
                    brush = Brush.verticalGradient(
                        0f to Win11BloomBlue.copy(alpha = 0.72f),
                        0.45f to Win11MicaBase,
                        1f to Win11BloomLavender.copy(alpha = 0.75f)
                    )
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Win11BloomBlueStrong.copy(alpha = 0.65f), Color.Transparent),
                        center = Offset(w * 0.14f, h * 0.08f),
                        radius = w * 0.92f
                    ),
                    center = Offset(w * 0.14f, h * 0.08f),
                    radius = w * 0.92f
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Win11BloomLavenderStrong.copy(alpha = 0.55f), Color.Transparent),
                        center = Offset(w * 0.88f, h * 0.84f),
                        radius = w * 0.85f
                    ),
                    center = Offset(w * 0.88f, h * 0.84f),
                    radius = w * 0.85f
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(Win11BloomCyanSoft.copy(alpha = 0.42f), Color.Transparent),
                        center = Offset(w * 0.90f, h * 0.22f),
                        radius = w * 0.58f
                    ),
                    center = Offset(w * 0.90f, h * 0.22f),
                    radius = w * 0.58f
                )
            }
    ) {
        content()
    }
}

@Composable
fun KasirCoreAnimatedLogo(modifier: Modifier = Modifier.size(40.dp)) {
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
            drawRoundRect(
                color = Indigo950,
                topLeft = Offset(14.5f * s, 13.2f * s),
                size = Size(19f * s, 2.6f * s),
                cornerRadius = CornerRadius(1.3f * s, 1.3f * s)
            )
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
            // Display screen text-like lines
            drawLine(
                color = Emerald400,
                start = Offset(17.0f * s, 21.3f * s),
                end = Offset(30.6f * s, 21.3f * s),
                strokeWidth = 1.55f * s,
                cap = StrokeCap.Round
            )
            drawLine(
                color = Emerald400.copy(alpha = 0.72f),
                start = Offset(17.0f * s, 24.3f * s),
                end = Offset(26.6f * s, 24.3f * s),
                strokeWidth = 1.45f * s,
                cap = StrokeCap.Round
            )
            drawLine(
                color = Emerald400.copy(alpha = 0.88f),
                start = Offset(17.0f * s, 27.3f * s),
                end = Offset(28.8f * s, 27.3f * s),
                strokeWidth = 1.55f * s,
                cap = StrokeCap.Round
            )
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
            listOf(14.5f, 21.75f).forEach { kx ->
                drawRoundRect(
                    color = keyColor2,
                    topLeft = Offset(kx * s, 37.6f * s),
                    size = Size(4.5f * s, 2.8f * s),
                    cornerRadius = CornerRadius(1f * s, 1f * s)
                )
            }
            drawRoundRect(
                color = Emerald500,
                topLeft = Offset(29f * s, 37.6f * s),
                size = Size(4.5f * s, 2.8f * s),
                cornerRadius = CornerRadius(1f * s, 1f * s)
            )
        }
    }
}

private fun win11ChromeBrush(): Brush = Brush.horizontalGradient(
    colors = listOf(
        Win11TitleBarBg.copy(alpha = 0.78f),
        Win11TitleBarMid.copy(alpha = 0.74f),
        Win11TitleBarEnd.copy(alpha = 0.74f)
    )
)

/**
 * Authentic Windows 11 Acrylic Title Bar with translucent Mica blue wash.
 */
@Composable
fun KasirTopNavbar(tagline: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(win11ChromeBrush())
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            KasirCoreAnimatedLogo(modifier = Modifier.size(34.dp))
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            SpanStyle(
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = FluentNeutralFg1,
                                fontSize = 18.sp,
                                letterSpacing = (-0.2).sp
                            )
                        ) { append("Kasir") }
                        withStyle(
                            SpanStyle(
                                fontFamily = SpaceGroteskFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = FluentBrand80,
                                fontSize = 18.sp,
                                letterSpacing = (-0.1).sp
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
                    fontWeight = FontWeight.Normal,
                    fontSize = 11.sp,
                    color = FluentNeutralFg3,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 14.sp
                )
            }
        }
    }
}

private fun win11NavItems(
    labelHistory: String,
    labelProducts: String,
    labelPos: String,
    labelReports: String,
    labelProfile: String
): List<Triple<AppTab, String, ImageVector>> = listOf(
    Triple(AppTab.HISTORY, labelHistory, Win11Icons.History),
    Triple(AppTab.PRODUCTS, labelProducts, Win11Icons.ExplorerBox),
    Triple(AppTab.POS, labelPos, Win11Icons.Scan),
    Triple(AppTab.REPORTS, labelReports, Win11Icons.Chart),
    Triple(AppTab.PROFILE, labelProfile, Win11Icons.Person)
)

/**
 * Bottom navigation built with official Microsoft Fluent UI Android [TabBar] and [TabData],
 * using paired Regular/Filled monoline icons so Fluent active/inactive tinting renders crisply.
 */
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
    val tabsMeta = remember(labelHistory, labelProducts, labelPos, labelReports, labelProfile) {
        listOf(
            Triple(AppTab.HISTORY, labelHistory, FluentIcons.HistoryRegular to FluentIcons.HistoryFilled),
            Triple(AppTab.PRODUCTS, labelProducts, FluentIcons.BoxRegular to FluentIcons.BoxFilled),
            Triple(AppTab.POS, labelPos, FluentIcons.ScanRegular to FluentIcons.ScanFilled),
            Triple(AppTab.REPORTS, labelReports, FluentIcons.ChartRegular to FluentIcons.ChartFilled),
            Triple(AppTab.PROFILE, labelProfile, FluentIcons.PersonRegular to FluentIcons.PersonFilled)
        )
    }
    val selectedIndex = tabsMeta.indexOfFirst { it.first == activeTab }.coerceAtLeast(0)
    val tabDataList = tabsMeta.map { (tab, label, icons) ->
        TabData(
            title = label,
            icon = icons.first,
            selectedIcon = icons.second,
            selected = tab == activeTab,
            onClick = { onSelect(tab) }
        )
    }

    val borderlessTabBarTokens = remember {
        object : TabBarTokens() {
            @Composable
            override fun topBorderColor(tabBarInfo: TabBarInfo): Color = Color.Transparent

            @Composable
            override fun topBorderWidth(tabBarInfo: TabBarInfo): Dp = 0.dp
        }
    }

    val matchingTabItemTokens = remember {
        val clear = SolidColor(Color.Transparent)
        val clearBrush = StateBrush(
            rest = clear,
            pressed = clear,
            selected = clear,
            focused = clear,
            selectedPressed = clear,
            selectedFocused = clear,
            selectedDisabled = clear,
            disabled = clear
        )
        object : TabItemTokens() {
            @Composable
            override fun backgroundBrush(tabItemInfo: TabItemInfo): StateBrush = clearBrush
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(win11ChromeBrush())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            FluentTabBar(
                tabDataList = tabDataList,
                modifier = Modifier.fillMaxWidth(),
                selectedIndex = selectedIndex,
                tabTextAlignment = TabTextAlignment.VERTICAL,
                tabItemTokens = matchingTabItemTokens,
                tabBarTokens = borderlessTabBarTokens
            )
        }
    }
}

/**
 * Authentic Windows 11 NavigationView Pane / Rail for tablet widths with
 * colorful Win11 icons and a left vertical blue pill indicator (`3.dp × 16.dp`).
 */
@Composable
fun KasirNavigationRail(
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
        win11NavItems(labelHistory, labelProducts, labelPos, labelReports, labelProfile)
    }

    Row(modifier = modifier.fillMaxHeight()) {
        Column(
            modifier = Modifier
                .width(82.dp)
                .fillMaxHeight()
                .background(win11ChromeBrush())
                .windowInsetsPadding(WindowInsets.statusBars)
                .padding(horizontal = 6.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier.padding(bottom = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                KasirCoreAnimatedLogo(modifier = Modifier.size(34.dp))
            }
            items.forEach { (tab, label, icon) ->
                val isSelected = tab == activeTab
                val fgColor = if (isSelected) FluentNeutralFg1 else FluentNeutralFg3
                val itemShape = RoundedCornerShape(6.dp)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 54.dp)
                        .clip(itemShape)
                        .background(if (isSelected) PureWhite.copy(alpha = 0.85f) else Color.Transparent)
                        .then(
                            if (isSelected) {
                                Modifier.border(1.dp, Win11TaskbarTileBorder, itemShape)
                            } else Modifier
                        )
                        .clickable { onSelect(tab) }
                        .testTag("nav_${tab.route}"),
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .width(3.dp)
                                .height(18.dp)
                                .background(FluentBrand80, RoundedCornerShape(2.dp))
                        )
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 6.dp)
                    ) {
                        Image(
                            imageVector = icon,
                            contentDescription = label,
                            modifier = Modifier
                                .size(22.dp)
                                .alpha(if (isSelected) 1f else 0.82f)
                        )
                        Spacer(Modifier.height(3.dp))
                        Text(
                            text = label,
                            fontFamily = InterFontFamily,
                            fontSize = 10.sp,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            color = fgColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
        VerticalDivider(thickness = 1.dp, color = FluentStroke2)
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
            .clip(RoundedCornerShape(4.dp))
            .drawBehind {
                drawRect(
                    color = FluentBrand50,
                    topLeft = Offset(0f, size.height - 2.dp.toPx()),
                    size = Size(size.width, 2.dp.toPx())
                )
            }
            .clickable(onClick = onClick)
            .testTag("mobile_cart_bar"),
        shape = RoundedCornerShape(4.dp),
        color = FluentBrand80,
        contentColor = PureWhite,
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, FluentBrand50.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 52.dp)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .background(PureWhite.copy(alpha = 0.22f), RoundedCornerShape(4.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = itemCount.toString(),
                        color = PureWhite,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
                Spacer(Modifier.width(12.dp))
                Text(
                    text = labelViewCart,
                    color = PureWhite,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp
                )
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = totalText,
                    color = PureWhite,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Spacer(Modifier.width(4.dp))
                Icon(
                    imageVector = FluentIcons.ChevronRight,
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
            val (icon, bgColor, borderColor) = when (msg.kind) {
                ToastKind.SUCCESS -> Triple(Win11Icons.StatusSuccess, Emerald50, Emerald200)
                ToastKind.WARNING -> Triple(Win11Icons.StatusWarning, Amber50, Amber200)
                ToastKind.ERROR -> Triple(Win11Icons.StatusError, Rose50, Rose200)
                ToastKind.INFO -> Triple(Win11Icons.StatusInfo, FluentBrand160, FluentBrand150)
            }
            Surface(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss
                    ),
                shape = RoundedCornerShape(6.dp),
                color = bgColor,
                shadowElevation = 6.dp,
                border = BorderStroke(1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text(
                        text = msg.message,
                        color = FluentNeutralFg1,
                        fontWeight = FontWeight.Medium,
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
    useOriginalColor: Boolean = false,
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
                    .size(40.dp)
                    .background(if (useOriginalColor) Win11LayerSurface else FluentBrand160, RoundedCornerShape(6.dp))
                    .border(1.dp, if (useOriginalColor) FluentStroke2 else Indigo200, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (useOriginalColor) {
                    Image(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                } else {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = FluentBrand80,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = FluentNeutralFg1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = FluentNeutralFg3,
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
    iconTint: Color = Indigo600,
    useOriginalColor: Boolean = false
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .background(if (useOriginalColor) Win11LayerSurface else iconBg, RoundedCornerShape(6.dp))
                .border(1.dp, if (useOriginalColor) FluentStroke2 else iconBorder.copy(alpha = 0.7f), RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center
        ) {
            if (useOriginalColor) {
                Image(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        Spacer(Modifier.width(10.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = FluentNeutralFg1
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = FluentNeutralFg3
                )
            }
        }
    }
}

/**
 * Card container backed by official Microsoft Fluent UI Android [BasicCard], preserving
 * custom semantic surface tints and optional left accent indicator bar.
 */
@Composable
fun SurfaceCard(
    modifier: Modifier = Modifier,
    padding: Dp = 16.dp,
    containerColor: Color = Win11LayerSurface,
    borderColor: Color = CardBorder,
    elevation: Dp = 1.dp,
    accentColor: Color? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDefaultWhite = containerColor == Win11LayerSurface || containerColor == PureWhite
    BasicCard(
        modifier = modifier.fillMaxWidth(),
        cardType = if (elevation > 0.dp) CardType.Elevated else CardType.Outlined
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (!isDefaultWhite) {
                        Modifier
                            .background(containerColor)
                            .border(1.dp, borderColor, RoundedCornerShape(8.dp))
                    } else {
                        Modifier.background(PureWhite)
                    }
                )
        ) {
            if (accentColor != null) {
                Row(modifier = Modifier.height(IntrinsicSize.Min)) {
                    Box(
                        modifier = Modifier
                            .width(3.dp)
                            .fillMaxHeight()
                            .background(accentColor)
                    )
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(padding),
                        content = content
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(padding),
                    content = content
                )
            }
        }
    }
}

/**
 * Fluent 2 Search Input with bottom Brand Blue focus bar.
 */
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
    FluentTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        placeholder = placeholder,
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onImeSearch?.invoke() }),
        leading = {
            Icon(
                imageVector = FluentIcons.Search,
                contentDescription = null,
                tint = FluentNeutralFg3,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .size(18.dp)
            )
        },
        trailing = trailing,
        testTag = testTag
    )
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
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        chips.forEach { (key, label) ->
            val active = key == selected
            BasicChip(
                label = label,
                modifier = Modifier.minimumInteractiveComponentSize(),
                enabled = true,
                selected = active,
                onClick = { onSelect(key) }
            )
        }
    }
}

@Composable
fun EmptyStateCard(
    icon: ImageVector,
    title: String,
    description: String,
    useOriginalColor: Boolean = false
) {
    SurfaceCard(padding = 28.dp) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(if (useOriginalColor) PureWhite else FluentBrand160, RoundedCornerShape(8.dp))
                    .border(1.dp, if (useOriginalColor) FluentStroke2 else Indigo200, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (useOriginalColor) {
                    Image(
                        imageVector = icon,
                        contentDescription = null,
                        modifier = Modifier.size(28.dp)
                    )
                } else {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = FluentBrand80,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = FluentNeutralFg1
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = FluentNeutralFg3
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
    ToggleSwitch(
        modifier = modifier.minimumInteractiveComponentSize(),
        onValueChange = onCheckedChange,
        enabledSwitch = true,
        checkedState = checked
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

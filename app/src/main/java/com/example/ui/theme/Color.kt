package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Authentic Windows 11 (WinUI 3 / Fluent 2 Desktop) Light Color Tokens

// WinUI 3 System Accent Blue Ramp
val FluentBrand10 = Color(0xFF001A33)
val FluentBrand20 = Color(0xFF00264D)
val FluentBrand30 = Color(0xFF003266)
val FluentBrand40 = Color(0xFF003E7E)
val FluentBrand50 = Color(0xFF004C94) // Pressed / button bottom bevel
val FluentBrand60 = Color(0xFF0055A6)
val FluentBrand70 = Color(0xFF0067C0) // Taskbar pill indicator & hover accent
val FluentBrand80 = Color(0xFF005FB8) // Primary AccentFillColorDefault
val FluentBrand90 = Color(0xFF196EC2) // Hover accent
val FluentBrand100 = Color(0xFF3385D6)
val FluentBrand110 = Color(0xFF529BE0)
val FluentBrand120 = Color(0xFF75B2EB)
val FluentBrand130 = Color(0xFF9AC8F2)
val FluentBrand140 = Color(0xFFBBDDF8)
val FluentBrand150 = Color(0xFFCCE4F7) // Subtle accent border
val FluentBrand160 = Color(0xFFE5F1FB) // Accent tint fill

// Windows 11 Mica & Acrylic Neutral Surfaces, Foreground & Control Elevation Strokes
val FluentNeutralBg1 = Color(0xFFFFFFFF) // LayerFillColorDefault / card surface
val FluentNeutralBg2 = Color(0xFFF9F9F9) // SolidBackgroundFillColorSecondary
val FluentNeutralBg3 = Color(0xFFF3F3F3) // Mica base background
val FluentNeutralBg4 = Color(0xFFF7F7F7) // ControlFillColorDefault subtle well
val FluentNeutralBg5 = Color(0xFFECECEC) // Segmented control track / pressed neutral
val FluentNeutralBg6 = Color(0xFFE5E5E5) // Divider & ControlStrokeColorDefault

val FluentNeutralFg1 = Color(0xFF1A1A1A) // TextFillColorPrimary
val FluentNeutralFg2 = Color(0xFF454545) // Body secondary
val FluentNeutralFg3 = Color(0xFF5C5C5C) // TextFillColorSecondary
val FluentNeutralFg4 = Color(0xFF767676) // TextFillColorTertiary
val FluentNeutralFgDisabled = Color(0xFFA0A0A0)

val FluentStroke1 = Color(0xFFCCCCCC) // ControlStrokeColorSecondary (bottom bevel lip)
val FluentStroke2 = Color(0xFFE5E5E5) // CardStrokeColorDefault / hairline dividers
val FluentStroke3 = Color(0xFFEEEEEE) // Subtle internal separators

// Windows 11 WinUI 3 Acrylic & Mica Bloom helpers
val Win11MicaBase = Color(0xFFF3F3F3)
val Win11BloomBlue = Color(0xFFDCEBF9)
val Win11BloomBlueStrong = Color(0xFFCDE6FD)
val Win11BloomLavender = Color(0xFFECE7F7)
val Win11BloomLavenderStrong = Color(0xFFDCD3F5)
val Win11BloomCyanSoft = Color(0xFFD4EEFA)
val Win11TaskbarBg = Color(0xFFF3F3F3)
val Win11TaskbarWashStart = Color(0xF0EDF2F9)
val Win11TaskbarWashEnd = Color(0xF0F1EEF8)
val Win11TaskbarBorder = Color(0xFFDCDCDC)
val Win11TaskbarTileBorder = Color(0xFFDDE3EC)
val Win11TitleBarBg = Color(0xFFECF2FA)
val Win11TitleBarMid = Color(0xFFF3F6FB)
val Win11TitleBarEnd = Color(0xFFF0EEF8)
val Win11RailBg = Color(0xEBF3F5F9)
val Win11InputBg = Color(0xF8FFFFFF)
val Win11InputDisabledBg = Color(0xFFF4F4F4)
val Win11TextBoxBottom = Color(0xFF868686)
val Win11ControlBevel = Color(0xFFCCCCCC)
val Win11LayerSurface = Color(0xEBFFFFFF) // ~92% translucent white card over Mica

// Windows 11 System Semantic Colors (InfoBar / Status Badges)
val FluentGreen10 = Color(0xFF073B07)
val FluentGreen20 = Color(0xFF0C650C)
val FluentGreenPrimary = Color(0xFF0F7B0F) // Success
val FluentGreenLight = Color(0xFF43A047)
val FluentGreenBorder = Color(0xFFA5D6A7)
val FluentGreenTint = Color(0xFFEFFBEF)
val FluentGreenTintSoft = Color(0xFFDFF6DD)

val FluentRedDark = Color(0xFF9E1F13)
val FluentRedPrimary = Color(0xFFC42B1C) // Critical
val FluentRedBorder = Color(0xFFF2B8B5)
val FluentRedTint = Color(0xFFFDF2F2)
val FluentRedTintSoft = Color(0xFFFDE7E9)

val FluentOrangeDark = Color(0xFF7A4800)
val FluentOrangePrimary = Color(0xFF9D5D00) // Caution
val FluentOrangeBorder = Color(0xFFECD084)
val FluentOrangeTint = Color(0xFFFFF9E6)
val FluentOrangeTintSoft = Color(0xFFFFF4CE)

// Distinct Windows 11 Cyan-Teal so Transfer/Info stands apart clearly from Accent Blue/QRIS
val FluentTealDark = Color(0xFF005B66)
val FluentTealPrimary = Color(0xFF007D8A)
val FluentTealBorder = Color(0xFFA2D8DF)
val FluentTealTint = Color(0xFFEAF6F8)
val FluentTealTintSoft = Color(0xFFD9EEF1)

val FluentGrapeDark = Color(0xFF6B1178)
val FluentGrapePrimary = Color(0xFF881798) // WinUI 3 Accent Purple
val FluentGrapeBorder = Color(0xFFDCC1E2)
val FluentGrapeTint = Color(0xFFFAF2FB)
val FluentGrapeTintSoft = Color(0xFFF3E6F6)

// Semantic aliases mapped to Windows 11 WinUI 3 tokens so every screen, modal,
// scanner, and camera dialog harmonizes consistently.
val Indigo50 = FluentBrand160
val Indigo100 = FluentBrand150
val Indigo200 = FluentBrand140
val Indigo300 = FluentBrand120
val Indigo400 = FluentBrand100
val Indigo500 = FluentBrand90
val Indigo600 = FluentBrand80
val Indigo700 = FluentBrand70
val Indigo800 = FluentBrand60
val Indigo900 = FluentBrand40
val Indigo950 = FluentBrand20

val Slate50 = FluentNeutralBg2
val Slate100 = FluentNeutralBg3
val Slate200 = FluentStroke2
val Slate300 = FluentStroke1
val Slate400 = FluentNeutralFgDisabled
val Slate500 = FluentNeutralFg4
val Slate600 = FluentNeutralFg3
val Slate700 = FluentNeutralFg2
val Slate800 = Color(0xFF2B2B2B)
val Slate900 = FluentNeutralFg1

val Emerald50 = FluentGreenTint
val Emerald100 = FluentGreenTintSoft
val Emerald200 = FluentGreenBorder
val Emerald400 = FluentGreenLight
val Emerald500 = FluentGreenPrimary
val Emerald600 = FluentGreenPrimary
val Emerald700 = FluentGreen20

val Rose50 = FluentRedTint
val Rose100 = FluentRedTintSoft
val Rose200 = FluentRedBorder
val Rose600 = FluentRedPrimary

val Amber50 = FluentOrangeTint
val Amber100 = FluentOrangeTintSoft
val Amber200 = FluentOrangeBorder
val Amber600 = FluentOrangePrimary
val Amber700 = FluentOrangeDark

val Sky50 = FluentTealTint
val Sky100 = FluentTealTintSoft
val Sky200 = FluentTealBorder
val Sky600 = FluentTealPrimary
val Sky700 = FluentTealDark

val Violet50 = FluentGrapeTint
val Violet100 = FluentGrapeTintSoft
val Violet200 = FluentGrapeBorder
val Violet600 = FluentGrapePrimary
val Violet700 = FluentGrapeDark

// Windows 11 Mica Bloom canvas & subtle edge border tokens
val CanvasStart = Color(0xFFE7F0FC)
val CanvasMid = Win11MicaBase
val CanvasEnd = Win11BloomLavender
val CardBorder = FluentStroke2

// Reserved neutral tokens (thermal receipt rendering must remain pure B&W)
val PureWhite = Color(0xFFFFFFFF)
val ReceiptInk = Color(0xFF111827)

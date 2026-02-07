package com.hubert.gymnodders.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


object AppColors {
    // Primary backgrounds (light to dark)
    val background = Color(0xFF0A2D49)
    val surface = Color(0xFF072238)
    val surfaceVariant = Color(0xFF051A29)
    val surfaceDark = Color(0xFF03121D)
    val topBar = Color(0xFF051624)

    // Text colors
    val textPrimary = Color(0xFFFFFFFF)
    val textSecondary = Color(0xFFFAFAFA)
    val textMuted = Color(0xFF9E9E9E)

    // Accent colors
    val primary = Color(0xFF4CAF50)       // Green - main actions
    val secondary = Color(0xFFFF9800)     // Orange - highlights
    val error = Color(0xFFF44336)         // Red - destructive

    // Interactive states
    val selected = Color(0xFF4CAF50)
    val unselected = Color(0xFFD7D7D7)

    // Neutral palette
    val neutral100 = Color(0xFFFFFFFF)
    val neutral200 = Color(0xFFFAFAFA)
    val neutral300 = Color(0xFFBDBDBD)
    val neutral400 = Color(0xFF9E9E9E)
    val neutral500 = Color(0xFF424242)
    val neutral600 = Color(0xFF363636)
    val neutral700 = Color(0xFF212121)
    val neutral900 = Color(0xFF000000)
    val Transparent = Color(0x00000000)

    // Legacy aliases (for gradual migration)
    val globalLightBlue = background
    val BottomMenuLayout = background
    val BottomMenuLine = neutral600
    val SelectedButtonColor = selected
    val UnselectedButtonColor = unselected
    val Orange = secondary
    val darkGray = neutral700
    val Gray = neutral400
    val DarkWhite = textSecondary
    val GrayDark = neutral500
    val lightGray = neutral300
    val Green = primary
    val Red = error
    val Black = neutral900
    val White = textPrimary
    val menuDarker = surface
    val menuNoticeablyDarker = surfaceVariant
    val menuMuchDarker = surfaceDark
    val homeTopMenu = topBar
}

object Dimens {
    // Spacing
    val spaceXs = 4.dp
    val spaceSm = 8.dp
    val spaceMd = 12.dp
    val spaceLg = 16.dp
    val spaceXl = 20.dp
    val spaceXxl = 24.dp

    // Corner radii
    val radiusSm = 6.dp
    val radiusMd = 10.dp
    val radiusLg = 16.dp
    val radiusXl = 24.dp
    val radiusFull = 50.dp

    // Icon sizes
    val iconSm = 20.dp
    val iconMd = 25.dp
    val iconLg = 32.dp
    val iconXl = 45.dp

    // Divider
    val dividerThin = 1.dp
    val dividerThick = 2.dp
}
package com.hubert.gymnodders.ui.theme

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.statusBars
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp

@Composable
fun rememberFrozenStatusBarHeight(): androidx.compose.ui.unit.Dp {
    val density = LocalDensity.current
    val statusBars = WindowInsets.statusBars

    // We remember the height.
    var height by remember { mutableStateOf(0.dp) }

    // Convert current system height to dp
    val currentHeightPx = statusBars.getTop(density)
    val currentHeightDp = with(density) { currentHeightPx.toDp() }

    // THE TRICK: Only update our 'height' variable if the system reports a value > 0.
    // If the system reports 0 (hidden), we ignore it and keep the old value!
    if (currentHeightDp > 0.dp) {
        height = currentHeightDp
    }

    return height
}
@Composable
fun rememberFrozenNavigationBarHeight() : androidx.compose.ui.unit.Dp{
    val density = LocalDensity.current
    val navigationBars = WindowInsets.navigationBars

    var height by remember{ mutableStateOf(0.dp) }

    val currentHeightPx = navigationBars.getBottom(density)
    val currentHeightDp = with(density){ currentHeightPx.toDp() }

    if(currentHeightDp > 0.dp){
        height = currentHeightDp
    }
    return height
}
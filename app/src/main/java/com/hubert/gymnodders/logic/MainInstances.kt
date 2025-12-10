package com.hubert.gymnodders.logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.hubert.gymnodders.uiScreenOutlooks.NavigationPanel

class HandleMainInstance {
    var selectedType by mutableStateOf(NavigationPanel.HOME)
    fun onMenuItemSelected(type: NavigationPanel) {
        selectedType = type
    }
}


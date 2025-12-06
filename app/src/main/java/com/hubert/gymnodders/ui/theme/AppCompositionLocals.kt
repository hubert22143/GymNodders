package com.hubert.gymnodders.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hubert.gymnodders.Logic.TemplateManager

val LocalTemplateManager = staticCompositionLocalOf<TemplateManager> {
    error("No TemplateManager provided")
}
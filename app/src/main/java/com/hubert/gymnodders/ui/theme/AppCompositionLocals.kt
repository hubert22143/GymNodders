package com.hubert.gymnodders.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hubert.gymnodders.Logic.TemplateManager
import com.hubert.gymnodders.Logic.TemplateStorage

val LocalTemplateManager = staticCompositionLocalOf<TemplateManager> {
    error("No TemplateManager provided")
}
val LocalTemplateStorage = staticCompositionLocalOf<TemplateStorage> {
    error("No TemplateStorage provided")
}
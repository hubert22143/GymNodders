package com.hubert.gymnodders.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import com.hubert.gymnodders.logic.TemplateManager
import com.hubert.gymnodders.logic.TemplateStorage
import com.hubert.gymnodders.logic.WorkoutManager

val LocalTemplateManager = staticCompositionLocalOf<TemplateManager> {
    error("No TemplateManager provided")
}
val LocalTemplateStorage = staticCompositionLocalOf<TemplateStorage> {
    error("No TemplateStorage provided")
}
val LocalWorkoutStorage = staticCompositionLocalOf<WorkoutManager>{
    error("no WorkoutManager provided")
}
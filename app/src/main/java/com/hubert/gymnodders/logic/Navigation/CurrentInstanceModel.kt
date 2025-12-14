package com.hubert.gymnodders.logic.Navigation

import androidx.compose.ui.graphics.vector.ImageVector
import com.hubert.gymnodders.R

enum class NavigationType(val title: String, val iconResId: Int) {
    HOME("Home", R.drawable.home),
    HISTORY("History", R.drawable.date_range),
    WORKOUTS("Workouts", R.drawable.weight),
    ROUTINE("Routine", R.drawable.calendar)
}
class CurrentInstanceModel(val selectedType: NavigationType)
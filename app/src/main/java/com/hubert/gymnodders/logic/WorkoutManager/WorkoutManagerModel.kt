package com.hubert.gymnodders.logic.WorkoutManager

import com.hubert.gymnodders.logic.Template.Template

data class WorkoutManagerModel(
    val finishedWorkouts: List<Template> = emptyList()
)
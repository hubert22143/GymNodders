package com.hubert.gymnodders.logic.ExerciseDefinition

import com.hubert.gymnodders.logic.Muscles.Muscle

data class ExerciseDefinition(
    val id: Int = 0,
    val name: String = "",
    val category: String = "",
    val description: String = "",
    val muscles: List<Muscle> = emptyList(),
    val isMarked: Boolean = false
)
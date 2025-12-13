package com.hubert.gymnodders.logic.Workout

import com.hubert.gymnodders.logic.SetExercise.SetExercise
import java.util.UUID

data class Workout(
    val id: String = UUID.randomUUID().toString(),
    val exerciseDefinitionId: Int,
    val name: String,
    val sets: List<SetExercise> = emptyList(),
    val restTime: Int = 90
)
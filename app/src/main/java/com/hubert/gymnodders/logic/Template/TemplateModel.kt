package com.hubert.gymnodders.logic.Template

import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Workout.Workout
import java.util.UUID

data class Template(
    val name: String = "Initial Template Name",
    val daysActive: List<String> = emptyList(),
    val exercises: List<Workout> = emptyList(),
    val id: String = UUID.randomUUID().toString()
)
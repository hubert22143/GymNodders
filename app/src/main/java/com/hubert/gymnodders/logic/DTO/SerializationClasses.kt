package com.hubert.gymnodders.logic.DTO

import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Workout.Workout
import kotlinx.serialization.Serializable

@Serializable
data class TemplateDto(
    val id: String,
    val name: String,
    val daysActive: List<String>,
    val exercises: List<WorkoutDto>
)
@Serializable
data class WorkoutDto(
    val id: String,
    val name: String,
    val sets: List<SetExerciseDto>,
    val restTime: Int,
    val exerciseDefinitionId: Int,
)
@Serializable
data class SetExerciseDto(
    val id: String,
    val weight: String,
    val repetitions: String
)

fun SetExercise.toDto(): SetExerciseDto{
    return SetExerciseDto(
        id = id,
        weight = weight,
        repetitions = repetitions
    )
}
fun Workout.toDto() : WorkoutDto{
    return WorkoutDto(
        id = id,
        name = name,
        sets = ,
        restTime = restTime,
        exerciseDefinitionId = exerciseDefinitionId
    )
}
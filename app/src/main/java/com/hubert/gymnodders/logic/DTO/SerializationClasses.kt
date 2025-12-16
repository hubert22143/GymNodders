package com.hubert.gymnodders.logic.DTO

import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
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
        sets = sets.map { it.toDto() },
        restTime = restTime,
        exerciseDefinitionId = exerciseDefinitionId
    )
}
fun Template.toDto() : TemplateDto{
    return TemplateDto(
        id = id,
        name = name,
        daysActive = daysActive,
        exercises = exercises.map { it.toDto() }
    )
}

fun TemplateDto.toDomain() : Template{
    return Template(
        id = id,
        name = name,
        daysActive = daysActive,
        exercises = exercises.map { it.toDomain() }
    )

}
fun WorkoutDto.toDomain() : Workout{
    return Workout(
        id = id,
        exerciseDefinitionId = exerciseDefinitionId,
        name = name,
        sets = sets.map { it.toDomain() },
        restTime = restTime
    )

}
fun SetExerciseDto.toDomain() : SetExercise{
    return SetExercise(
        id = id,
        weight = weight,
        repetitions = repetitions
    )
}

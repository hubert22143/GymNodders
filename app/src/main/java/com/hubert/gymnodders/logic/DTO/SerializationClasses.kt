package com.hubert.gymnodders.logic.DTO

import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import com.hubert.gymnodders.logic.Workout.Workout
import kotlinx.serialization.Serializable
import java.util.UUID


@Serializable
data class PerformedWorkoutDto(
    val sessionId: String = UUID.randomUUID().toString(),
    val date: Long = System.currentTimeMillis(),
    val template: TemplateDto,
    val workoutDuration: String
)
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
fun PerformedWorkout.toDto() : PerformedWorkoutDto {
    return PerformedWorkoutDto(
        sessionId = sessionId,
        date = date,
        template = template.toDto(),
        workoutDuration = workoutDuration
    )
}
fun PerformedWorkoutDto.toDomain() : PerformedWorkout{
    return PerformedWorkout(
        sessionId = sessionId,
        date = date,
        template = template.toDomain(),
        workoutDuration = workoutDuration
    )
}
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

package com.hubert.gymnodders.Logic

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.toMutableStateList
import kotlinx.serialization.Serializable

@Serializable
class TemplateDTO(
    val name: String,
    val daysActive: HandleWeekCreationDTO,
    val exercises: List<ExerciseDTO>,
    val id: String
){
    fun toTemplate() : Template{
        val newTemplate = Template(
            initialName = name,
            initialDaysActive = daysActive.toHandleWeekCreation(),
            initialExercises = exercises.map { it.toExercise() },
            initialId = id
        )
        return newTemplate
    }
}
@Serializable
data class ExerciseDTO(
    val name: String,
    val setExercise: List<SetExerciseDTO>,
    val restTime: Int
){
    fun toExercise() : Exercise {
        val newExercise = Exercise(
            name = name,
            setExercise = this.setExercise.map{ it.toSetExercise()}.toMutableStateList(),
            restTime = restTime
        )
        return newExercise
    }
}
@Serializable
data class SetExerciseDTO(
    val set: Int,
    val weightInput: String,
    val repetitionsInput: String
){
    fun toSetExercise() : SetExercise {
        val newSet = SetExercise(
            set = set,
            weightInput = mutableStateOf(weightInput),
            repetitionsInput = mutableStateOf(repetitionsInput)
        )
        return newSet
    }
}
@Serializable
data class HandleWeekCreationDTO(
    val selectedDays: List<String>
){
    fun toHandleWeekCreation() : HandleWeekCreation {
        val newWeek = HandleWeekCreation(
            initialSelectedDays = selectedDays
        )
        return newWeek
    }
}
package com.example.gymnodders.Logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class Template(
    private var initialName: String = "Initial Template Name",
    private var initialDaysActive: HandleWeekCreation = HandleWeekCreation(),
    private var initialExercises: List<Exercise> = emptyList()
) {
    private var templateName by  mutableStateOf(initialName)
    private var templateDaysActive by mutableStateOf(initialDaysActive)
    private var templateExercises by mutableStateOf(initialExercises)



    fun addExercise(exercise: Exercise) {
        val exerciseWithNoSets = if(exercise.setExercise.isEmpty()){
            exercise.copy(setExercise = mutableStateListOf(SetExercise()))
        }else{
            exercise
        }
        templateExercises += exerciseWithNoSets
    }

    fun updateName(newTemplateName: String){
        templateName = newTemplateName
    }
    fun updateExercises(listOfExercises: List<Exercise>){
        templateExercises = listOfExercises
    }
    fun returnWeekHandler() : HandleWeekCreation{
        return templateDaysActive
    }
    fun updateWeekHandler(newWeek : MutableList<String>){
        templateDaysActive.selectedDays.clear()
        templateDaysActive.selectedDays.addAll(newWeek)
    }
    fun getName() : String{
        return templateName
    }
    fun getExercises() : List<Exercise>{
        return templateExercises
    }
    fun getWeekHandler() : MutableList<String> {
        return templateDaysActive.returnActiveDays()
    }
    fun getNumberOfexercises() : Int{
        return templateExercises.size
    }
}
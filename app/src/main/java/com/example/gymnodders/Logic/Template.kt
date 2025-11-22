package com.example.gymnodders.Logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class Template(
    private var initialName: String = "",
    private var initialDaysActive: List<String> = emptyList(),
    private var initialExercises: List<String> = emptyList()
) {
    private var templateName by  mutableStateOf(initialName)
    private var templateDaysActive by mutableStateOf(initialDaysActive)
    private var templateExercises by mutableStateOf(initialExercises)

    fun updateName(newTemplateName: String){
        templateName = newTemplateName
    }
    fun updateDaysActive(daysActive: List<String>){
        templateDaysActive = daysActive
    }
    fun updateExercises(listOfExercises: List<String>){
        templateExercises = listOfExercises
    }

    fun getName() : String{
        return templateName
    }
    fun getDaysActive() : List<String>{
        return templateDaysActive
    }
    fun getExercises() : List<String>{
        return templateExercises
    }
}
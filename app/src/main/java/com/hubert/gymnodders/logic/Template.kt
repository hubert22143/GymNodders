package com.hubert.gymnodders.logic

import androidx.compose.runtime.MutableIntState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.UUID


class Template(
    private var initialName: String = "Initial Template Name",
    private var initialDaysActive: HandleWeekCreation = HandleWeekCreation(),
    private var initialExercises: List<Exercise> = emptyList(),
    private var initialId: String = UUID.randomUUID().toString()
) {
    private var templateName by  mutableStateOf(initialName)
    private var templateDaysActive by mutableStateOf(initialDaysActive)
    private var templateExercises by mutableStateOf(initialExercises)
    private var templateId by mutableStateOf(initialId)

    fun toDtoTemplate() : TemplateDTO{
        val newTemplate = TemplateDTO(
            name = templateName,
            daysActive = templateDaysActive.toDTOHandleWeekCreation(),
            exercises = templateExercises.map { it.toDtoExercises() },
            id = templateId
        )
        return newTemplate
    }

    fun addExercise(exercise: Exercise) {
        val exerciseWithNoSets = if(exercise.setExercise.isEmpty()){
            exercise.copy(setExercise = mutableStateListOf(SetExercise()))
        }else{
            exercise
        }
        templateExercises += exerciseWithNoSets
    }
    fun createTemplateCopy(template: Template) : Template{
        return Template(
            initialName = template.getName(),
            initialDaysActive = template.returnWeekHandler(),
            initialExercises = template.getExercises(),
            initialId = template.getId()
        )
    }

    fun updateName(newTemplateName: String){
        templateName = newTemplateName
    }
    fun updateId(){
        templateId = UUID.randomUUID().toString()
    }
    fun returnWeekHandler() : HandleWeekCreation{
        return templateDaysActive
    }
    fun getId() : String{
        return templateId
    }
    fun getName() : String{
        return templateName
    }
    fun getExercises() : List<Exercise>{
        return templateExercises
    }
    fun getWeekHandler() : String {
        return templateDaysActive.returnActiveDays()
    }
    fun getNumberOfexercises() : Int{
        return templateExercises.size
    }
    fun getExerciseAtIndex(index: MutableIntState) : Exercise {
        val exerciseAtIndex = templateExercises.elementAt(index.intValue)
        return exerciseAtIndex
    }
    fun findExerciseIndex(exercise: Exercise) : MutableIntState{
        return mutableIntStateOf(getExercises().indexOf(exercise))
    }
    fun isBiggerThanZero() : Boolean{
        return getNumberOfexercises() > 0
    }
}
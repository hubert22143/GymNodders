package com.hubert.gymnodders.logic.TemplateManager

import TemplateManagerModel
import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Template.TemplateEditor
import com.hubert.gymnodders.logic.Workout.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class TemplateManagerViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(TemplateManagerModel())
    val uiState = _uiState.asStateFlow()


    fun clearDraftTemplate(){
        _uiState.update {
            val blankTemplate = Template()
            it.copy(activeDraft = blankTemplate)
        }
    }
    fun addExercise(exercise: ExerciseDefinition){
        _uiState.update{
            val updatedTemplate = TemplateEditor.addExercise(_uiState.value.activeDraft,exercise)
            it.copy(activeDraft = updatedTemplate)
        }
    }
    fun addSet(exercise: Workout){
        _uiState.update {
            val updatedSetList = TemplateEditor.addSet(_uiState.value.activeDraft,exercise)
            it.copy(activeDraft = updatedSetList)
        }
    }
    fun removeSet(exercise: Workout,setExercise: SetExercise){
        _uiState.update {
            val updatedSetList = TemplateEditor.removeSet(_uiState.value.activeDraft,exercise,setExercise)
            it.copy(activeDraft = updatedSetList)
        }
    }
    fun updateTemplateName(newTemplateName: String){
        _uiState.update {
            val updatedNameTemplate = TemplateEditor.updateName(_uiState.value.activeDraft,newTemplateName)
            it.copy(activeDraft = updatedNameTemplate)
        }
    }
    fun updateWeight(exercise: Workout,newWeight: String,setExercise: SetExercise){
        _uiState.update {
            val updatedWeightTemplate = TemplateEditor.updateWeight(_uiState.value.activeDraft,exercise,newWeight,setExercise)
            it.copy(activeDraft = updatedWeightTemplate)
        }
    }
    fun updateRepetitions(exercise: Workout,newRepetitions: String,setExercise: SetExercise){
        _uiState.update {
            val updatedRepetitionsTemplate = TemplateEditor.updateRepetitions(_uiState.value.activeDraft,exercise,newRepetitions,setExercise)
            it.copy(activeDraft = updatedRepetitionsTemplate)
        }
    }
    fun updateDaysActive(newDay: String){
        _uiState.update {
            val updatedActiveDaysTemplate = TemplateEditor.updateActiveDay(_uiState.value.activeDraft,newDay)
            it.copy(activeDraft = updatedActiveDaysTemplate)
        }
    }
    fun currentlySavedTemplate(currentlySavedTemplate: Template){
        _uiState.update {
            val newList = it.templates.map { template ->
                if (template.id == currentlySavedTemplate.id) {
                    currentlySavedTemplate
                }else{
                    template
                }
            }
            it.copy(templates = newList)
        }
    }
    fun currentlyEditingTemplate(template: Template){
        _uiState.update { it.copy(
            activeDraft = template,
            isEditing = true
        ) }
    }
    fun createCopyOfTemplate(template: Template){
        _uiState.update {
            val copyTemplate = it.templates.flatMap {
                if(it.id == template.id){
                    val copyTemplate = it.copy(id = UUID.randomUUID().toString(), name = "${it.name} (Copy)")
                    listOf(it,copyTemplate)
                }else{
                    listOf(it)
                }
            }
            it.copy(templates = copyTemplate)
        }
    }
    fun addTemplate(template: Template){
        _uiState.update {
            if(it.isEditing){
                val updatedTemplates = it.templates.map {
                    if(it.id == template.id){
                        template
                    }else{
                        it
                    }
                }
                it.copy(templates = updatedTemplates, isEditing = false)
            }else {
                it.copy(templates = it.templates + template)
            }
        }
    }
    fun removeTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates - template) }
    }
}
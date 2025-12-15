package com.hubert.gymnodders.logic.Template

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Workout.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TemplateViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(Template())
    val uiState = _uiState.asStateFlow()


    fun initialize(template: Template){
        if(_uiState.value.id != template.id){
            _uiState.value = template
        }
    }

    fun addSet(exercise: ExerciseDefinition){

    }

    fun toggleDay(day: String){
        _uiState.update {
            if(it.daysActive.contains(day)){
             it.copy(daysActive = it.daysActive - day)
            }else{
                it.copy(daysActive = it.daysActive + day)
            }
        }
    }
    fun updateName(name: String){
        _uiState.update { currentTemplate ->
            currentTemplate.copy(name = name)
        }
    }
    fun updateDaysActive(daysActive: List<String>){
        _uiState.update { currentTemplate ->
            currentTemplate.copy(daysActive = daysActive)
        }
    }
    fun updateExercises(exercises: List<Workout>){
        _uiState.update { currentTemplate ->
            currentTemplate.copy(exercises = exercises)
        }
    }
    fun saveTemplate(): Template {
        return _uiState.value
    }
}
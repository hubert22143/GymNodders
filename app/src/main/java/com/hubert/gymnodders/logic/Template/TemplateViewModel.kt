package com.hubert.gymnodders.logic.Template

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.ExerciseRepository.ExerciseRepository
import com.hubert.gymnodders.logic.SetExercise.SetExercise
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
    fun updateWeight(exercise: Workout,newWeight: String,setExercise: SetExercise){
        ExerciseRepository.updateWeight(_uiState.value,exercise,newWeight,setExercise)
    }
    fun updateRepetitions(exercise: Workout,newRepetitions: String,setExercise: SetExercise){
        ExerciseRepository.updateRepetitions(_uiState.value,exercise,newRepetitions,setExercise)
    }
    fun removeSet(exercise: Workout,setExercise: SetExercise){
        ExerciseRepository.removeSet(_uiState.value,exercise,setExercise)
    }
    fun addSet(exercise: Workout){
        ExerciseRepository.addSet(_uiState.value,exercise)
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
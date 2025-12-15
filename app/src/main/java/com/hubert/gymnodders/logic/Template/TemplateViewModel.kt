package com.hubert.gymnodders.logic.Template

import androidx.lifecycle.ViewModel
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
        _uiState.update {
            val updatedWeight = it.exercises.map {
                if(it.id == exercise.id){
                    it.copy(
                        sets = it.sets.map {
                            if(it == setExercise){
                                it.copy(weightInput = newWeight)
                            }else{
                                it
                            }
                        }
                    )
                }else{
                    it
                }
            }
            it.copy(exercises = updatedWeight)
        }
    }
    fun updateRepetitions(exercise: Workout,newRepetitions: String,setExercise: SetExercise){
        _uiState.update {
            val updatedRepetitions = it.exercises.map {
                if(it.id == exercise.id){
                    it.copy(
                        sets = it.sets.map {
                            if(it == setExercise){
                                it.copy(weightInput = newRepetitions)
                            }else{
                                it
                            }
                        }
                    )
                }else{
                    it
                }
            }
            it.copy(exercises = updatedRepetitions)
        }
    }


    fun addSet(exercise: Workout){
        _uiState.update {
            val updatedExercises = it.exercises.map {
                if(it.id == exercise.id){
                    val newSet = SetExercise()
                    it.copy(sets = it.sets + newSet)
                }else{
                    it
                }
            }
            it.copy(exercises = updatedExercises)
        }
    }
    fun removeSet(exercise: Workout,setExercise: SetExercise){
        _uiState.update {
            val updatedList = it.exercises.map {
                if(it.id == exercise.id){
                    it.copy(sets = it.sets - setExercise)
                }else{
                    it
                }
            }
            it.copy(exercises = updatedList)
        }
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
package com.hubert.gymnodders.logic.ExerciseDatabase

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ExerciseDatabaseViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ExerciseDatabaseModel())
    val uiState = _uiState.asStateFlow()
    init {
        loadLocalExercises()
    }
    fun loadLocalExercises(){
        val exercises = ExerciseDatabase.getAllExercises()
        _uiState.value = _uiState.value.copy(
            exercisesList = exercises
        )
    }
    fun updateExerciseFavouriteStatus(id: Int, isMarked: Boolean){
        _uiState.value = _uiState.value.copy(
            exercisesList = _uiState.value.exercisesList.map{exercise ->
                if(exercise.id == id){
                    exercise.copy(isMarked = isMarked)
                }else{
                    exercise
                }
            }
        )
        ExerciseDatabase.updateExerciseFavouriteStatus(id,isMarked)
    }
}
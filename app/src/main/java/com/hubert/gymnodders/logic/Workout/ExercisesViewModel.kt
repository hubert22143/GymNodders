package com.hubert.gymnodders.logic.Workout

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class WorkoutManager : ViewModel(){
    private val _uiState = MutableStateFlow<List<Workout>>(emptyList())
    val uiState = _uiState.asStateFlow()


    fun addWorkout(workout: Workout){
        _uiState.value += workout
    }
    fun removeWorkout(workout: Workout){
        _uiState.value -= workout
    }
}
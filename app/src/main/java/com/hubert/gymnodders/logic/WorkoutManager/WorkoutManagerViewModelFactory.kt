package com.hubert.gymnodders.logic.WorkoutManager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.hubert.gymnodders.logic.DTO.WorkoutStorage

class WorkoutManagerViewModelFactory(private val workoutStorage: WorkoutStorage) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(WorkoutManagerViewModel::class.java)){
            return WorkoutManagerViewModel(workoutStorage) as T
        }
        throw IllegalArgumentException("Unknown viewModel class")
    }
}
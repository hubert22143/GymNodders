package com.hubert.gymnodders.logic.WorkoutManager

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.DTO.WorkoutStorage
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class WorkoutManagerViewModel(private val workoutsStorage: WorkoutStorage) : ViewModel() {
    private val _uiState = MutableStateFlow(WorkoutManagerModel())
    val uiState = _uiState.asStateFlow()

    init{
        loadSavedTemplates()
    }

    fun saveFinishedTemplate(template: Template){
        _uiState.update {
            val updatedTemplateList = it.finishedWorkouts.plus(template)
            workoutsStorage.saveTemplates(updatedTemplateList)
            it.copy(finishedWorkouts = updatedTemplateList)
        }
    }
    fun loadSavedTemplates(){
        _uiState.update {
            val loadedTemplates = workoutsStorage.loadTemplates()
            it.copy(finishedWorkouts = loadedTemplates)
        }
    }
}
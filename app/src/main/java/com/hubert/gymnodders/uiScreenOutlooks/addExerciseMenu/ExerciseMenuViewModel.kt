package com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ExerciseMenuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ExerciseMenuUiState())
    val uiState = _uiState.asStateFlow()

    fun onChangeSearchText(text: String){
        _uiState.update { it.copy(searchText = text) }

    }
    fun onToggleFavorites(){
        _uiState.update { it.copy(isFavoritesOnly = !it.isFavoritesOnly) }

    }
    fun onChangeSelectedCategory(name : String){
        _uiState.update { it.copy(selectedCategory = name) }
    }





    private fun
}
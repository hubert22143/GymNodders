package com.hubert.gymnodders.logic.Navigation

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CurrentInstanceViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(CurrentInstanceModel(NavigationType.HOME))
    private val _isBottomBarVisible = MutableStateFlow(true)
    val uiState = _uiState.asStateFlow()
    val isBottomBarVisible = _isBottomBarVisible.asStateFlow()
    fun updateCurrentInstance(newType: NavigationType){
        _uiState.value = CurrentInstanceModel(newType)
    }
    fun toggleBottomBarVisibility(){
        _isBottomBarVisible.update { !it }
    }
}
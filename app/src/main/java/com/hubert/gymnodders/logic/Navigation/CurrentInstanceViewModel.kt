package com.hubert.gymnodders.logic.Navigation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CurrentInstanceViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(CurrentInstanceModel(NavigationType.HOME))
    val uiState = _uiState.asStateFlow()

    fun updateCurrentInstance(newType: NavigationType){
        _uiState.value = CurrentInstanceModel(newType)
    }
}
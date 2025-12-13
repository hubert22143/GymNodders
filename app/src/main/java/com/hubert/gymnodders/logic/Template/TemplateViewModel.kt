package com.hubert.gymnodders.logic.Template

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TemplateViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(Template())
    val uiState = _uiState.asStateFlow()


    fun updateName(name: String){
        _uiState.update { currentTemplate ->
            currentTemplate.copy(name = name)
        }
    }

}
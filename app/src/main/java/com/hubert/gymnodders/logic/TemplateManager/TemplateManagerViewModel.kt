package com.hubert.gymnodders.logic.TemplateManager

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TemplateManagerViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(TemplateManagerModel())
    val uiState = _uiState.asStateFlow()

    fun currentlySavedTemplate(template: Template){
        _uiState.update {  }
    }
    fun currentlyEditingTemplate(template: Template){
        _uiState.update { it.copy(currentEditedTemplate = template, isEditing = true) }
    }
    fun addTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates + template ) }
    }
    fun removeTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates - template) }
    }
}
package com.hubert.gymnodders.logic.TemplateManager

import TemplateManagerModel
import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TemplateManagerViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(TemplateManagerModel())
    val uiState = _uiState.asStateFlow()

    fun currentlySavedTemplate(currentlySavedTemplate: Template){
        _uiState.update {
            val newList = it.templates.map { template ->
                if (template.id == currentlySavedTemplate.id) {
                    currentlySavedTemplate
                }else{
                    template
                }
            }
            it.copy(templates = newList)
        }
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
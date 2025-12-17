package com.hubert.gymnodders.logic.TemplateManager

import TemplateManagerModel
import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.UUID

class TemplateManagerViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(TemplateManagerModel())
    private val _draftTemplateInstance = MutableStateFlow(Template())
    val draftTemplateInstance = _draftTemplateInstance.asStateFlow()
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
    fun createCopyOfTemplate(template: Template){
        _uiState.update {
            val copyTemplate = it.templates.flatMap {
                if(it.id == template.id){
                    val copyTemplate = it.copy(id = UUID.randomUUID().toString(), name = "${it.name} (Copy)")
                    listOf(it,copyTemplate)
                }else{
                    listOf(it)
                }
            }
            it.copy(templates = copyTemplate)
        }
    }


    fun addTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates + template ) }
    }
    fun removeTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates - template) }
    }
    fun returnFullWeek() : List<String>{
        return listOf("MON","TUE","WED","THUR","FRI","SAT","SUN")
    }
}
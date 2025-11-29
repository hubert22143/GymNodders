package com.example.gymnodders.Logic

import androidx.compose.runtime.mutableStateListOf

class TemplateManager {
    var templates = mutableStateListOf<Template>()

    fun addTemplate(template: Template){
        templates.add(template)
    }
    fun removeTemplate(template: Template){
        templates.remove(template)
    }


}
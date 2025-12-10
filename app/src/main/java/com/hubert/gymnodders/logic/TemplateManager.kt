package com.hubert.gymnodders.logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.setValue


object TemplateManagerIndex{
    var index by mutableIntStateOf(0)
}

class TemplateManager {
    var templates = mutableStateListOf<Template>()

    fun returnAsList(): List<TemplateDTO> {
        return templates.map{ template ->
            template.toDtoTemplate()
        }
    }

    fun addTemplate(template: Template){
        templates.add(template)
    }
    fun removeTemplate(template: Template){
        templates.remove(template)
    }
    fun createTemplateCopy(template: Template) : Template{
        val templateCopy = Template(
            initialName = template.getName(),
            initialDaysActive = template.returnWeekHandler(),
            initialExercises = template.getExercises(),
        )
        templateCopy.updateId()
        templateCopy.updateName("${template.getName()}(Copy${TemplateManagerIndex.index})")
        TemplateManagerIndex.index++

        templates.add(templateCopy)
        return templateCopy
    }
    fun updateTemplate(template: Template){
        val index = templates.indexOfFirst { it.getId() == template.getId() }
        if(index != -1){
            templates[index] = template
        }
    }


}
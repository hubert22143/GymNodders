package com.hubert.gymnodders.Logic

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
object templateManagerIndex{
    var index by  mutableStateOf(0)
}

class TemplateManager {
    var templates = mutableStateListOf<Template>()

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
        templateCopy.updateName("${template.getName()}(Copy${templateManagerIndex.index})")
        templateManagerIndex.index++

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
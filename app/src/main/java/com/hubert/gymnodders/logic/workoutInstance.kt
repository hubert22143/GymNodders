package com.hubert.gymnodders.logic

import androidx.compose.runtime.mutableStateOf

object WorkoutInstanceState{
    var template: Template? = null
    var isActive =  mutableStateOf(false)
    fun isCreated(newTemplate: Template){
        template = newTemplate
        isActive.value = true
    }
    fun isDiscarded(){
        template = null
        isActive.value = false
    }
    fun getCurrentTemplate() : Template{
        return template!!
    }
}

package com.hubert.gymnodders.logic.RoutineManager

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.Template.TemplateEditor
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Workout.Workout
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RoutineViewModel : ViewModel(){
    private val _uiState = MutableStateFlow(RoutineModel())
    val uiState = _uiState.asStateFlow()


    fun addTemplate(){

    }

    fun addSet(){

    }
    fun removeSet(){

    }
    fun addExercise(){

    }
    fun removeExercise(){

    }
}
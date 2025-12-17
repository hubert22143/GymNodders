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


    fun initializeCurrentWorkout(currentTemplate: Template){
     _uiState.update {it.copy(template = currentTemplate)}
    }
    fun updateWeight(exercise: Workout, newWeight: String, currentSet: SetExercise){
        TemplateEditor.updateWeight(_uiState.value.template,exercise,newWeight,currentSet)
    }
    fun updateReps(exercise: Workout,newRepetitions: String,currentSet: SetExercise){
        TemplateEditor.updateRepetitions(_uiState.value.template,exercise,newRepetitions,currentSet)
    }
    fun removeSet(exercise: Workout,setExercise: SetExercise){
        TemplateEditor.removeSet(_uiState.value.template,exercise,setExercise)
    }
    fun addSet(exercise: Workout){
        TemplateEditor.addSet(_uiState.value.template,exercise)

    }



}
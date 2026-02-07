package com.hubert.gymnodders.logic.TemplateManager

import TemplateManagerModel
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hubert.gymnodders.logic.DTO.TemplateError
import com.hubert.gymnodders.logic.DTO.TemplateStorage
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.SetExercise.SetExercise
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Template.TemplateEditor
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import com.hubert.gymnodders.logic.Workout.Workout
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

class TemplateManagerViewModel(private val storage: TemplateStorage) : ViewModel(){
    private val _uiState = MutableStateFlow(TemplateManagerModel())
    private var timerJob: Job? = null
    val uiState = _uiState.asStateFlow()

    init {
        loadTemplates()
    }
    fun discardStartingTemplate(){
        _uiState.update {
            it.workoutDuration.resetTimer()
            it.copy(currentlyStartingTemplate = Template(), currentIndex = 0 , workoutStarted = false) }
        timerJob?.cancel()
        timerJob = null
    }
    fun initializeStartingWorkout(template: Template) : Template{
        _uiState.update { it.copy(currentlyStartingTemplate = template, currentIndex = 0 , workoutStarted = true) }
        timerJob?.cancel()
        timerJob = viewModelScope.launch(Dispatchers.Default) {
            _uiState.value.workoutDuration.startTimer()
        }
        return template
    }
    fun updateCurrentIndex(newIndex: Int){
        _uiState.update { it.copy(currentIndex = newIndex) }
    }
    fun loadTemplates(){
        try{
            val loaded = storage.loadTemplates()
            _uiState.update { it.copy(templates = loaded) }
            Log.d("Correctly loaded the templates...","...")
        }catch (e: Exception){
            TemplateError("Failed to load the template in Manager ${e.message}")
        }
    }
    fun saveTemplates(){
        try {
            storage.saveTemplates(_uiState.value.templates)
            Log.d("Correctly saved the templates","...")
        }catch (e: Exception){
            TemplateError("Failed to Save the templates in Manager ${e.message}")
        }
    }

    fun clearDraftTemplate(){
        _uiState.update {
            val blankTemplate = Template()
            it.copy(activeDraft = blankTemplate)
        }
    }
    fun addExercise(exercise: ExerciseDefinition){
        _uiState.update{
            val updatedTemplate = TemplateEditor.addExercise(_uiState.value.activeDraft,exercise)
            it.copy(activeDraft = updatedTemplate)
        }
    }
    fun addSet(exercise: Workout){
        _uiState.update {
            if(_uiState.value.workoutStarted){
                val updatedSetList = TemplateEditor.addSet(_uiState.value.currentlyStartingTemplate, exercise)
                it.copy(currentlyStartingTemplate = updatedSetList)
            }else {
                val updatedSetList = TemplateEditor.addSet(_uiState.value.activeDraft, exercise)
                it.copy(activeDraft = updatedSetList)
            }
        }
    }
    fun removeSet(exercise: Workout,setExercise: SetExercise){
        _uiState.update {
            if(_uiState.value.workoutStarted){
                val updatedSetList = TemplateEditor.removeSet(_uiState.value.currentlyStartingTemplate, exercise, setExercise)
                it.copy(currentlyStartingTemplate = updatedSetList)

            }else {
                val updatedSetList =
                    TemplateEditor.removeSet(_uiState.value.activeDraft, exercise, setExercise)
                it.copy(activeDraft = updatedSetList)
            }
        }
    }
    fun removeLastSet(exercise: Workout){
        _uiState.update {
            val updatedTemplate = TemplateEditor.dropLastSet(_uiState.value.currentlyStartingTemplate,exercise)
            it.copy(currentlyStartingTemplate = updatedTemplate)
        }
    }
    fun updateTemplateName(newTemplateName: String){
        _uiState.update {
            val updatedNameTemplate = TemplateEditor.updateName(_uiState.value.activeDraft,newTemplateName)
            it.copy(activeDraft = updatedNameTemplate)
        }
    }
    fun updateWeight(exercise: Workout,newWeight: String,setExercise: SetExercise){
        _uiState.update {
            if(_uiState.value.workoutStarted){
                val updatedWeightTemplate = TemplateEditor.updateWeight(
                    _uiState.value.currentlyStartingTemplate,
                    exercise,
                    newWeight,
                    setExercise
                )
                it.copy(currentlyStartingTemplate = updatedWeightTemplate)
            }else {
                val updatedWeightTemplate = TemplateEditor.updateWeight(
                    _uiState.value.activeDraft,
                    exercise,
                    newWeight,
                    setExercise
                )
                it.copy(activeDraft = updatedWeightTemplate)
            }
        }
    }
    fun updateRepetitions(exercise: Workout,newRepetitions: String,setExercise: SetExercise){
        _uiState.update {
            if(_uiState.value.workoutStarted){
                val updatedRepetitionsTemplate = TemplateEditor.updateRepetitions(
                    _uiState.value.currentlyStartingTemplate,
                    exercise,
                    newRepetitions,
                    setExercise
                )
                it.copy(currentlyStartingTemplate = updatedRepetitionsTemplate)
            }else {
                val updatedRepetitionsTemplate = TemplateEditor.updateRepetitions(
                    _uiState.value.activeDraft,
                    exercise,
                    newRepetitions,
                    setExercise
                )
                it.copy(activeDraft = updatedRepetitionsTemplate)
            }
        }
    }
    fun updateDaysActive(newDay: String){
        _uiState.update {
            val updatedActiveDaysTemplate = TemplateEditor.updateActiveDay(_uiState.value.activeDraft,newDay)
            it.copy(activeDraft = updatedActiveDaysTemplate)
        }
    }
    fun currentlyEditingTemplate(template: Template){
        _uiState.update { it.copy(
            activeDraft = template,
            isEditing = true
        ) }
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
        saveTemplates()
    }
    fun addTemplate(template: Template){
        _uiState.update {
            if(it.isEditing){
                val updatedTemplates = it.templates.map {
                    if(it.id == template.id){
                        template
                    }else{
                        it
                    }
                }
                it.copy(templates = updatedTemplates, isEditing = false)
            }else {
                it.copy(templates = it.templates + template)
            }
        }
        saveTemplates()
    }
    fun removeTemplate(template: Template){
        _uiState.update { it.copy(templates = it.templates - template) }
        saveTemplates()
    }
    fun saveCurrentWorkout() : PerformedWorkout{
        //timer snapshot, to be sent further into history...
        val totalTimeSpent = _uiState.value.workoutDuration.uiState.value.totalTime
        val currentTemplate = _uiState.value.currentlyStartingTemplate

        val currentlySavedWorkout = PerformedWorkout(
            template = currentTemplate.copy(
                exercises = currentTemplate.exercises.map { exercise ->
                    exercise.copy(sets = exercise.sets.filter { it.isCompleted })
                }
            ),
            workoutDuration = totalTimeSpent
        )
        _uiState.update {
            it.workoutDuration.resetTimer()
            it.copy(
                currentlyStartingTemplate = Template(),
                currentIndex = 0,
                workoutStarted = false) }
        timerJob?.cancel()
        timerJob = null
        return currentlySavedWorkout
    }
    fun updateCurrentSetExerciseState(workout: Workout,setExercise: SetExercise){
        _uiState.update {
            val updatedSetExercise = TemplateEditor.toggleCompletedSet(_uiState.value.currentlyStartingTemplate,workout,setExercise)
            it.copy(currentlyStartingTemplate = updatedSetExercise)
        }
    }
    fun returnWorkoutPercentageProgress(finishedSets: Int, totalSets: Int) : Float{
        return if(totalSets > 0) finishedSets.toFloat() / totalSets else 0f
    }
    fun getSummary(template: Template) : WorkoutSummary{
        val allSets = template.exercises.flatMap { it.sets }
        if(allSets.isEmpty()) return WorkoutSummary()
        return WorkoutSummary(
            totalSets = allSets.size,
            finishedSets = allSets.count { it.isCompleted },
            totalReps = allSets.sumOf { it.repetitions },
            highestWeight = allSets.maxOf { it.weight },
            totalVolume = allSets.sumOf { it.weight * it.repetitions }

        )

    }

}

data class Stat(
    val label: String,
    val value: Int
)
data class WorkoutSummary(
    val totalSets: Stat = ("Total Sets"),
    val finishedSets: Stat = 0,
    val totalReps: Stat = 0,
    val highestWeight: Stat = 0,
    val totalVolume: Stat = 0
)
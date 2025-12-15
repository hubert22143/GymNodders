package com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Muscles.Muscle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class ExerciseMenuViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ExerciseMenuModel())
    val uiState = _uiState.asStateFlow()

    fun onMuscleAdd(newMuscle: Muscle){
        val containsMuscle = _uiState.value.selectedMuscles.contains(newMuscle)
        _uiState.update {
            if(containsMuscle){
                it
            }else {
                it.copy(selectedMuscles = it.selectedMuscles + newMuscle)
            }
        }
    }
    fun onMuscleRemove(muscleToRemove: Muscle){
        val containsMuscleToRemove = _uiState.value.selectedMuscles.contains(muscleToRemove)
        _uiState.update {
            if(containsMuscleToRemove){
                it.copy(selectedMuscles = it.selectedMuscles - muscleToRemove)
            }else{
                it
            }
        }
    }


    fun onCategoryChange(newCategory: String){
        _uiState.update { it.copy(selectedCategory = newCategory) }
    }
    fun onChangeSearchText(text: String){
        _uiState.update { it.copy(searchText = text) }
        filterDatabase()
    }
    fun onToggleFavorites(){
        _uiState.update { it.copy(isFavoritesOnly = !it.isFavoritesOnly) }
        filterDatabase()
    }
    fun onChangeSelectedCategory(name : String){
        _uiState.update { it.copy(selectedCategory = name) }
        filterDatabase()
    }
    fun onToggleExerciseFavorites(currentExercise: ExerciseDefinition){
        _uiState.update {
            val newList = _uiState.value.currentExercises.map{
                if(it.id == currentExercise.id){
                    it.copy(isMarked = !currentExercise.isMarked)
                }else{
                    it
                }
            }

            it.copy(currentExercises = newList)
        }
    }


    private fun filterDatabase(){
        val allExercises = ExerciseDatabase.getAllExercises()

        if(_uiState.value.searchText != "") allExercises.filter { it.name.contains(_uiState.value.searchText,ignoreCase = true) }
        if(_uiState.value.selectedCategory != "") allExercises.filter { it.category == _uiState.value.selectedCategory }
        if(_uiState.value.selectedMuscles.isNotEmpty()) allExercises.filter { it.muscles.any{it in _uiState.value.selectedMuscles} }
        if(_uiState.value.isFavoritesOnly) allExercises.filter { it.isMarked }

        _uiState.update { it.copy(currentExercises = allExercises) }
    }
}
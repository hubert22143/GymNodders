package com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu

import androidx.lifecycle.ViewModel
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Muscles.Muscle
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class ExerciseMenuViewModel : ViewModel() {
    private var allExercisesFromDb = ExerciseDatabase.getAllExercises()
    private val _uiState = MutableStateFlow(ExerciseMenuModel())

    val uiState = _uiState.asStateFlow()

    fun onMuscleAdd(newMuscle: Muscle){
        var allSelectedMuscles = _uiState.value.selectedMuscles
        _uiState.update {
           if(allSelectedMuscles.contains(newMuscle)){
               it
           }else{
               allSelectedMuscles = allSelectedMuscles + newMuscle
           }

            it.copy(selectedMuscles = allSelectedMuscles)
        }
        filterDatabase()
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
        filterDatabase()
    }


    fun onCategoryChange(newCategory: String){
        _uiState.update {
            if(newCategory == it.selectedCategory){
                it.copy(selectedCategory = "")
            }else{
                it.copy(selectedCategory = newCategory)
            }
        }
        filterDatabase()
    }
    fun onChangeSearchText(text: String){
        _uiState.update { it.copy(searchText = text) }
        filterDatabase()
    }
    fun onToggleFavorites(){
        _uiState.update { it.copy(isFavoritesOnly = !it.isFavoritesOnly) }
        filterDatabase()
    }
    fun onToggleExerciseFavorites(currentExercise: ExerciseDefinition){
        allExercisesFromDb = allExercisesFromDb.map {
            if (it.id == currentExercise.id) {
                it.copy(isMarked = !currentExercise.isMarked)
            }else{
                it
            }
        }
        filterDatabase()
    }


    private fun filterDatabase(){
        var filteredDatabase = allExercisesFromDb
        if(_uiState.value.searchText != "") filteredDatabase = filteredDatabase.filter { it.name.contains(_uiState.value.searchText,ignoreCase = true) }
        if(_uiState.value.selectedCategory != "")filteredDatabase = filteredDatabase.filter { it.category == _uiState.value.selectedCategory }
        if(_uiState.value.selectedMuscles.isNotEmpty())filteredDatabase = filteredDatabase.filter { it.muscles.any{it in _uiState.value.selectedMuscles} }
        if(_uiState.value.isFavoritesOnly)filteredDatabase = filteredDatabase.filter { it.isMarked }

        _uiState.update { it.copy(currentExercises = filteredDatabase) }
    }
}
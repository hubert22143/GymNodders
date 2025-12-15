package com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu

import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.ExerciseDefinition.ExerciseDefinition
import com.hubert.gymnodders.logic.Muscles.Muscle

data class ExerciseMenuUiState(
    val currentExercises: List<ExerciseDefinition> = ExerciseDatabase.getAllExercises(),
    val selectedCategory: String = "",
    val selectedMuscles: List<Muscle> = emptyList(),
    val everyMuscle: List<Muscle> = ExerciseDatabase.getAllUniqueMuscles(),
    val searchText: String = "",
    val isFavoritesOnly: Boolean = false
)
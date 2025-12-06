package com.hubert.gymnodders.uiScreenOutlooks.RoutineMenu

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.hubert.gymnodders.Logic.Exercise
import com.hubert.gymnodders.Logic.toWorkoutExercise
import com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu.CategoryTab
import com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu.SelectedCategory


enum class SelectionScreen{
    CATEGORY,
    EXERCISE
}

@Composable
fun ExerciseSelection(onExerciseSelected: (Exercise) -> Unit){
    var currentScreen by remember { mutableStateOf(SelectionScreen.CATEGORY) }
    var selectedCategory by remember { mutableStateOf<String>("")}

    when(currentScreen){
        SelectionScreen.CATEGORY -> {
            CategoryTab( { onCategoryClick ->
                selectedCategory = onCategoryClick;
                currentScreen = SelectionScreen.EXERCISE
            })
        }
        SelectionScreen.EXERCISE -> {
            SelectedCategory(
                selectedType = selectedCategory,
                clickedExercise = {selectedEx ->
                    onExerciseSelected(selectedEx.toWorkoutExercise())
                },
                onBack = {currentScreen = SelectionScreen.CATEGORY}
            )
        }
    }

}
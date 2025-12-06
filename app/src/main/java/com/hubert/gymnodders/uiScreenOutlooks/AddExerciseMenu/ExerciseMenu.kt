package com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.ExerciseDatabase
import com.hubert.gymnodders.Logic.HandleMainInstance
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.AppBaseLayout


object ExerciseScreen {
    const val CATEGORY = "CATEGORY_MENU"
    const val EXERCISE = "EXERCISE_MENU"
    const val DETAILS = "DETAILS_MENU"
}

@Composable
fun ExerciseMenuInitializer(menuLogic: HandleMainInstance){
AppBaseLayout(menuLogic = menuLogic) {
    WorkoutMenu()
}

}
@Composable
fun WorkoutMenu(){
    var exerciseScreen by remember { mutableStateOf(ExerciseScreen.CATEGORY)}
    var selectedCategory by remember { mutableStateOf<String>("")}
    var clickedExercise by remember { mutableStateOf<String>("")}


    when(exerciseScreen){
        ExerciseScreen.CATEGORY -> {
            CategoryTab(onCategoryClick = { clickedCategory ->
                selectedCategory = clickedCategory
                exerciseScreen = ExerciseScreen.EXERCISE
            })
        }
        ExerciseScreen.EXERCISE -> {
            SelectedCategory(selectedType = selectedCategory,
                            clickedExercise = { selectedExercise ->
                                clickedExercise = selectedExercise.name
                                exerciseScreen = ExerciseScreen.DETAILS
                            }, onBack = { exerciseScreen = ExerciseScreen.CATEGORY})
        }

        ExerciseScreen.DETAILS -> {
            SelectedExerciseLayout(clickedExercise, onBack = { exerciseScreen = ExerciseScreen.EXERCISE})

        }

    }

}

@Composable
fun CategoryTab(onCategoryClick: (String) -> Unit){
    val categories = ExerciseDatabase.getAllCategories().toList()
    Column(modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .navigationBarsPadding(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Row(modifier = Modifier.padding(12.dp)){
            Text(
                color = AppColors.DarkWhite,
                text = "Exercises",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Default
            )
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(4)
        ){
            items(categories){category ->
                Card(modifier = Modifier
                    .padding(12.dp)
                    .aspectRatio(1f),
                    colors = CardDefaults.cardColors(
                        containerColor = AppColors.GrayDark
                    ),
                    onClick ={onCategoryClick(category)}) {
                    Column(modifier =
                        Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally){
                        Text(text = category, fontWeight = FontWeight.Bold , color = AppColors.DarkWhite)
                    }
                }
            }
        }
    }
}
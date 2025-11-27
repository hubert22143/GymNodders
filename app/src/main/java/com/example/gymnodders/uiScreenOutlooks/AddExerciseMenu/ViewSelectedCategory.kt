package com.example.gymnodders.uiScreenOutlooks.AddExerciseMenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gymnodders.Logic.Exercise
import com.example.gymnodders.Logic.ExerciseDatabase
import com.example.gymnodders.Logic.ExerciseDatabase.getExerciseByCategory
import com.example.gymnodders.Logic.HandleMainInstance
import com.example.gymnodders.R
import com.example.gymnodders.ui.theme.AppColors
import com.example.gymnodders.uiScreenOutlooks.AppBaseLayout







@Composable
fun SelectedCategory(selectedType : String = "Selected Type",
                     clickedExercise: (ExerciseDatabase.ExerciseDefinition) -> Unit,
                     onBack: () -> Unit){
    val availableExercisesBasedOnType = getExerciseByCategory(selectedType)
    Column(modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .navigationBarsPadding()
        .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically){
            Icon(imageVector = Icons.AutoMirrored.Default.ArrowBack,
                 contentDescription = "Back Arrow",
                 Modifier.size(32.dp)
                     .padding(2.dp)
                     .clickable{
                         onBack()
                     })
            Box(modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
                ) {
                Text(
                    text = selectedType,
                    fontSize = 24.sp
                )
            }

        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = AppColors.DarkWhite
            )
        ){
            LazyColumn(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                items(availableExercisesBasedOnType.size){index ->
                    val currentExercise = availableExercisesBasedOnType[index]
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                        .clickable{clickedExercise(currentExercise)},
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween){
                        Image(
                            painter = painterResource(R.drawable.weight),
                            contentDescription = "Exercise Image",
                            modifier = Modifier.size(64.dp)
                        )
                        Text(
                            text = currentExercise.name,
                            fontSize = 20.sp
                        )
                    }
                }
            }
    }
    }
}
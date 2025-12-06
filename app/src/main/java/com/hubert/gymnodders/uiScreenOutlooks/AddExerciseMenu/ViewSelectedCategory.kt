package com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.ExerciseDatabase
import com.hubert.gymnodders.Logic.ExerciseDatabase.getExerciseByCategory
import com.hubert.gymnodders.R
import com.hubert.gymnodders.ui.theme.AppColors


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
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(modifier = Modifier.weight(1f))
                Text(
                    color = AppColors.DarkWhite,
                    text = selectedType,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.offset(x = (-16).dp)
                )
            Spacer(modifier = Modifier.weight(1f))
        }
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = AppColors.GrayBlack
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
                            color = AppColors.DarkWhite,
                            text = currentExercise.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
    }
    }
}
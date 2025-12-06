package com.hubert.gymnodders.uiScreenOutlooks.AddExerciseMenu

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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.Logic.ExerciseDatabase
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.HRLine
enum class SelectedExerciseDetailsTabs{
    DETAILS,
    HISTORY,
    STATISTICS,
    CHARTS
}
@Composable
fun SelectedExerciseLayout(selectedExercise: String = "Bench Press",
                           onBack: () -> Unit) {
    var SelectedTab by remember { mutableStateOf(SelectedExerciseDetailsTabs.DETAILS) }
    val GetAllExercises = ExerciseDatabase.getAllExercises()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Row(modifier = Modifier
            .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center) {
            IconButton(onClick = onBack) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = selectedExercise,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.W700
                )
            }

        }
        HRLine()
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
               horizontalArrangement = Arrangement.SpaceAround,
               verticalAlignment = Alignment.CenterVertically) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
            Text(
                text = "Details",
                fontSize = 18.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.clickable {
                    SelectedTab = SelectedExerciseDetailsTabs.DETAILS
                },
                color = if (SelectedTab == SelectedExerciseDetailsTabs.DETAILS) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor
            )
            }
            Text(
                text = "HISTORY",
                fontSize = 18.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.clickable {
                    SelectedTab = SelectedExerciseDetailsTabs.HISTORY
                },
                color = if (SelectedTab == SelectedExerciseDetailsTabs.HISTORY) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor
            )
            Text(
                text = "STATISTICS",
                fontSize = 18.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.clickable {
                    SelectedTab = SelectedExerciseDetailsTabs.STATISTICS
                },
                color = if (SelectedTab == SelectedExerciseDetailsTabs.STATISTICS) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor
            )
            Text(
                text = "CHARTS",
                fontSize = 18.sp,
                fontWeight = FontWeight.W700,
                modifier = Modifier.clickable {
                    SelectedTab = SelectedExerciseDetailsTabs.CHARTS
                },
                color = if (SelectedTab == SelectedExerciseDetailsTabs.CHARTS) AppColors.SelectedButtonColor else AppColors.UnselectedButtonColor
            )
        }
        when(SelectedTab){
            SelectedExerciseDetailsTabs.DETAILS -> {
                ExerciseDetailsTabLayout(exerciseName = selectedExercise)
            }
            SelectedExerciseDetailsTabs.HISTORY -> {
                ExerciseHistoryTabLayout(exerciseName = selectedExercise)
            }
            SelectedExerciseDetailsTabs.STATISTICS -> {
                ExerciseStatisticsTabLayout(exerciseName = selectedExercise)
            }
            SelectedExerciseDetailsTabs.CHARTS -> {
                ExerciseChartsTabLayout(exerciseName = selectedExercise)
            }
        }

    }
}

@Composable
fun ExerciseDetailsTabLayout(exerciseName: String){
    val selectedExercise = ExerciseDatabase.getExerciseByName(exerciseName)
    Column(modifier = Modifier
        .fillMaxWidth()
        .statusBarsPadding()
        .navigationBarsPadding()
        .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {
        Text ( text = "Exercise Sample " , fontWeight = FontWeight.Bold)
       /* Icon(
            painter = selectedExercise?.exerciseImage!!,
            contentDescription = "Exercise Image",
            modifier = Modifier
                .size(200.dp)
                .padding(12.dp
        )
        */
        Text ( text = "Targetted Muscles" , fontWeight = FontWeight.Bold)
        Column(modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Center) {
            Text(
                text = "Main Muscles:",
                fontWeight = FontWeight.Bold
            )
            Row(modifier = Modifier.fillMaxWidth()){
                //... petla z wyswietlania miesni docelowych
            }
            Text(
                text = "Synergist muscles",
                fontWeight = FontWeight.Bold
            )
            Row(modifier = Modifier.fillMaxWidth()){
                //... petla z wyswietlania miesni synergistycznych
            }
            Text(
                text = "Stabilizer muscles",
                fontWeight = FontWeight.Bold
            )
            Row(modifier = Modifier.fillMaxWidth()){
                //... petla z wyswietlania miesni stabilizujacych
            }

        }

    }

}
@Composable
fun ExerciseHistoryTabLayout(exerciseName: String){
    val selectedExercise = ExerciseDatabase.getExerciseByName(exerciseName)
    Text( text = "History will be shown there",
        fontWeight = FontWeight.Bold)



}
@Composable
fun ExerciseStatisticsTabLayout(exerciseName: String){
    val selectedExercise = ExerciseDatabase.getExerciseByName(exerciseName)
    Text( text = "Statistics will be shown there",
        fontWeight = FontWeight.Bold)


}
@Composable
fun ExerciseChartsTabLayout(exerciseName: String){
    val selectedExercise = ExerciseDatabase.getExerciseByName(exerciseName)
    Text("Statistics chart will be shown there",
        fontWeight = FontWeight.Bold)


}
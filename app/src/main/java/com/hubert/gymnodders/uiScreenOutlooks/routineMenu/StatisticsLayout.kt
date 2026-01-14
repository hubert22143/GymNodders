package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DriveFileRenameOutline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.DTO.TemplateStorage
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import com.hubert.gymnodders.logic.Workout.Workout
import com.hubert.gymnodders.ui.theme.AppColors


@Composable
fun StatisticsLayout(modifier: Modifier, viewModel: TemplateManagerViewModel, workout: PerformedWorkout?, onExitSummary: () -> Unit){
    if (workout != null) {
        val workoutStatistics = mutableMapOf(
            "DURATION" to workout.workoutDuration,
            "TOTAL EXERCISES" to workout.template.exercises.size,
            "SETS" to viewModel.getTotalAmountOfFinishedSets(workout.template),
            "TOTAL REPETITIONS" to viewModel.getTotalAmountOfTotalRepetitions(workout.template),
            "HEAVIEST WEIGHT" to viewModel.getHighestAmountOfWeightCarried(workout.template),
            "TOTAL CARRIED" to viewModel.getTotalAmountLifted(workout.template)
        )
        val totalSets = viewModel.getTotalAmountOfSets(workout.template)
        val totalFinishedSets = viewModel.getTotalAmountOfFinishedSets(workout.template)
        val progress = viewModel.returnWorkoutPercentageProgress(totalFinishedSets, totalSets)
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(AppColors.globalLightBlue)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Workout Summary",
                        modifier = Modifier.align(alignment = Alignment.Center),
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.White
                    )
                    IconButton(
                        onClick = { onExitSummary() },
                        modifier = Modifier.align(alignment = Alignment.CenterEnd)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ExitToApp,
                            tint = AppColors.White,
                            contentDescription = "Exit the Workout Summary"
                        )
                    }
                }
                LazyColumn(modifier = Modifier.padding(5.dp)) {
                    item {
                        Text(
                            "Workout Data",
                            color = AppColors.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(5.dp)
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(5.dp)
                                .background(AppColors.menuDarker, shape = RoundedCornerShape(10.dp))
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    workout.template.name,
                                    color = AppColors.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                Column() {
                                    Text(
                                        "Date: ${workout.date}",
                                        color = AppColors.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Column() {
                                    Text(
                                        "...",
                                        color = AppColors.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                            }
                        }
                    }
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(5.dp)
                                .background(AppColors.menuDarker, shape = RoundedCornerShape(10.dp))
                                .border(1.dp, AppColors.Gray, shape = RoundedCornerShape(10.dp))
                                .padding(15.dp)
                        ) {
                            Text(
                                "Completed percentage of workout",
                                color = AppColors.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .align(alignment = Alignment.TopStart)
                                    .padding(5.dp)
                            )
                            Text(
                                "Percentage ${progress * 100}" + "%",
                                color = AppColors.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .align(alignment = Alignment.BottomEnd)
                                    .padding(5.dp)
                            )
                            LinearProgressIndicator(
                                progress = { progress },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(5.dp)
                                    .align(alignment = Alignment.BottomCenter),
                                color = AppColors.Green,
                                trackColor = AppColors.Green.copy(alpha = 0.2f)
                            )
                        }
                    }
                    items(workoutStatistics.toList().chunked(2)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AppColors.menuDarker, shape = RoundedCornerShape(5.dp))
                                .padding(5.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            it.forEach { (key, value) ->
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .background(
                                            AppColors.menuMuchDarker,
                                            shape = RoundedCornerShape(5.dp)
                                        )
                                        .padding(5.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        key,
                                        fontWeight = FontWeight.Bold,
                                        color = AppColors.White,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        text = "$value",
                                        fontWeight = FontWeight.Bold,
                                        color = AppColors.White,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                    items(workout.template.exercises) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(5.dp), verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StatisticsExerciseLayout(it)
                        }
                    }
                }
            }
        }
    } else{
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("No workout data available", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

    }
}
@Composable
fun StatisticsExerciseLayout(exercise: Workout){
    Card(
        modifier = Modifier.padding(bottom = 6.dp),
        shape = RoundedCornerShape(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppColors.DarkWhite
        )
    ) {
        Row(
            modifier = Modifier
                .padding(3.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Exercise Image",
                modifier = Modifier.size(80.dp)
            )
            Column {
                Text(
                    text = exercise.name,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(bottom = 5.dp),
                    fontWeight = FontWeight.Bold,
                    color = AppColors.Black
                )
                Text("Body part: ${ExerciseDatabase.getCategoryById(exercise.exerciseDefinitionId)}", color = AppColors.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Rest Time: ${exercise.restTime}", color = AppColors.Gray , fontSize = 12.sp , fontWeight = FontWeight.Bold)
            }
            Icon(
                modifier = Modifier.size(25.dp),
                imageVector = Icons.Default.DriveFileRenameOutline,
                contentDescription = "Edit Exercise"
            )
        }
        Column(
            modifier = Modifier
                .padding(6.dp)
                .background(AppColors.Gray)
                .fillMaxWidth(),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("SET", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
                Text("WEIGHT(kg)", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
                Text("REPS", color = AppColors.Black , fontSize = 15.sp , fontWeight = FontWeight.Bold)
            }
            Column() {
                exercise.sets.forEachIndexed { index, set ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${index + 1}",
                                color = AppColors.Black,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = set.weight,
                                color = AppColors.Black,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = set.repetitions,
                                color = AppColors.Black,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
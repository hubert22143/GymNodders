package com.hubert.gymnodders.uiScreenOutlooks.routineMenu

import androidx.compose.foundation.background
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.ExerciseDatabase.ExerciseDatabase
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import com.hubert.gymnodders.logic.Workout.Workout
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens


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
                .background(AppColors.background)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.spaceMd),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.size(Dimens.iconXl))
                    Text(
                        "Workout Summary",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    )
                    IconButton(onClick = { onExitSummary() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ExitToApp,
                            tint = AppColors.textPrimary,
                            modifier = Modifier.size(Dimens.iconMd),
                            contentDescription = "Exit the Workout Summary"
                        )
                    }
                }
                LazyColumn(modifier = Modifier.padding(Dimens.spaceSm)) {
                    item {
                        Text(
                            "Workout Data",
                            color = AppColors.textPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(Dimens.spaceSm)
                        )
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(Dimens.spaceSm),
                            shape = RoundedCornerShape(Dimens.radiusMd),
                            colors = CardDefaults.cardColors(containerColor = AppColors.surface)
                        ) {
                            Column(modifier = Modifier.padding(Dimens.spaceMd)) {
                                Text(
                                    workout.template.name,
                                    color = AppColors.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    modifier = Modifier.align(Alignment.CenterHorizontally)
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = Dimens.spaceSm),
                                    horizontalArrangement = Arrangement.SpaceEvenly
                                ) {
                                    Text(
                                        "Date: ${workout.formatDate(workout.date)}",
                                        color = AppColors.textMuted,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                        }
                    }
                    item {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(Dimens.spaceSm),
                            shape = RoundedCornerShape(Dimens.radiusMd),
                            colors = CardDefaults.cardColors(containerColor = AppColors.surface)
                        ) {
                            Column(modifier = Modifier.padding(Dimens.spaceLg)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        "Completion",
                                        color = AppColors.textMuted,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        "${(progress * 100).toInt()}%",
                                        color = AppColors.primary,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { progress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = Dimens.spaceSm)
                                        .height(Dimens.spaceXs),
                                    color = AppColors.primary,
                                    trackColor = AppColors.primary.copy(alpha = 0.2f)
                                )
                            }
                        }
                    }
                    items(workoutStatistics.toList().chunked(2)) { row ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Dimens.spaceSm, vertical = Dimens.spaceXs),
                            horizontalArrangement = Arrangement.spacedBy(Dimens.spaceSm)
                        ) {
                            row.forEach { (key, value) ->
                                Card(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(Dimens.radiusSm),
                                    colors = CardDefaults.cardColors(containerColor = AppColors.surfaceDark)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(Dimens.spaceMd),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            key,
                                            fontWeight = FontWeight.Medium,
                                            color = AppColors.textMuted,
                                            fontSize = 11.sp
                                        )
                                        Text(
                                            text = "$value",
                                            fontWeight = FontWeight.Bold,
                                            color = AppColors.textPrimary,
                                            fontSize = 16.sp
                                        )
                                    }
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
        modifier = Modifier.padding(horizontal = Dimens.spaceSm, vertical = Dimens.spaceXs),
        shape = RoundedCornerShape(Dimens.radiusMd),
        colors = CardDefaults.cardColors(containerColor = AppColors.surface)
    ) {
        Column(modifier = Modifier.padding(Dimens.spaceMd)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Dimens.spaceMd),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Card(
                    shape = RoundedCornerShape(Dimens.radiusSm),
                    colors = CardDefaults.cardColors(containerColor = AppColors.primary.copy(alpha = 0.2f))
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Exercise completed",
                        modifier = Modifier.size(40.dp).padding(Dimens.spaceSm),
                        tint = AppColors.primary
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = exercise.name,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppColors.textPrimary
                    )
                    Text(
                        "Body part: ${ExerciseDatabase.getCategoryById(exercise.exerciseDefinitionId)}",
                        color = AppColors.textMuted,
                        fontSize = 12.sp
                    )
                }
            }

            if (exercise.sets.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = Dimens.spaceMd)
                        .background(AppColors.surfaceVariant, RoundedCornerShape(Dimens.radiusSm))
                        .padding(Dimens.spaceSm)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        Text("SET", color = AppColors.textMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("KG", color = AppColors.textMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("REPS", color = AppColors.textMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                    exercise.sets.forEachIndexed { index, set ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = Dimens.spaceXs),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            Text("${index + 1}", color = AppColors.primary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text(set.weight, color = AppColors.textPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text(set.repetitions, color = AppColors.textPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
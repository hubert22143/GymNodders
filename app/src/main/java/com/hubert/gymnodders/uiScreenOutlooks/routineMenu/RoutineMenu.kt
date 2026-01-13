package com.hubert.gymnodders.uiScreenOutlooks.routineMenu
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hubert.gymnodders.R
import com.hubert.gymnodders.logic.DTO.TemplateStorage
import com.hubert.gymnodders.logic.Navigation.CurrentInstanceViewModel
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModel
import com.hubert.gymnodders.logic.TemplateManager.TemplateManagerViewModelFactory
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModel
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu.ExercisesScreenHandler


object RoutineScreen{
    const val MAIN = "ROUTINE_MENU"
    const val ADD = "ADD_ROUTINE"
    const val SELECT = "SELECT_EXERCISE"
    const val START_ROUTINE = "START ROUTINE"
    const val STATISTICS = "STATISTICS"
}
@Composable
fun RoutineMenu(modifier: Modifier,currentNavModel: CurrentInstanceViewModel,workoutStorage: WorkoutManagerViewModel){
    val context = LocalContext.current
    val latestFinishedWorkout: PerformedWorkout
    val viewModel: TemplateManagerViewModel = viewModel(
        factory = TemplateManagerViewModelFactory(
            TemplateStorage(context)
        )
    )
    val workoutUiState = workoutStorage.uiState.collectAsState()
    var routineScreen by remember { mutableStateOf(RoutineScreen.MAIN)}
        when(routineScreen){
            RoutineScreen.MAIN -> RoutineMenuInitializer(
                modifier,
                viewModel = viewModel,
                onAddRoutine = {//
                    routineScreen = RoutineScreen.ADD},
                onEditClick = { template ->
                    viewModel.currentlyEditingTemplate(template)
                    routineScreen = RoutineScreen.ADD
                },
                onStartRoutine = {
                    viewModel.initializeStartingWorkout(it)
                    routineScreen = RoutineScreen.START_ROUTINE
                }
            )
            RoutineScreen.ADD -> AddRoutineLayout(
                modifier,
                onBackClick = { routineScreen = RoutineScreen.MAIN },
                addExercise = { routineScreen = RoutineScreen.SELECT},
                onSave = {
                    viewModel.addTemplate(it)
                    viewModel.clearDraftTemplate()
                    routineScreen = RoutineScreen.MAIN},
                viewModel = viewModel
            )
            RoutineScreen.SELECT -> {
                ExercisesScreenHandler(modifier,
                    onExerciseRowClick ={
                        viewModel.addExercise(it)
                        routineScreen = RoutineScreen.ADD
                    }
                )
            }
            RoutineScreen.START_ROUTINE -> {
                StartRoutine(
                    currentTemplate = viewModel,
                    onDiscardTemplate = {
                        currentNavModel.toggleBottomBarVisibility()
                        routineScreen = RoutineScreen.MAIN
                    },
                    onSaveWorkout = {
                        workoutStorage.saveFinishedTemplate(viewModel.saveCurrentWorkout())
                        currentNavModel.toggleBottomBarVisibility()
                        routineScreen = RoutineScreen.STATISTICS
                    }
                    )
                currentNavModel.toggleBottomBarVisibility()
            }

            RoutineScreen.STATISTICS -> {
                currentNavModel.toggleBottomBarVisibility()
                StatisticsLayout(modifier, viewModel, workoutUiState.value.latestPerformedWorkout,
                    onExitSummary = {routineScreen = RoutineScreen.MAIN;
                                     currentNavModel.toggleBottomBarVisibility()
                    }
                )
            }
        }
    }

enum class TemplateNav{
    MY_TEMPLATES,
    CUSTOM_TEMPLATES
}
@Composable
fun RoutineMenuInitializer(modifier: Modifier,
                           viewModel: TemplateManagerViewModel,
                           onAddRoutine: () -> Unit,
                           onEditClick: (Template) -> Unit,
                           onStartRoutine: (Template) -> Unit){
    var currentTemplateNavigation by remember { mutableStateOf(TemplateNav.MY_TEMPLATES)}
    val uiState by viewModel.uiState.collectAsState()
    Box(modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 5.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Your Routines",
                color = AppColors.DarkWhite,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    "My Templates",
                    color = if(currentTemplateNavigation == TemplateNav.MY_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = TemplateNav.MY_TEMPLATES
                    })
                Text(
                    "Custom Routines",
                    color = if(currentTemplateNavigation == TemplateNav.CUSTOM_TEMPLATES) AppColors.DarkWhite else AppColors.Gray,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        currentTemplateNavigation = TemplateNav.CUSTOM_TEMPLATES
                    })
            }
            HorizontalDivider(thickness = 1.dp, color = AppColors.Gray)
            when (currentTemplateNavigation) {
                TemplateNav.MY_TEMPLATES -> {
                    LazyColumn(modifier = Modifier.fillMaxWidth()){
                        items(uiState.templates , key = {it.id}){ template ->
                            RoutineTemplateCard(template = template,
                                onEditClick = {onEditClick(template)},
                                viewModel = viewModel,
                                onStartRoutine = onStartRoutine )
                        }
                    }
                }

                TemplateNav.CUSTOM_TEMPLATES -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("There is no custom templates yet", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        Button(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = AppColors.Green,
                contentColor = Color.White,
                disabledContainerColor = Color.Gray,
                disabledContentColor = Color.White
            ),
            onClick = onAddRoutine
        ) {
            Text("Add Template", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Icon(
                painter = painterResource(R.drawable.add),
                contentDescription = "Add Template",
                tint = Color.White,
            )
        }
    }
}
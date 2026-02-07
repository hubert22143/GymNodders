package com.hubert.gymnodders.uiScreenOutlooks

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.hubert.gymnodders.logic.Calendar.CalendarViewModel
import com.hubert.gymnodders.logic.DTO.WorkoutStorage
import com.hubert.gymnodders.logic.Navigation.CurrentInstanceViewModel
import com.hubert.gymnodders.logic.Navigation.NavigationType
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModel
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModelFactory
import com.hubert.gymnodders.ui.theme.AppColors
import com.hubert.gymnodders.ui.theme.Dimens
import com.hubert.gymnodders.uiScreenOutlooks.addExerciseMenu.ExerciseMenuInitial
import com.hubert.gymnodders.uiScreenOutlooks.appStartingMenu.MenuLayout
import com.hubert.gymnodders.uiScreenOutlooks.historyMenu.HistoryMenuInitializer
import com.hubert.gymnodders.uiScreenOutlooks.routineMenu.RoutineMenu


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppBaseLayout(viewModel: CurrentInstanceViewModel = CurrentInstanceViewModel()){
    val uiState = viewModel.uiState.collectAsState()
    val showBottomBar by viewModel.isBottomBarVisible.collectAsState()
    val context = LocalContext.current
    val workoutStorage: WorkoutManagerViewModel  = viewModel(
        factory = WorkoutManagerViewModelFactory(
            WorkoutStorage(context)
        )
    )
    val currentCalendarInstance : CalendarViewModel = viewModel()

    Scaffold(bottomBar = {
        if(showBottomBar) {
            BottomMenuLayout(
                uiState.value.selectedType,
                { viewModel.updateCurrentInstance(it) }
            )
        }
    }
    ) {
        innerPadding ->
        when(uiState.value.selectedType){
            NavigationType.HOME -> MenuLayout(modifier = Modifier.background(color = AppColors.homeTopMenu).padding(innerPadding), currentNavModel = viewModel, calendar = currentCalendarInstance )
            NavigationType.HISTORY -> HistoryMenuInitializer(modifier = Modifier.background(AppColors.globalLightBlue).padding(innerPadding), workoutList = workoutStorage, calendar = currentCalendarInstance)
            NavigationType.WORKOUTS -> ExerciseMenuInitial(modifier = Modifier.background(color = AppColors.globalLightBlue).padding(innerPadding))
            NavigationType.ROUTINE ->
                RoutineMenu(modifier = Modifier.background(color = AppColors.globalLightBlue).padding(innerPadding),
                    currentNavModel = viewModel,
                    workoutStorage = workoutStorage)
        }
    }
}


@Composable
fun BottomMenuLayout(selectedType: NavigationType,
                     onTypeChange: (NavigationType) -> Unit){
    HorizontalDivider(thickness = Dimens.dividerThin, color = AppColors.neutral600)
    Row(modifier = Modifier
        .fillMaxWidth()
        .background(AppColors.background)
        .navigationBarsPadding(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically){
        val navigationList = NavigationType.entries.toTypedArray()
        navigationList.forEach{
            val isSelected = it.title == selectedType.title
            Column(modifier = Modifier
                .padding(horizontal = Dimens.spaceMd, vertical = Dimens.spaceSm)
                .clickable{ onTypeChange(it) },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Dimens.spaceXs)) {
                Icon(
                    painter = painterResource(it.iconResId),
                    contentDescription = it.name,
                    modifier = Modifier.size(Dimens.iconMd),
                    tint = if (isSelected) AppColors.primary else AppColors.unselected
                )
                Text(
                    text = it.title,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isSelected) AppColors.primary else AppColors.unselected
                )
            }
        }
    }
}
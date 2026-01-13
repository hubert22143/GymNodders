package com.hubert.gymnodders.uiScreenOutlooks.historyMenu

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hubert.gymnodders.logic.Calendar.CalendarViewModel
import com.hubert.gymnodders.logic.WorkoutManager.WorkoutManagerViewModel



@Composable
fun HistoryMenuInitializer(modifier: Modifier,workoutList: WorkoutManagerViewModel, calendar: CalendarViewModel){
    val currentWorkoutList by workoutList.uiState.collectAsState()
    val currentYearCalendar by calendar.calendarState.collectAsState()

    val currentMonth = currentYearCalendar.year.months.find { it.monthValue == currentYearCalendar.year.currentMonth }


    Box(modifier = modifier.fillMaxSize()){
        Column(){
            Text("Current Year: ${currentYearCalendar.year.year}")
            Text("Current Month: ${currentMonth?.name}")
            Text("Current Day: ${currentYearCalendar.currentDay}")
        }
    }
}















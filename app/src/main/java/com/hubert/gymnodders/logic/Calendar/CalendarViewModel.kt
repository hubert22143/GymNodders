package com.hubert.gymnodders.logic.Calendar

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters.previousOrSame
import java.util.Locale

class CalendarViewModel : ViewModel() {
    private val _calendarState = MutableStateFlow(CalendarModel(
        currentDay = LocalDate.now().dayOfMonth,
        currentAbbreviatedDay = LocalDate.now().dayOfWeek.getDisplayName(TextStyle.SHORT,Locale.getDefault()),
        currentWeek = listOf(),
        currentAbbreviatedWeek = listOf())
    )
    val calendarState: StateFlow<CalendarModel> = _calendarState.asStateFlow()

    init{
        getCurrentWeekData()
    }
    private fun getCurrentWeekData(){
        val today = LocalDate.now()
        val startOfWeek = today.with(previousOrSame(DayOfWeek.MONDAY))
        val daysList = (0..6).map{ i ->
            startOfWeek.plusDays(i.toLong()).dayOfMonth
        }
        val namesList = (0..6).map{i ->
            startOfWeek.plusDays((i.toLong())).dayOfWeek.getDisplayName(TextStyle.SHORT,Locale.getDefault())
        }
        _calendarState.value = _calendarState.value.copy(
            currentWeek = daysList,
            currentAbbreviatedWeek = namesList
        )
    }
}
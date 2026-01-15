package com.hubert.gymnodders.logic.Calendar

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.Month
import java.time.Year.isLeap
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
        getCurrentYearData()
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
    private fun getCurrentYearData(){
        val today = LocalDate.now()
        val currentYear = today.year
        val isLeap = isLeap(currentYear.toLong())
        fun buildYearInfo() : YearInfo {
            val monthList = Month.entries.map { month ->
                val daysInMonth = month.length(isLeap)

                val dayList = (1..daysInMonth).map {
                    val date = LocalDate.of(currentYear,month,it)
                    DayInfo(
                        dayName = date.dayOfWeek.getDisplayName(TextStyle.SHORT,Locale.getDefault()),
                        dayNumber = it
                    )
                }
                MonthInfo(
                    name = month.getDisplayName(TextStyle.SHORT, Locale.getDefault()),
                    dayList = dayList,
                    daysCount = daysInMonth,
                    monthValue = month.value
                )
            }
            return YearInfo(
                year = currentYear,
                currentMonth = today.monthValue,
                months = monthList
            )
        }
        val currentBuiltYear = buildYearInfo()
        if(_calendarState.value.yearHistory.any{it.year == currentBuiltYear.year}){
            return;
        }else{
            _calendarState.update {
                it.copy(
                    yearHistory = it.yearHistory + currentBuiltYear
                )
            }
        }

        _calendarState.update {
            it.copy(
                year = buildYearInfo(),
            )
        }
    }
}
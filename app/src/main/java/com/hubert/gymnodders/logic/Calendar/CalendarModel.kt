package com.hubert.gymnodders.logic.Calendar

import java.time.Month


data class YearInfo(
    val year: Int = 0,
    val currentMonth: Int = 0,
    val months: List<MonthInfo> = emptyList()
)

data class MonthInfo(
    val name: String = "",
    val dayList: List<DayInfo> = emptyList(),
    val daysCount: Int = 0,
    val monthValue: Int = 0
)
data class DayInfo(
    val dayName: String = "",
    val dayNumber: Int = 0
)

data class CalendarModel(
    val currentDay: Int,
    val currentAbbreviatedDay: String,
    val currentWeek: List<Int>,
    val currentAbbreviatedWeek: List<String>,

    val year: YearInfo = YearInfo(),
    val yearHistory: List<YearInfo> = emptyList()
)
package com.hubert.gymnodders.logic.Calendar

data class CalendarModel(
    val currentDay: Int,
    val currentAbbreviatedDay: String,
    val currentWeek: List<Int>,
    val currentAbbreviatedWeek: List<String>
)
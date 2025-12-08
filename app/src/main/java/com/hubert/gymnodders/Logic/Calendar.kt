package com.hubert.gymnodders.Logic

import android.R
import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.TextStyle
import java.time.temporal.TemporalAdjusters.nextOrSame
import java.time.temporal.TemporalAdjusters.previousOrSame
import java.util.Locale

class Calendar {
    @RequiresApi(Build.VERSION_CODES.O)
    fun getDaysInCurrentMonth(yearMonth: YearMonth = YearMonth.now()): List<LocalDate>{
        val daysInMonth = yearMonth.lengthOfMonth()
        return (1..daysInMonth).map { day ->
            yearMonth.atDay(day)
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun getAbbreviatedDayName(date: LocalDate) : String {
        val currentDay = date.dayOfWeek
        val shortName = currentDay.getDisplayName(TextStyle.SHORT, Locale.getDefault())
        return shortName
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun getDaysInCurrentWeek() : List<LocalDate>{
        val currentDate = LocalDate.now()

        val startOfWeek = currentDate.with(previousOrSame(DayOfWeek.MONDAY))
        val endOfWeek = currentDate.with(nextOrSame(DayOfWeek.SUNDAY))

        val weekDays = mutableListOf<LocalDate>()
        var date = startOfWeek

        while(date <= endOfWeek){
            weekDays.add(date)
            date = date.plusDays(1)
        }
        return weekDays
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentDay() : String{
        val currentDate = LocalDate.now()
        return getAbbreviatedDayName(currentDate)
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentDayOfMonth() : Int{
        val currentDate = LocalDate.now()
        return currentDate.dayOfMonth
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun currentWeekDays() : List<String>{
        return getDaysInCurrentWeek().map { date ->
            getAbbreviatedDayName(date)
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun getCurrentWeekDaysOfMonth() : List<Int>{
        return getDaysInCurrentWeek().map{ date ->
            date.dayOfMonth

        }
    }


}
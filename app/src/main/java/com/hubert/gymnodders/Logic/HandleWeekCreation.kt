package com.hubert.gymnodders.Logic
import androidx.compose.runtime.mutableStateListOf

class HandleWeekCreation {
    val weekOfDays = listOf<String>("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    var selectedDays = mutableStateListOf<String>()

    fun toggleDay(day: String){
        if(selectedDays.contains(day)){
            selectedDays.remove(day)
        } else {
            selectedDays.add(day)
        }
    }
    fun returnActiveDays() : String {
        var activeDays = ""
        selectedDays.forEach { activeDay ->
            activeDays += "$activeDay "
        }
        return activeDays
    }


}
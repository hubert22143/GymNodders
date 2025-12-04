package com.example.gymnodders.Logic
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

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
    fun returnActiveDays() : MutableList<String>{
        val activeDays = mutableListOf<String>()
        selectedDays.forEach { activeDay->
            activeDays.add(activeDay)
        }
        return activeDays
    }


}
package com.hubert.gymnodders.logic
import androidx.compose.runtime.mutableStateListOf

class HandleWeekCreation(initialSelectedDays: List<String> = emptyList()){
    val weekOfDays = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    var selectedDays = mutableStateListOf<String>().apply{ addAll(initialSelectedDays)}
    fun toDTOHandleWeekCreation() : HandleWeekCreationDTO{
        val newWeek = HandleWeekCreationDTO(
            selectedDays = selectedDays
        )
        return newWeek
    }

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
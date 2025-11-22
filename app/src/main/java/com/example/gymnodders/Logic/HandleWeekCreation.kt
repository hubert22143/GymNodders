package com.example.gymnodders.Logic
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf

class HandleWeekCreation {
    val weekOfDays: Set<String> = setOf("Mon","Tue","Wed","Thu","Fri","Sat","Sun")
    private val _selectedDays = mutableStateOf<Set<String>>(setOf())
    val selectedDays: State<Set<String>> = _selectedDays
    fun toggleDay(day: String){
        if(_selectedDays.value.contains(day)){
            _selectedDays.value = _selectedDays.value - day
        }else{
            _selectedDays.value = _selectedDays.value + day
        }
    }

    fun showSelectedDays(): Set<String>{
        return _selectedDays.value
    }
}


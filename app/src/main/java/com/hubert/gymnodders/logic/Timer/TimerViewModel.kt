package com.hubert.gymnodders.logic.Timer

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class Timer{
    private val _uiState = MutableStateFlow(TimerModel())
    val uiState = _uiState.asStateFlow()
    suspend fun startTimer(){
        while(true){
            delay(1000)
            _uiState.update {
                var sec = it.seconds + 1
                var min = it.minutes
                var hr = it.hours
                if(sec == 60) {sec = 0;min++}
                if(min == 60){min = 0;hr++}
                it.copy(
                    seconds = sec,
                    minutes = min,
                    hours = hr,
                    totalTime = String.format("%d:%02d:%02d",hr,min,sec)
                )
            }
        }
    }
    fun resetTimer(){
        _uiState.update {
            it.copy(
                seconds = 0,
                minutes = 0,
                hours = 0,
                totalTime = "0:00"
            )
        }
    }
}
package com.hubert.gymnodders.logic.SetExercise

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import java.util.UUID

data class SetExercise(
    val id: Int = 1,
    var set: Int = 1,
    var weightInput: String = "",
    var repetitionsInput: String = ""
)
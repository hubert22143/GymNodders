package com.hubert.gymnodders.logic.SetExercise

import java.util.UUID

data class SetExercise(
    val id: String = UUID.randomUUID().toString(),
    val weightInput: String = "",
    val repetitionsInput: String = ""
)
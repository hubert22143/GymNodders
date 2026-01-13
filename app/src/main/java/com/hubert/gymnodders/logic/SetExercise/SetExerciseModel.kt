package com.hubert.gymnodders.logic.SetExercise

import java.util.UUID

data class SetExercise(
    val id: String = UUID.randomUUID().toString(),
    val weight: String = "0",
    val repetitions: String = "0",
    val isCompleted: Boolean = false
)
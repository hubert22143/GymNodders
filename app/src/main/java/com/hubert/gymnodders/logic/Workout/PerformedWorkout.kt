package com.hubert.gymnodders.logic.Workout

import com.hubert.gymnodders.logic.Template.Template
import java.util.UUID


data class PerformedWorkout(
    val sessionId: String = UUID.randomUUID().toString(),
    val date: Long = System.currentTimeMillis(),
    val template: Template = Template(),
    val workoutDuration: String = ""
)
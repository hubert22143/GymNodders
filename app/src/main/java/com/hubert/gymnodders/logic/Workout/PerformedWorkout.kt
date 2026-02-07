package com.hubert.gymnodders.logic.Workout

import com.hubert.gymnodders.logic.Template.Template
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.UUID


data class PerformedWorkout(
    val sessionId: String = UUID.randomUUID().toString(),
    val date: Long = System.currentTimeMillis(),
    val template: Template = Template(),
    val workoutDuration: String = ""
){
    fun formatDate(date: Long) : String {
        return Instant.ofEpochMilli(date).atZone(ZoneId.systemDefault()).format(DateTimeFormatter.ofPattern("dd MMM yyyy"))
    }
}
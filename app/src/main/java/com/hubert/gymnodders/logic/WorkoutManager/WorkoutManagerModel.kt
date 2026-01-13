package com.hubert.gymnodders.logic.WorkoutManager

import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Workout.PerformedWorkout

data class WorkoutManagerModel(
    val finishedWorkouts: List<PerformedWorkout> = emptyList(),
    val latestPerformedWorkout: PerformedWorkout = PerformedWorkout()
)
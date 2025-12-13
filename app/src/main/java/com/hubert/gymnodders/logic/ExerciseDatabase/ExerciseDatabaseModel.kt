package com.hubert.gymnodders.logic.ExerciseDatabase

import com.hubert.gymnodders.logic.ExercisesDefinitionDatabase.ExerciseDefinition

data class ExerciseDatabaseModel(
    val exercisesList: List<ExerciseDefinition> = emptyList()
)
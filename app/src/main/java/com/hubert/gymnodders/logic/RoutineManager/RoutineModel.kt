package com.hubert.gymnodders.logic.RoutineManager

import com.hubert.gymnodders.logic.Template.Template
import java.util.UUID

data class RoutineModel(
    val routineName: String = "",
    val routineId: String = UUID.randomUUID().toString(),
    val routineTemplates: List<Template> = emptyList()
)
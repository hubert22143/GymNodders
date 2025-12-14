package com.hubert.gymnodders.logic.Muscles

import java.util.UUID

data class Muscle(
    val id: String = UUID.randomUUID().toString(),
    val name: String = "",
    val isPrimary: Boolean = true
)
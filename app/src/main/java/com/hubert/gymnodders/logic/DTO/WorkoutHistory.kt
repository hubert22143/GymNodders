package com.hubert.gymnodders.logic.DTO

import android.content.Context
import com.hubert.gymnodders.logic.Template.Template
import com.hubert.gymnodders.logic.Workout.PerformedWorkout
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class WorkoutError(message: String) : Exception(message)

class WorkoutStorage(private val context: Context){
    private val fileName = "finishedWorkouts.json"
    private val json = Json{
        prettyPrint = true
        ignoreUnknownKeys = true
    }
        fun saveTemplates(templates: List<PerformedWorkout>){
            try{
                val dtos = templates.map { it.toDto() }
                val jsonString = json.encodeToString(dtos)
                val file = File(context.filesDir,fileName)
                file.writeText(jsonString)
            }catch (e: Exception){
                throw WorkoutError("Unable to save template, meet problem $e",)
            }
        }
        fun loadTemplates() : List<PerformedWorkout>{
            val file = File(context.filesDir,fileName)
            if(!file.exists()) return emptyList()
            try{
                val fileContent = file.readText()
                if (fileContent.isBlank()) return emptyList()
                val dtos = json.decodeFromString<List<PerformedWorkoutDto>>(fileContent)
                return dtos.map { it.toDomain() }
            }catch (e: Exception){
                throw WorkoutError("Failed to load the templates, $e")
            }
        }
    }
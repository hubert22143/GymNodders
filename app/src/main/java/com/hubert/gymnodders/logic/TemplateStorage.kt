package com.hubert.gymnodders.logic

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class TemplateError(message: String) : Exception(message)


class TemplateStorage(private val context: Context){
    private val fileName = "user_template.json"

    fun saveTemplate(templates: List<Template> ){
        val json = Json.encodeToString(templates)
        context.openFileOutput(fileName,Context.MODE_PRIVATE).use{output ->
            output.write(json.toByteArray())
        }

    }
    fun loadTemplate() : SnapshotStateList<Template> {
        val file = File(context.filesDir, fileName)
        if(!file.exists()) return mutableStateListOf()

        return try{
            val json = context.openFileInput(fileName).bufferedReader().readText()
            val standardList = Json.decodeFromString<List<Template>>(json)
            standardList.map{ template ->
            }.toMutableStateList()
        }catch(e: Exception){
            throw TemplateError("Error loading template: ${e.message}")
        }

    }
    }
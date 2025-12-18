package com.hubert.gymnodders.logic.DTO

import android.content.Context
import com.hubert.gymnodders.logic.Template.Template
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class TemplateError(message: String) : Exception(message)


class TemplateStorage(private val context: Context){
    private val fileName = "templates.json"
    private val json = Json {
        prettyPrint = true
        ignoreUnknownKeys = true
    }
    fun saveTemplates(templates: List<Template>){
        try {
            val dtos = templates.map { it.toDto() }
            val jsonString = json.encodeToString(dtos)
            val file = File(context.filesDir,fileName)
            file.writeText(jsonString)
        }catch(e: Exception){
            throw TemplateError("Failed to store the data : ${e.message}")
        }
    }
    fun loadTemplates() : List<Template>{
        val file = File(context.filesDir,fileName)
        if(!file.exists()) return emptyList()
        try{
            val fileContent = file.readText()
            if(fileContent.isBlank()) return emptyList()
            val dtos: List<TemplateDto> = json.decodeFromString(fileContent)
            return dtos.map { it.toDomain() }
        } catch(e: Exception) {
            throw TemplateError("Failed to load the data : ${e.message}")
        }
    }
}
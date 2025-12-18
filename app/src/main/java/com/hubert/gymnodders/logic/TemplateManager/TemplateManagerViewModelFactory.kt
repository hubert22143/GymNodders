package com.hubert.gymnodders.logic.TemplateManager

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.hubert.gymnodders.logic.DTO.TemplateStorage

class TemplateManagerViewModelFactory(private val storage: TemplateStorage) : ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if(modelClass.isAssignableFrom(TemplateManagerViewModel::class.java)){
            @Suppress("UNCHECKED_CAST")
            return TemplateManagerViewModel(storage) as T
        }
        throw IllegalArgumentException("Unknown viewmodel class")
    }
}
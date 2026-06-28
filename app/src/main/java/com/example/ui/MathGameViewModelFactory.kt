package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.data.MathDatabase

class MathGameViewModelFactory(private val db: MathDatabase) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MathGameViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MathGameViewModel(db) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

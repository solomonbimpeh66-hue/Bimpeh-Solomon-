package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "progress")
data class Progress(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val score: Int,
    val level: Int,
    val lastPlayed: Long
)

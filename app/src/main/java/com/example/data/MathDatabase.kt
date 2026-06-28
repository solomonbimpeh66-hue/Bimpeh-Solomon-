package com.example.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Progress::class], version = 1)
abstract class MathDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao
}

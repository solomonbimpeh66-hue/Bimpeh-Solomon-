package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE userId = :userId")
    fun getProgress(userId: String): Flow<Progress?>

    @Insert
    suspend fun insertProgress(progress: Progress)
}

package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PuzzleDao {
    @Query("SELECT * FROM level_progress ORDER BY levelId ASC")
    fun observeAllProgress(): Flow<List<LevelProgressEntity>>

    @Query("SELECT * FROM level_progress WHERE levelId = :levelId LIMIT 1")
    suspend fun getProgress(levelId: Int): LevelProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProgress(progress: LevelProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllProgress(items: List<LevelProgressEntity>)

    @Query("DELETE FROM level_progress")
    suspend fun clearAllProgress()

    @Query("SELECT * FROM active_sessions ORDER BY updatedAt DESC")
    fun observeAllSessions(): Flow<List<ActiveSessionEntity>>

    @Query("SELECT * FROM active_sessions WHERE levelId = :levelId LIMIT 1")
    suspend fun getSession(levelId: Int): ActiveSessionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSession(session: ActiveSessionEntity)

    @Query("DELETE FROM active_sessions WHERE levelId = :levelId")
    suspend fun deleteSession(levelId: Int)

    @Query("DELETE FROM active_sessions")
    suspend fun clearAllSessions()
}

package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "active_sessions")
data class ActiveSessionEntity(
    @PrimaryKey val levelId: Int,
    val elapsedSeconds: Int = 0,
    val hintsUsed: Int = 0,
    val placedIndicesJson: String = "[]",
    val rotationsJson: String = "{}",
    val trayOrderJson: String = "[]",
    val updatedAt: Long = System.currentTimeMillis()
)

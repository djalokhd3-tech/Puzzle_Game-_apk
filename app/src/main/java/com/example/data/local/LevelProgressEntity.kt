package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "level_progress")
data class LevelProgressEntity(
    @PrimaryKey val levelId: Int,
    val isUnlocked: Boolean = false,
    val bestTimeSeconds: Int? = null,
    val bestStars: Int = 0,
    val completedCount: Int = 0,
    val lastPlayedAt: Long = 0L
)

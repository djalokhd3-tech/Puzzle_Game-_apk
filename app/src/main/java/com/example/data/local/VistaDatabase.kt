package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LevelProgressEntity::class, ActiveSessionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class VistaDatabase : RoomDatabase() {
    abstract fun puzzleDao(): PuzzleDao

    companion object {
        @Volatile
        private var instance: VistaDatabase? = null

        fun getInstance(context: Context): VistaDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    VistaDatabase::class.java,
                    "vista_jigsaw.db"
                ).build().also { instance = it }
            }
        }
    }
}

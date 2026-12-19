package com.example.mybrowser.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // DAOs will be added in Stage 5
    // abstract fun bookmarkDao(): BookmarkDao
    // abstract fun historyDao(): HistoryDao
}
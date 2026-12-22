package com.example.mybrowser.data

import androidx.room.Database
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.RoomDatabase

// Placeholder table so Room has at least one entity in Stage 1.
// It will be replaced by the real bookmark/history tables in Stage 5.
@Entity(tableName = "placeholder")
data class PlaceholderEntity(
    @PrimaryKey val id: Int = 0
)

@Database(entities = [PlaceholderEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // DAOs will be added in Stage 5
    // abstract fun bookmarkDao(): BookmarkDao
    // abstract fun historyDao(): HistoryDao
}

package com.example.mybrowser

import android.app.Application
import androidx.room.Room
import com.example.mybrowser.data.AppDatabase
import com.example.mybrowser.data.SettingsRepository

class BrowserApp : Application() {

    // Database Instance (Singleton)
    val database: AppDatabase by lazy { 
        Room.databaseBuilder(this, AppDatabase::class.java, "browser-db")
            .fallbackToDestructiveMigration() // Safe for personal use, clears on schema change
            .build() 
    }

    // Settings Repository (DataStore)
    val settingsRepository: SettingsRepository by lazy { SettingsRepository(this) }

    override fun onCreate() {
        super.onCreate()
        // Initialize WebView components early (optional but good for cold start)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
            // WebView.setDataDirectorySuffix("private") // If needed for profiles
        }
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= TRIM_MEMORY_UI_HIDDEN) {
            // Optionally clear image memory caches (Coil handles this mostly)
        }
    }
}
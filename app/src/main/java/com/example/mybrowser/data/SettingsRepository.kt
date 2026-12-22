package com.example.mybrowser.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// DataStore must be declared once at the top level of the file.
private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

object SettingsKeys {
    val HOMEPAGE = stringPreferencesKey("homepage")
    val SEARCH_ENGINE = stringPreferencesKey("search_engine")
    val TOOLBAR_POSITION = stringPreferencesKey("toolbar_position") // "bottom" or "top"
    val ACCENT_COLOR = stringPreferencesKey("accent_color")
    val BLUR_INTENSITY = stringPreferencesKey("blur_intensity")
    val THEME_MODE = stringPreferencesKey("theme_mode") // "system", "light", "dark"
    val JAVASCRIPT_ENABLED = stringPreferencesKey("javascript_enabled")
}

class SettingsRepository(private val context: Context) {

    private val dataStore: DataStore<Preferences> = context.settingsDataStore

    val homepage: Flow<String> = dataStore.data.map { it[SettingsKeys.HOMEPAGE] ?: "https://duckduckgo.com" }
    val searchEngine: Flow<String> = dataStore.data.map { it[SettingsKeys.SEARCH_ENGINE] ?: "duckduckgo" }
    val toolbarPosition: Flow<String> = dataStore.data.map { it[SettingsKeys.TOOLBAR_POSITION] ?: "bottom" }
    val accentColor: Flow<String> = dataStore.data.map { it[SettingsKeys.ACCENT_COLOR] ?: "#0066FF" }
    val blurIntensity: Flow<Float> = dataStore.data.map { it[SettingsKeys.BLUR_INTENSITY]?.toFloat() ?: 0.5f }
    val themeMode: Flow<String> = dataStore.data.map { it[SettingsKeys.THEME_MODE] ?: "system" }
    val javascriptEnabled: Flow<Boolean> = dataStore.data.map { it[SettingsKeys.JAVASCRIPT_ENABLED]?.toBoolean() ?: true }

    suspend fun setHomepage(url: String) {
        dataStore.edit { it[SettingsKeys.HOMEPAGE] = url }
    }

    suspend fun setSearchEngine(engine: String) {
        dataStore.edit { it[SettingsKeys.SEARCH_ENGINE] = engine }
    }

    suspend fun setToolbarPosition(pos: String) {
        dataStore.edit { it[SettingsKeys.TOOLBAR_POSITION] = pos }
    }
}

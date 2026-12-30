package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.vistaDataStore: DataStore<Preferences> by preferencesDataStore(name = "vista_prefs")

data class UserPreferences(
    val hapticsEnabled: Boolean = true,
    val soundEnabled: Boolean = true,
    val defaultGhostEnabled: Boolean = false
)

class PreferencesStore(private val context: Context) {
    private object Keys {
        val HAPTICS = booleanPreferencesKey("haptics_enabled")
        val SOUND = booleanPreferencesKey("sound_enabled")
        val DEFAULT_GHOST = booleanPreferencesKey("default_ghost_enabled")
    }

    val preferences: Flow<UserPreferences> = context.vistaDataStore.data.map { prefs ->
        UserPreferences(
            hapticsEnabled = prefs[Keys.HAPTICS] ?: true,
            soundEnabled = prefs[Keys.SOUND] ?: true,
            defaultGhostEnabled = prefs[Keys.DEFAULT_GHOST] ?: false
        )
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        context.vistaDataStore.edit { it[Keys.HAPTICS] = enabled }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        context.vistaDataStore.edit { it[Keys.SOUND] = enabled }
    }

    suspend fun setDefaultGhostEnabled(enabled: Boolean) {
        context.vistaDataStore.edit { it[Keys.DEFAULT_GHOST] = enabled }
    }
}

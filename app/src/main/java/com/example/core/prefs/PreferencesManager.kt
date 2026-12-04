package com.example.core.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.nihongoDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "nihongo_academy_prefs"
)

data class UserSettings(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val dailyGoalMinutes: Int = 15,
    val audioSpeed: Float = 1.0f,
    val soundEffectsEnabled: Boolean = true,
    val remindersEnabled: Boolean = false,
    val lastModule: String = "KANA"
)

class PreferencesManager(private val context: Context) {
    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DAILY_GOAL_MINUTES = intPreferencesKey("daily_goal_minutes")
        val AUDIO_SPEED = floatPreferencesKey("audio_speed")
        val SOUND_EFFECTS = booleanPreferencesKey("sound_effects")
        val REMINDERS_ENABLED = booleanPreferencesKey("reminders_enabled")
        val LAST_MODULE = stringPreferencesKey("last_module")
    }

    val settingsFlow: Flow<UserSettings> = context.nihongoDataStore.data.map { prefs ->
        UserSettings(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            dailyGoalMinutes = prefs[Keys.DAILY_GOAL_MINUTES] ?: 15,
            audioSpeed = prefs[Keys.AUDIO_SPEED] ?: 1.0f,
            soundEffectsEnabled = prefs[Keys.SOUND_EFFECTS] ?: true,
            remindersEnabled = prefs[Keys.REMINDERS_ENABLED] ?: false,
            lastModule = prefs[Keys.LAST_MODULE] ?: "KANA"
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.nihongoDataStore.edit { it[Keys.LANGUAGE] = language.code }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.nihongoDataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setDailyGoalMinutes(minutes: Int) {
        context.nihongoDataStore.edit { it[Keys.DAILY_GOAL_MINUTES] = minutes.coerceIn(5, 120) }
    }

    suspend fun setAudioSpeed(speed: Float) {
        context.nihongoDataStore.edit { it[Keys.AUDIO_SPEED] = speed.coerceIn(0.5f, 1.5f) }
    }

    suspend fun setSoundEffectsEnabled(enabled: Boolean) {
        context.nihongoDataStore.edit { it[Keys.SOUND_EFFECTS] = enabled }
    }

    suspend fun setRemindersEnabled(enabled: Boolean) {
        context.nihongoDataStore.edit { it[Keys.REMINDERS_ENABLED] = enabled }
    }

    suspend fun setLastModule(module: String) {
        context.nihongoDataStore.edit { it[Keys.LAST_MODULE] = module }
    }
}

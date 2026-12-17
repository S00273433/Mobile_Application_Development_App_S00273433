package com.example.mobile_application_development_app_s00273433.data.settings

import android.content.Context
import androidx.core.content.edit
import androidx.room.Update
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.updateAndGet

enum class ThemeMode{ SYSTEM, LIGHT, DARK} //don't think I need system, not sure if dynamiccolor is supported in this api version

data class Settings (
    val musicVolume: Float = 0.7f,
    val sfxVolume: Float = 1f,
    val tiltEnabled: Boolean = true,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
)

class SettingsClass(context: Context)
{
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val _settings = MutableStateFlow(load())
    val settings: StateFlow<Settings> = _settings.asStateFlow()

    fun setMusicVolume(value: Float) = Update {it.copy(musicVolume = value.coerceIn(0f, 1f))}
    fun setSFXVolume(value: Float) = Update{ it.copy(sfxVolume = value.coerceIn(0f, 1f))}
    fun setTiltEnabled(value: Boolean) = Update { it.copy(tiltEnabled = value) }
    fun setThemeMode(value: ThemeMode) = Update { it.copy(themeMode = value) }

    //update here changes the UI and updates it in the background with apply() function
    private fun Update(change: (Settings) -> Settings){
        val sets = _settings.updateAndGet(change)
        prefs.edit{
            putFloat(KEY_MUSIC, sets.musicVolume)
            putFloat(KEY_SFX, sets.sfxVolume)
            putBoolean(KEY_TILT, sets.tiltEnabled)
            putString(KEY_THEME, sets.themeMode.name)
        }
    }

    //loads the base settings on start
    private fun load() = Settings(
        musicVolume = prefs.getFloat(KEY_MUSIC, 0.7f),
        sfxVolume = prefs.getFloat(KEY_SFX, 1f),
        tiltEnabled = prefs.getBoolean(KEY_TILT, true),
        themeMode = runCatching { ThemeMode.valueOf(prefs.getString(KEY_THEME, null)!!) }
            .getOrDefault(ThemeMode.SYSTEM),
    )

    private companion object{
        const val KEY_MUSIC = "music_volume"
        const val KEY_SFX = "sfx_volume"
        const val KEY_TILT = "tilt_enabled"
        const val KEY_THEME = "theme_mode"
    }
}
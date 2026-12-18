package com.example.mobile_application_development_app_s00273433.data.settings

import android.content.Context
import androidx.core.content.edit
import androidx.room.Update
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.updateAndGet

enum class themeMode{ SYSTEM, LIGHT, DARK} //don't think I need system, not sure if dynamiccolor is supported in this api version

data class Settings (
    val musicVolume: Float = 0.7f,
    val sfxVolume: Float = 1f,
    val tiltEnabled: Boolean = true,
    val themeMode: com.example.mobile_application_development_app_s00273433.data.settings.themeMode = com.example.mobile_application_development_app_s00273433.data.settings.themeMode.SYSTEM,
)

class SettingsClass(context: Context)
{
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val _settings = MutableStateFlow(load())
    val settings: StateFlow<com.example.mobile_application_development_app_s00273433.data.settings.Settings> = _settings.asStateFlow()

    fun setMusicVolume(value: Float) = Update {it.copy(musicVolume = value.coerceIn(0f, 1f))}
    fun setSFXVolume(value: Float) = Update{ it.copy(sfxVolume = value.coerceIn(0f, 1f))}
    fun setTiltEnabled(value: Boolean) = Update { it.copy(tiltEnabled = value) }
    fun setThemeMode(value: com.example.mobile_application_development_app_s00273433.data.settings.themeMode) = Update { it.copy(themeMode = value) }

    //update here changes the UI and updates it in the background with apply() function
    private fun Update(change: (com.example.mobile_application_development_app_s00273433.data.settings.Settings) -> com.example.mobile_application_development_app_s00273433.data.settings.Settings){
        val sets = _settings.updateAndGet(change)
        prefs.edit{
            putFloat(com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_MUSIC, sets.musicVolume)
            putFloat(com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_SFX, sets.sfxVolume)
            putBoolean(com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_TILT, sets.tiltEnabled)
            putString(com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_THEME, sets.themeMode.name)
        }
    }

    //loads the base settings on start
    private fun load() =
        com.example.mobile_application_development_app_s00273433.data.settings.Settings(
            musicVolume = prefs.getFloat(
                com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_MUSIC,
                0.7f
            ),
            sfxVolume = prefs.getFloat(
                com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_SFX,
                1f
            ),
            tiltEnabled = prefs.getBoolean(
                com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_TILT,
                true
            ),
            themeMode = runCatching {
                com.example.mobile_application_development_app_s00273433.data.settings.themeMode.valueOf(
                    prefs.getString(
                        com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_THEME,
                        null
                    )!!
                )
            }
                .getOrDefault(com.example.mobile_application_development_app_s00273433.data.settings.themeMode.SYSTEM),
        )

    private companion object{
        const val KEY_MUSIC = "music_volume"
        const val KEY_SFX = "sfx_volume"
        const val KEY_TILT = "tilt_enabled"
        const val KEY_THEME = "theme_mode"
    }
}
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
    val themeMode: com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode = _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode.SYSTEM,
)

class SettingsClass(context: Context)
{
    private val prefs = context.getSharedPreferences("settings", Context.MODE_PRIVATE)
    private val _settings = MutableStateFlow(load())
    val settings: StateFlow<com.example.mobile_application_development_app_s00273433.data.settings.Settings> = _settings.asStateFlow()

    fun setMusicVolume(value: Float) = Update {it.copy(musicVolume = value.coerceIn(0f, 1f))}
    fun setSFXVolume(value: Float) = Update{ it.copy(sfxVolume = value.coerceIn(0f, 1f))}
    fun setTiltEnabled(value: Boolean) = Update { it.copy(tiltEnabled = value) }
    fun setThemeMode(value: com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode) = Update { it.copy(themeMode = value) }

    //update here changes the UI and updates it in the background with apply() function
    private fun Update(change: (com.example.mobile_application_development_app_s00273433.data.settings.Settings) -> com.example.mobile_application_development_app_s00273433.data.settings.Settings){
        val sets = _settings.updateAndGet(change)
        prefs.edit{
            putFloat(_root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_MUSIC, sets.musicVolume)
            putFloat(_root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_SFX, sets.sfxVolume)
            putBoolean(_root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_TILT, sets.tiltEnabled)
            putString(_root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_THEME, sets.themeMode.name)
        }
    }

    //loads the base settings on start
    private fun load() =
        _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.Settings(
            musicVolume = prefs.getFloat(
                _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_MUSIC,
                0.7f
            ),
            sfxVolume = prefs.getFloat(
                _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_SFX,
                1f
            ),
            tiltEnabled = prefs.getBoolean(
                _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_TILT,
                true
            ),
            themeMode = runCatching {
                _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode.valueOf(
                    prefs.getString(
                        _root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass.Companion.KEY_THEME,
                        null
                    )!!
                )
            }
                .getOrDefault(_root_ide_package_.com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode.SYSTEM),
        )

    private companion object{
        const val KEY_MUSIC = "music_volume"
        const val KEY_SFX = "sfx_volume"
        const val KEY_TILT = "tilt_enabled"
        const val KEY_THEME = "theme_mode"
    }
}
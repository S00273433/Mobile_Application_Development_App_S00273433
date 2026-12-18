package com.example.mobile_application_development_app_s00273433.ui.options

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo
import com.example.mobile_application_development_app_s00273433.data.photos.CleanupReport
import com.example.mobile_application_development_app_s00273433.data.settings.Settings
import com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass
import com.example.mobile_application_development_app_s00273433.data.settings.themeMode
import com.example.mobile_application_development_app_s00273433.work.CleanupLog
import com.example.mobile_application_development_app_s00273433.work.CleanupScheduler
import com.example.mobile_application_development_app_s00273433.work.PhotoCleanupWorker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class SensorReadings(val tilt: Float? = null, val lux: Float? = null)

data class OptionsUIState(
    val settings: Settings = Settings(),
    val tiltAvailable: Boolean = true,
    val lightSensorAvailable: Boolean = true,
    val readings: SensorReadings = SensorReadings(),
    val cleanupStatus: String = "Not run yet",
    val lastCleanup: CleanupReport? = null,
)

class OptionsViewModel(
    private val settingsClass: SettingsClass,
    private val cleanupScheduler: CleanupScheduler,
    cleanupLog: CleanupLog,
    private val tiltAvailable: Boolean,
    private val lightSensorAvailable: Boolean,
    private val playSample: () -> Unit,
) : ViewModel() {
    private val readings = MutableStateFlow(SensorReadings())

    val uiState: StateFlow<OptionsUiState> = combine(
        settingsClass.settings,
        readings,
        cleanupScheduler.oneOffStatus,
        cleanupLog.lastReport,
    ) { settings, live, work, last ->
        OptionsUiState(settings, tiltAvailable, lightSensorAvailable, live, last)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = OptionsUiState(
            settings = settingsClass.settings.value,
            tiltAvailable = tiltAvailable,
            lightSensorAvailable = lightSensorAvailable,
        ),
    )

    //UI events
    fun onMusicVolume(value: Float) = settingsClass.setMusicVolume(value)
    fun onSfxVolume(value: Float) = settingsClass.setSFXVolume(value)
    fun onTiltEnabled(value: Boolean) = settingsClass.setTiltEnabled(value)
    fun onThemeMode(value: themeMode) = settingsClass.setThemeMode(value)
    fun onTiltReading(value: Float) = readings.update { it.copy(tilt = value) }
    fun onLightReading(value: Float) = readings.update { it.copy(lux = value) }
    fun onPreviewSfx() = playSample()
    fun onRunCleanup() = cleanupScheduler.runNow()

}
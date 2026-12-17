package com.example.mobile_application_development_app_s00273433

import android.content.Context
import android.hardware.Sensor
import com.example.mobile_application_development_app_s00273433.audio.SoundManager
import com.example.mobile_application_development_app_s00273433.data.photos.PhotoStorage
import com.example.mobile_application_development_app_s00273433.data.scores.AppDatabase
import com.example.mobile_application_development_app_s00273433.data.scores.HighScoreRepository
import com.example.mobile_application_development_app_s00273433.data.scores.RoomHighScoreRepository
import com.example.mobile_application_development_app_s00273433.data.settings.SettingsRepository
import com.example.mobile_application_development_app_s00273433.sensors.hasSensor
import com.example.mobile_application_development_app_s00273433.work.CleanupLog
import com.example.mobile_application_development_app_s00273433.work.CleanupScheduler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import java.io.File

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    /** For app-wide work that should outlive any one screen. */
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    val settingsRepository = SettingsRepository(appContext)
    val photoStorage = PhotoStorage(File(appContext.filesDir, "photos"))
    val highScoreRepository: HighScoreRepository =
        RoomHighScoreRepository(AppDatabase.get(appContext).highScoreDao(), photoStorage)
    val sound = SoundManager(appContext)
    val cleanupScheduler = CleanupScheduler(appContext)
    val cleanupLog = CleanupLog(appContext)

    val tiltAvailable = hasSensor(appContext, Sensor.TYPE_ACCELEROMETER)
    val lightSensorAvailable = hasSensor(appContext, Sensor.TYPE_LIGHT)

    init {
        // The sound manager follows the saved volumes, whichever screen changes them.
        applicationScope.launch {
            settingsRepository.settings.collect {
                sound.musicVolume = it.musicVolume
                sound.sfxVolume = it.sfxVolume
            }
        }
    }
}
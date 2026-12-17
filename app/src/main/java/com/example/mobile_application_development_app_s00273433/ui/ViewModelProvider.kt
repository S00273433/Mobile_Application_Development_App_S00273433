package com.example.mobile_application_development_app_s00273433.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mobile_application_development_app_s00273433.SantaApplication
import com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass
import com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode
import com.example.mobile_application_development_app_s00273433.game.GameEngine.GameEvent
import com.example.mobile_application_development_app_s00273433.ui.camera.CameraViewModel
import com.example.mobile_application_development_app_s00273433.ui.game.GameViewModel
import com.example.mobile_application_development_app_s00273433.ui.gameover.GameOverViewModel
import com.example.mobile_application_development_app_s00273433.ui.options.OptionsViewModel
import com.example.mobile_application_development_app_s00273433.ui.scores.HighScoresViewModel
import com.example.mobile_application_development_app_s00273433.ui.scores.ScoreDetailViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

object ViewModelProvider {
        val Factory = viewModelFactory {
            initializer { MainViewModel(SantaApplication().container.settingsRepository) }
            initializer {
                val c = SantaApplication().container
                OptionsViewModel(
                    c.settingsRepository, c.cleanupScheduler, c.cleanupLog, c.tiltAvailable,
                    c.lightSensorAvailable,
                    playSample = { c.sound.play(GameEvent.DELIVER) },
                )
            }
            initializer {
                val c = SantaApplication().container
                GameViewModel(c.highScoreRepository, c.settingsRepository, c.sound::play, c.tiltAvailable,
                    c.lightSensorAvailable)
            }
            initializer { GameOverViewModel(createSavedStateHandle(),
                SantaApplication().container.highScoreRepository) }
            initializer { HighScoresViewModel(createSavedStateHandle(),
                SantaApplication().container.highScoreRepository) }
            initializer { ScoreDetailViewModel(createSavedStateHandle(),
                SantaApplication().container.highScoreRepository) }
            initializer {
                val c = SantaApplication().container
                CameraViewModel(createSavedStateHandle(), c.highScoreRepository, c.photoStorage)
            }
        }
    }

    fun CreationExtras.santaApp(): SantaApplication = this[APPLICATION_KEY] as SantaApplication

    class MainViewModel(settings: SettingsClass) : ViewModel() {
        val themeMode: StateFlow<ThemeMode> = settings.settings
            .map { it.themeMode }
            .stateIn(viewModelScope, SharingStarted.Eagerly, settings.settings.value.themeMode)

}
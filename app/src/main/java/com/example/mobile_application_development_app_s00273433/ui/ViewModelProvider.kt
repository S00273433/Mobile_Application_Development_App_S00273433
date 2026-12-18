package com.example.mobile_application_development_app_s00273433.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.mobile_application_development_app_s00273433.SleighRunApplication
import com.example.mobile_application_development_app_s00273433.data.settings.SettingsClass
import com.example.mobile_application_development_app_s00273433.data.settings.themeMode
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
            initializer { MainViewModel(SleighRunApplication().container.settingsRepository) }
            /*initializer {
                val c = SleighRunApplication().container
                OptionsViewModel(
                    c.settingsRepository, c.cleanupScheduler, c.cleanupLog, c.tiltAvailable,
                    c.lightSensorAvailable,
                    playSample = { c.sound.play(GameEvent.DELIVER) },
                )
            }
            initializer {
                val c = SleighRunApplication().container
                GameViewModel(c.highScoreRepository, c.settingsRepository, c.sound::play, c.tiltAvailable,
                    c.lightSensorAvailable)
            }
            initializer { GameOverViewModel(createSavedStateHandle(),
                SleighRunApplication().container.highScoreRepository) }
            initializer { HighScoresViewModel(createSavedStateHandle(),
                SleighRunApplication().container.highScoreRepository) }
            initializer { ScoreDetailViewModel(createSavedStateHandle(),
                SleighRunApplication().container.highScoreRepository) }
            initializer {
                val c = SleighRunApplication().container
                CameraViewModel(createSavedStateHandle(), c.highScoreRepository, c.photoStorage)
            }*/
        }
    }

    fun CreationExtras.santaApp(): SleighRunApplication = this[APPLICATION_KEY] as SleighRunApplication

    class MainViewModel(settings: SettingsClass) : ViewModel() {
        val themeMode: StateFlow<themeMode> = settings.settings
            .map { it.themeMode }
            .stateIn(viewModelScope, SharingStarted.Eagerly, settings.settings.value.themeMode)

}
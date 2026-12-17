package com.example.mobile_application_development_app_s00273433.navigation

import kotlinx.serialization.Serializable

class Routes {
    @Serializable object MainMenuRoute
    // start destination
    @Serializable object OptionsRoute
    @Serializable object GameplayRoute
    @Serializable data class GameOverRoute(val scoreId: Long)
    @Serializable object HighScoresRoute
    @Serializable data class ScoreDetailRoute(val scoreId: Long)
    @Serializable data class CameraRoute(val scoreId: Long)
}
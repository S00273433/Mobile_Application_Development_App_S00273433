package com.example.mobile_application_development_app_s00273433.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavHostController
import androidx.navigation.NavOptionsBuilder
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mobile_application_development_app_s00273433.ui.camera.CameraScreen
import com.example.mobile_application_development_app_s00273433.ui.game.GameScreen
import com.example.mobile_application_development_app_s00273433.ui.gameover.GameOverScreen
import com.example.mobile_application_development_app_s00273433.ui.menu.MainMenuScreen
import com.example.mobile_application_development_app_s00273433.ui.options.OptionsScreen
import com.example.mobile_application_development_app_s00273433.ui.scores.HighScoresScreen
import com.example.mobile_application_development_app_s00273433.ui.scores.ScoreDetailScreen

@Composable
fun GameNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = MainMenuRoute) {
        composable<MainMenuRoute> { entry ->
            MainMenuScreen(
                onStart = { navController.navigateFrom(entry, GameplayRoute) },
                onOptions = { navController.navigateFrom(entry, OptionsRoute) },
                onHighScores = { navController.navigateFrom(entry, HighScoresRoute) },
            )
        }
        composable<OptionsRoute> {
            OptionsScreen(onBack = { navController.popBackStack() })
        }
        composable<GameplayRoute> { entry ->
            GameScreen(
                onOpenOptions = { navController.navigateFrom(entry, OptionsRoute) },
                onQuitToMenu = { navController.popBackStack(MainMenuRoute, inclusive = false) },
                onGameOver = { scoreId ->
                    // Replace Gameplay with Game Over, so Back from Game Over can't re-enter a finished
                    run.
                    navController.navigateFrom(entry, GameOverRoute(scoreId)) {
                        popUpTo<GameplayRoute> { inclusive = true }
                    }
                },
            )
        }
        composable<GameOverRoute> { entry ->
            GameOverScreen(
                onPlayAgain = {
                    navController.navigateFrom(entry, GameplayRoute) { popUpTo<MainMenuRoute>() }
                },
                onAddPhoto = { scoreId -> navController.navigateFrom(entry, CameraRoute(scoreId)) },
                onOptions = { navController.navigateFrom(entry, OptionsRoute) },
                onHighScores = {
                    navController.navigateFrom(entry, HighScoresRoute) { popUpTo<MainMenuRoute>() }
                },
                onMainMenu = { navController.popBackStack(MainMenuRoute, inclusive = false) },
            )
        }
        composable<HighScoresRoute> { entry ->
            HighScoresScreen(
                onOpenScore = { id -> navController.navigateFrom(entry, ScoreDetailRoute(id)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable<ScoreDetailRoute> { entry ->
            ScoreDetailScreen(
                onTakePhoto = { id -> navController.navigateFrom(entry, CameraRoute(id)) },
                onBack = { navController.popBackStack() },
            )
        }
        composable<CameraRoute> {
            CameraScreen(onDone = { navController.popBackStack() })
        }
    }
}

private fun <T : Any> NavHostController.navigateFrom(
    entry: NavBackStackEntry,
    route: T,
    builder: NavOptionsBuilder.() -> Unit = {},
) {
}


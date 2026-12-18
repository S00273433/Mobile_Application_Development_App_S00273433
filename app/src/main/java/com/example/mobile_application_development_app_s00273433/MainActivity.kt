package com.example.mobile_application_development_app_s00273433

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.mobile_application_development_app_s00273433.ui.theme.ChristmasTheme
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.mobile_application_development_app_s00273433.navigation.GameNavHost
import com.example.mobile_application_development_app_s00273433.ui.MainViewModel
import com.example.mobile_application_development_app_s00273433.data.settings.themeMode
import com.example.mobile_application_development_app_s00273433.ui.ViewModelProvider




class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels { ViewModelProvider.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val ThemeMode by mainViewModel.themeMode.collectAsStateWithLifecycle() //mistake here, local and class variable capitals are the wrong way around
            val darkTheme = when (ThemeMode) {
                themeMode.SYSTEM -> isSystemInDarkTheme()
                themeMode.LIGHT -> false
                themeMode.DARK -> true

            }
                DisposableEffect(darkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) {
                            darkTheme
                        },
                        navigationBarStyle = SystemBarStyle.auto(
                            LIGHT_SCRIM,
                            DARK_SCRIM
                        ) { darkTheme },
                    )
                    onDispose { }
                }
                ChristmasTheme(darkTheme = darkTheme) {
                    Surface(Modifier.fillMaxSize()) {
                        GameNavHost()
                    }
                }
            }
        }


        private companion object {
            val LIGHT_SCRIM = Color.CYAN
            val DARK_SCRIM = Color.RED
        }
    }



package com.example.mobile_application_development_app_s00273433

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mobile_application_development_app_s00273433.ui.theme.ChristmasTheme
import android.graphics.Color
import androidx.activity.SystemBarStyle
import androidx.activity.viewModels
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
/*import com.example.mobile_application_development_app_s00273433.data.settings.ThemeMode
import com.example.mobile_application_development_app_s00273433.navigation.SantaNavHost
import com.example.mobile_application_development_app_s00273433.ui.AppViewModelProvider
import com.example.mobile_application_development_app_s00273433.ui.MainViewModel*/

class MainActivity : ComponentActivity() {

    private  val mainViewModel: MainViewModel by viewModels { ApplyModelProvider.Factory }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ChristmasTheme() {
                val themeMode by mainViewModel.themeMode.collectAsStateWithLifecycle()
                val darkTheme = when (themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.LIGHT -> false
                    ThemeMode.DARK -> true
                }
                DisposableEffect(darkTheme) {
                    enableEdgeToEdge(
                        statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT) {
                            darkTheme },
                        navigationBarStyle = SystemBarStyle.auto(LIGHT_SCRIM, DARK_SCRIM) { darkTheme },
                    )
                    onDispose { }
                }
                SantaTheme(darkTheme = darkTheme) {
                    Surface(Modifier.fillMaxSize()) {
                        SantaNavHost()
            }
        }
    }
}

    private companion object {
        val  light_Sc = Color.CYAN
        val dark_Sc = Color.RED
    }}
   }


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ChristmasTheme() {
        Greeting("Android")
    }
}
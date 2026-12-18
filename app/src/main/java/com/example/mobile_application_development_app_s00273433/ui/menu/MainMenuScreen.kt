package com.example.mobile_application_development_app_s00273433.ui.menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mobile_application_development_app_s00273433.R
import com.example.mobile_application_development_app_s00273433.ui.components.AdaptPanes



@Composable
fun MainMenuScreen(onStart: () -> Unit, onOptions: () -> Unit, onHighScores: () -> Unit){
    Scaffold(contentWindowInsets = WindowInsets.safeDrawing) { padding ->
        AdaptPanes(
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
            first = {
                Image(
                    painterResource(R.drawable.sleigh),
                    contentDescription = null,
                    modifier = Modifier.fillMaxWidth(0.6f).height(120.dp),
                )
                Text(
                    "Santa's Sleigh Run",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
                Text(
                    "Tilt to fly, drag to steer, drop presents down chimneys.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            },
            second = {
                val buttonWidth = Modifier.widthIn(min = 240.dp)
                Button(onClick = onStart, modifier = buttonWidth) { Text("Start Game") }
                FilledTonalButton(onClick = onHighScores, modifier = buttonWidth) { Text("High Scores") }
                OutlinedButton(onClick = onOptions, modifier = buttonWidth) { Text("Options") }
            },
        )
    }
}
package com.example.mobile_application_development_app_s00273433.ui.options

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material3.Card
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobile_application_development_app_s00273433.data.settings.themeMode
import com.example.mobile_application_development_app_s00273433.sensors.AccelerometerEffect
import com.example.mobile_application_development_app_s00273433.sensors.LightSensorEffect
import com.example.mobile_application_development_app_s00273433.ui.ViewModelProvider
import com.example.mobile_application_development_app_s00273433.ui.components.AdaptPanes
import com.example.mobile_application_development_app_s00273433.ui.components.AdaptPanes
import com.example.mobile_application_development_app_s00273433.ui.components.BackTopBar
import java.text.DateFormat
import java.util.Date
import kotlin.math.roundToInt

@Composable
fun OptionsScreen(
    onBack: () -> Unit,
    vm: OptionsViewModel = viewModel(factory = ViewModelProvider.Factory),
) {
    val ui by vm.uiState.collectAsStateWithLifecycle()

    AccelerometerEffect(enabled = ui.tiltAvailable, onTilt = vm::onTiltReading)
    LightSensorEffect(enabled = ui.lightSensorAvailable, onLux = vm::onLightReading)
    Scaffold(
        topBar = { BackTopBar("Options", onBack) },
        contentWindowInsets = WindowInsets.safeDrawing,
    ) { padding ->
        AdaptPanes(
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
            centered = false,
            first = {
                SettingsCard("Appearance") {
                    Text("Theme", style = MaterialTheme.typography.labelLarge)
                    ThemeSelector(ui.settings.themeMode, vm::onThemeMode)
                }
                SettingsCard("Sound") {
                    VolumeSlider("Music", ui.settings.musicVolume, vm::onMusicVolume)
                    VolumeSlider("Sound effects", ui.settings.sfxVolume, vm::onSfxVolume, onFinished =
                        vm::onPreviewSfx)
                }
                SettingsCard("Controls") {
                    if (ui.tiltAvailable) {
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text("Tilt phone to change speed", Modifier.weight(1f))
                            Switch(checked = ui.settings.tiltEnabled, onCheckedChange =
                                vm::onTiltEnabled)
                        }
                        Text(
                            "Turn tilt off to tap the left or right side of the screen instead.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    } else {
                        Text("No tilt sensor found: tap the left or right side of the screen to change speed.")
                    }
                }
            },
            second = {
                SettingsCard("Sensor check") {
                    SensorLine("Tilt (accelerometer)", ui.tiltAvailable, ui.readings.tilt?.let { "%.1fm/s²".format(it) })
                        SensorLine("Light", ui.lightSensorAvailable, ui.readings.lux?.let { "${it.roundToInt()} lux" })
                        Text("Below 10 lux the game switches to Night flight: a darker sky, Rudolph's nose lamp and double distance points.",
                                    style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                            SettingsCard("Maintenance") {
                        Text("Unused Santa selfies are removed once a day in the background.")
                        Text("Status: ${ui.cleanupStatus}", style = MaterialTheme.typography.bodyMedium)
                        ui.lastCleanup?.let {
                            val time = DateFormat.getDateTimeInstance(DateFormat.SHORT,
                                DateFormat.SHORT).format(Date(it.ranAtMillis))
                            Text("Last run: $time, ${it.filesDeleted} file(s), ${it.bytesFreed / 1024} KB freed", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        FilledTonalButton(onClick = vm::onRunCleanup) { Text("Clean up now") }
                    }
                },
                )
            }
    }
    /** A titled Material 3 card used to group related settings. */
    @Composable
    private fun SettingsCard(title: String, content: @Composable ColumnScope.() -> Unit) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(title, style = MaterialTheme.typography.titleMedium, color =
                    MaterialTheme.colorScheme.primary)
                content()
            }
        }
    }
    @Composable
    private fun ThemeSelector(selected: themeMode, onSelect: (themeMode) -> Unit) {
        val options = themeMode.entries
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            options.forEachIndexed { index, mode ->
                SegmentedButton(
                    selected = mode == selected,
                    onClick = { onSelect(mode) },
                    shape = SegmentedButtonDefaults.itemShape(index, options.size),
                ) { Text(mode.name.lowercase().replaceFirstChar { it.uppercase() }) }
            }
        }
    }
    @Composable
    private fun VolumeSlider(label: String, value: Float, onChange: (Float) -> Unit, onFinished: () -> Unit =
        {}) {
        val percent = (value * 100).roundToInt()
        Text("$label: $percent%")
        Slider(
            value = value,
            onValueChange = onChange,
            onValueChangeFinished = onFinished,      // e.g. play a sample chime when the finger lifts
            modifier = Modifier.semantics { contentDescription = "$label volume" },   // for TalkBack
        )
    }
}
    @Composable
    private fun SensorLine(name: String, available: Boolean, reading: String?) {
        Row(Modifier.fillMaxWidth()) {
            Text(name, Modifier.weight(1f))
            Text(
                when {
                    !available -> "Not available"
                    reading == null -> "Waiting..."
                    else -> reading
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary,
            )
        }
    }

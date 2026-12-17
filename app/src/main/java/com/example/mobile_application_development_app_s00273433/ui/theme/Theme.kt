package com.example.mobile_application_development_app_s00273433.ui.theme

import android.R
import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


private val LightColors = lightColorScheme(
    primary = RedLight, onPrimary = OnRedLight, primaryContainer = RedContainerLight,
    onPrimaryContainer = OnRedContainerLight,
    secondary = PineLight, onSecondary = OnPineLight,
    secondaryContainer = PineContainerLight, onSecondaryContainer = OnPineContainerLight,
    tertiary = GoldLight, onTertiary = OnGoldLight, tertiaryContainer = GoldContainerLight, onTertiaryContainer = OnGoldContainerLight,

    background = SnowLight, onBackground = OnSnowLight,
    surface = SnowLight, onSurface = OnSnowLight,
    surfaceVariant = SurfaceVariantLight, onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    surfaceContainerLowest = ContainerLowestLight, surfaceContainerLow = ContainerLowLight,
    surfaceContainer = ContainerLight, surfaceContainerHigh = ContainerHighLight,
    surfaceContainerHighest = ContainerHighestLight
)

private val DarkColors = darkColorScheme(
    primary = RedDark, onPrimary = OnRedDark,
    primaryContainer = RedContainerDark, onPrimaryContainer = OnRedContainerDark,

    secondary = PineDark, onSecondary = OnPineDark,
    secondaryContainer = PineContainerDark, onSecondaryContainer = OnPineContainerDark,

    tertiary = GoldDark, onTertiary = OnGoldDark,
    tertiaryContainer = GoldContainerDark, onTertiaryContainer = OnGoldContainerDark,

    background = NightDark, onBackground = OnNightDark,
    surface = NightDark, onSurface = OnNightDark,
    surfaceVariant = SurfaceVariantDark, onSurfaceVariant = OnSurfaceVariantDark,

    outline = OutlineDark,
    surfaceContainerLowest = ContainerLowestDark, surfaceContainerLow = ContainerLowDark,
    surfaceContainer = ContainerDark, surfaceContainerHigh = ContainerHighDark,
    surfaceContainerHighest = ContainerHighestDark,
)

//bool for light and dark modes
val LocalDarkMode = staticCompositionLocalOf { false }

//ui shapes
val SoftEdges = Shapes(
extraSmall = RoundedCornerShape(6.dp),
small = RoundedCornerShape(10.dp), medium = RoundedCornerShape(16.dp),
large = RoundedCornerShape(24.dp), extraLarge = RoundedCornerShape(size = 32.dp)
)

@Composable
fun ChristmasTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
){
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColors
        else -> LightColors
    }
    CompositionLocalProvider((LocalDarkMode provides darkTheme)) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ChristmasTypography,
            shapes = SoftEdges,
            content = content,
        )
    }

 }



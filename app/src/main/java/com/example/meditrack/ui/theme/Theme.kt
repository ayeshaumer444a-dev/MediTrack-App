package com.example.meditrack.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(

    primary = PrimaryBlue,

    onPrimary = SurfaceWhite,

    secondary = PrimaryBlueDark,

    background = Background,

    onBackground = TextPrimary,

    surface = SurfaceWhite,

    onSurface = TextPrimary,

    onSurfaceVariant = TextSecondary,

    error = ErrorRed,

    onError = SurfaceWhite
)

private val DarkColorScheme = darkColorScheme(

    primary = Color(0xFF9DBAFF),

    secondary = Color(0xFFB7C8FF),

    background = Color(0xFF101318),

    onBackground = Color.White,

    surface = Color(0xFF191C21),

    onSurface = Color.White,

    error = Color(0xFFFFB4AB),

    onError = Color(0xFF690005)
)

@Composable
fun MediTrackTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colorScheme =
        if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
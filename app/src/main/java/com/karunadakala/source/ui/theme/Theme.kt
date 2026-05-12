package com.karunadakala.source.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = KarnatakaYellow,
    onPrimary = Color.Black,
    primaryContainer = KarnatakaYellowDark,
    onPrimaryContainer = KarnatakaYellowLight,
    secondary = KarnatakaRed,
    onSecondary = Color.White,
    secondaryContainer = KarnatakaRedDark,
    onSecondaryContainer = KarnatakaRedLight,
    tertiary = AccentGold,
    onTertiary = Color.Black,
    background = DarkBackground,
    onBackground = TextPrimaryDark,
    surface = DarkSurface,
    onSurface = TextPrimaryDark,
    surfaceVariant = DarkCard,
    onSurfaceVariant = TextSecondaryDark,
    error = ErrorRed,
    onError = Color.White,
    outline = Color(0xFF444444)
)

private val LightColorScheme = lightColorScheme(
    primary = KarnatakaRed,
    onPrimary = Color.White,
    primaryContainer = KarnatakaRedLight,
    onPrimaryContainer = KarnatakaRedDark,
    secondary = KarnatakaYellow,
    onSecondary = Color.Black,
    secondaryContainer = KarnatakaYellowLight,
    onSecondaryContainer = KarnatakaYellowDark,
    tertiary = AccentOrange,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = TextPrimaryLight,
    surface = LightSurface,
    onSurface = TextPrimaryLight,
    surfaceVariant = LightCard,
    onSurfaceVariant = TextSecondaryLight,
    error = ErrorRed,
    onError = Color.White,
    outline = Color(0xFFCCCCCC)
)

@Composable
fun KarunadaKalaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KarunadaKalaTypography,
        content = content
    )
}

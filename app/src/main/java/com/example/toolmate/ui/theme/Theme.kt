package com.example.toolmate.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = YellowPrimary,
    onPrimary = NavyBlueDark,
    primaryContainer = YellowDark,
    onPrimaryContainer = YellowLight,

    secondary = LightBlue,
    onSecondary = NavyBlueDark,
    secondaryContainer = NavyBlue,
    onSecondaryContainer = LightBlue,

    tertiary = AccentYellow,
    onTertiary = NavyBlueDark,
    tertiaryContainer = Color(0xFF8A6D00),
    onTertiaryContainer = YellowLight,

    background = DarkBackground,
    onBackground = DarkOnBackground,

    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFBDC3C9),

    surfaceTint = YellowPrimary,

    inverseSurface = Color(0xFFE8EAED),
    inverseOnSurface = Color(0xFF1A2332),
    inversePrimary = YellowDark,

    error = Color(0xFFFF6B6B),
    onError = Color(0xFF1A0000),
    errorContainer = Color(0xFF8C1D18),
    onErrorContainer = Color(0xFFFFDAD6),

    outline = DarkBorder,
    outlineVariant = DarkDivider,

    scrim = Color(0xBB000000)
)

private val LightColorScheme = lightColorScheme(
    primary = YellowPrimary,
    onPrimary = NavyBlue,
    primaryContainer = YellowLight,
    onPrimaryContainer = NavyBlueDark,

    secondary = NavyBlue,
    onSecondary = Color.White,
    secondaryContainer = LightBlue,
    onSecondaryContainer = NavyBlueDark,

    tertiary = AccentYellow,
    onTertiary = Color.White,
    tertiaryContainer = PeachYellow,
    onTertiaryContainer = NavyBlue,

    background = BackgroundWhite,
    onBackground = TextPrimary,

    surface = SurfaceWhite,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFF5F5F5),
    onSurfaceVariant = TextSecondary,

    error = ErrorRed,
    onError = Color.White,
    errorContainer = Color(0xFFFFEBEE),
    onErrorContainer = Color(0xFFC62828),

    outline = Border,
    outlineVariant = Divider,

    inverseSurface = NavyBlue,
    inverseOnSurface = Color.White,
    inversePrimary = YellowLight
)

@Composable
fun ToolmateTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window

            WindowCompat.setDecorFitsSystemWindows(window, false)

            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme

            @Suppress("DEPRECATION")
            window.statusBarColor = Color.Transparent.toArgb()

            @Suppress("DEPRECATION")
            window.navigationBarColor = Color.Transparent.toArgb()
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = TruthLensGold,
    onPrimary = TruthLensNavyDark,
    primaryContainer = TruthLensNavyCard,
    onPrimaryContainer = TruthLensGoldLight,
    secondary = TruthLensSage,
    onSecondary = TruthLensNavyDark,
    secondaryContainer = TruthLensSageContainer,
    onSecondaryContainer = TruthLensSageLight,
    tertiary = TruthLensSlateBlue,
    onTertiary = TruthLensNavyDark,
    tertiaryContainer = TruthLensNavyCard,
    onTertiaryContainer = TruthLensSlateBlueLight,
    background = TruthLensNavyDark,
    onBackground = TruthLensTextPrimaryDark,
    surface = TruthLensNavySurface,
    onSurface = TruthLensTextPrimaryDark,
    surfaceVariant = TruthLensNavyCard,
    onSurfaceVariant = TruthLensTextSecondaryDark,
    outline = TruthLensNavyBorder,
    error = TruthLensTerracotta,
    onError = TruthLensTextPrimaryDark,
    errorContainer = TruthLensTerracottaContainer,
    onErrorContainer = TruthLensTerracottaLight
)

private val LightColorScheme = lightColorScheme(
    primary = TruthLensGoldDark,
    onPrimary = TruthLensParchmentSurface,
    primaryContainer = TruthLensParchmentCard,
    onPrimaryContainer = TruthLensNavyDark,
    secondary = TruthLensSage,
    onSecondary = TruthLensParchmentSurface,
    secondaryContainer = TruthLensParchmentCard,
    onSecondaryContainer = TruthLensNavyDark,
    tertiary = TruthLensSlateBlue,
    onTertiary = TruthLensParchmentSurface,
    tertiaryContainer = TruthLensParchmentCard,
    onTertiaryContainer = TruthLensNavyDark,
    background = TruthLensParchment,
    onBackground = TruthLensTextPrimaryLight,
    surface = TruthLensParchmentSurface,
    onSurface = TruthLensTextPrimaryLight,
    surfaceVariant = TruthLensParchmentCard,
    onSurfaceVariant = TruthLensTextSecondaryLight,
    outline = TruthLensParchmentBorder,
    error = TruthLensTerracotta,
    onError = TruthLensParchmentSurface,
    errorContainer = Color(0xFFFFDAD4),
    onErrorContainer = TruthLensTerracotta
)

@Composable
fun TruthLensTheme(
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

    CompositionLocalProvider(LocalSpacing provides Spacing()) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}

// Backwards compatibility alias
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) = TruthLensTheme(darkTheme, dynamicColor, content)

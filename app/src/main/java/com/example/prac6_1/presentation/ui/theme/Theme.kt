package com.example.prac6_1.presentation.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF006687),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFB3E5FC),
    onPrimaryContainer = Color(0xFF001F2A),
    secondary = Color(0xFF4A636C),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCDE7F3),
    onSecondaryContainer = Color(0xFF051F27),
    tertiary = Color(0xFF5D5F7E),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFE3E3FF),
    onTertiaryContainer = Color(0xFF191C37),
    error = Color(0xFFBA1A1A),
    onError = Color.White,
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color.White,
    onBackground = Color(0xFF191C1D),
    surface = Color.White,
    onSurface = Color(0xFF191C1D),
    surfaceVariant = Color(0xFFDBE4E7),
    onSurfaceVariant = Color(0xFF40484B),
    outline = Color(0xFF70787C),
    inverseSurface = Color(0xFF2E3133),
    inverseOnSurface = Color(0xFFF0F1F2),
    inversePrimary = Color(0xFF82D1EC),
    surfaceTint = Color(0xFF006687)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF82D1EC),
    onPrimary = Color(0xFF003544),
    primaryContainer = Color(0xFF004D66),
    onPrimaryContainer = Color(0xFFB3E5FC),
    secondary = Color(0xFFB2CBD6),
    onSecondary = Color(0xFF1B343C),
    secondaryContainer = Color(0xFF324B53),
    onSecondaryContainer = Color(0xFFCDE7F3),
    tertiary = Color(0xFFC6C7EB),
    onTertiary = Color(0xFF2E314F),
    tertiaryContainer = Color(0xFF454765),
    onTertiaryContainer = Color(0xFFE3E3FF),
    error = Color(0xFFFF6B6B),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF121212),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF1E1E1E),
    onSurface = Color(0xFFE0E0E0),
    surfaceVariant = Color(0xFF2D2D2D),
    onSurfaceVariant = Color(0xFFB0B0B0),
    outline = Color(0xFF6B6B6B),
    inverseSurface = Color(0xFFE0E0E0),
    inverseOnSurface = Color(0xFF2E3133),
    inversePrimary = Color(0xFF006687),
    surfaceTint = Color(0xFF82D1EC)
)

@Composable
fun DiaryTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
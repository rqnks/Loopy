package com.loopy.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = LoopyIndigo,
    onPrimary = Color.White,
    primaryContainer = LoopyIndigoSoft,
    onPrimaryContainer = LoopyIndigoDeep,
    secondary = LoopyCoral,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFDCD2),
    onSecondaryContainer = Color(0xFF43180D),
    tertiary = Color(0xFF6B7A99),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFDDE5F5),
    onTertiaryContainer = Color(0xFF172033),
    background = LoopyLightBackground,
    onBackground = Color(0xFF12141B),
    surface = LoopyLightSurface,
    onSurface = Color(0xFF12141B),
    surfaceVariant = LoopyLightSurfaceVariant,
    onSurfaceVariant = Color(0xFF62697A),
    outline = LoopyLightOutline,
    outlineVariant = LoopyLightOutlineVariant,
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    inverseSurface = Color(0xFF2C303B),
    inverseOnSurface = Color(0xFFF2F3F7),
    inversePrimary = LoopyIndigoSoft,
    scrim = Color.Black
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFB7C5FF),
    onPrimary = Color(0xFF17245A),
    primaryContainer = Color(0xFFC6D2FB),
    onPrimaryContainer = Color(0xFF121833),
    secondary = Color(0xFFFFB4A0),
    onSecondary = Color(0xFF5A1B0C),
    secondaryContainer = Color(0xFF4A2A22),
    onSecondaryContainer = Color(0xFFFFDAD1),
    tertiary = Color(0xFFB9C5DE),
    onTertiary = Color(0xFF233044),
    tertiaryContainer = Color(0xFF313D53),
    onTertiaryContainer = Color(0xFFD8E2F7),
    background = LoopyDarkBackground,
    onBackground = Color(0xFFEDEFF6),
    surface = LoopyDarkSurface,
    onSurface = Color(0xFFEDEFF6),
    surfaceVariant = LoopyDarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFA6ACBC),
    outline = LoopyDarkOutline,
    outlineVariant = LoopyDarkOutlineVariant,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    inverseSurface = Color(0xFFE2E3EA),
    inverseOnSurface = Color(0xFF2C303B),
    inversePrimary = LoopyIndigo,
    scrim = Color.Black
)

private val LoopyShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LoopyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = LoopyTypography,
        shapes = LoopyShapes,
        content = content
    )
}

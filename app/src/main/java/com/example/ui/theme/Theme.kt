package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val RideNepalDarkColorScheme =
  darkColorScheme(
    primary = CoralPrimary,
    onPrimary = Color(0xFF1A0A09),
    primaryContainer = DarkRedContainer,
    onPrimaryContainer = CoralSoft,
    secondary = DarkRedAccent,
    onSecondary = TextPrimary,
    secondaryContainer = SurfaceElevated,
    onSecondaryContainer = TextPrimary,
    tertiary = CoralSoft,
    onTertiary = ObsidianBackground,
    background = ObsidianBackground,
    onBackground = TextPrimary,
    surface = CharcoalSurface,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = BorderSubtle,
    outlineVariant = DarkRedBorder,
    error = StatusError,
    onError = Color.White,
  )

val RideNepalShapes =
  Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp),
  )

@Composable
fun RideNepalDriverTheme(content: @Composable () -> Unit) {
  MaterialTheme(
    colorScheme = RideNepalDarkColorScheme,
    typography = RideNepalTypography,
    shapes = RideNepalShapes,
    content = content,
  )
}

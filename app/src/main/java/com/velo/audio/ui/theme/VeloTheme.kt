package com.velo.audio.ui.theme

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset

@Immutable
data class VeloColors(
    val background: Color,
    val surfacePill: Color,
    val surfacePillDimmed: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accentNeon: Color,
    val borderSubtle: Color,
    val isDark: Boolean
)

val DarkVeloColors = VeloColors(
    background = Color(0xFF0A0B0E),
    surfacePill = Color(0xCC1E2229),
    surfacePillDimmed = Color(0x661E2229),
    textPrimary = Color(0xFFFFFFFF),
    textSecondary = Color(0xFF9EA4B0),
    accentNeon = Color(0xFF00FF66),
    borderSubtle = Color(0x33FFFFFF),
    isDark = true
)

val LightVeloColors = VeloColors(
    background = Color(0xFFF3F5F9),
    surfacePill = Color(0xFFE2E6EE),
    surfacePillDimmed = Color(0x88E2E6EE),
    textPrimary = Color(0xFF101318),
    textSecondary = Color(0xFF5A6270),
    accentNeon = Color(0xFF00B84A),
    borderSubtle = Color(0x22000000),
    isDark = false
)

val LocalVeloColors = staticCompositionLocalOf { DarkVeloColors }

object VeloMotion {
    fun <T> colorOsSpring() = spring<T>(
        dampingRatio = 0.82f,
        stiffness = Spring.StiffnessMediumLow
    )

    fun morphBoundsSpring() = spring<androidx.compose.ui.geometry.Rect>(
        dampingRatio = 0.84f,
        stiffness = 380f
    )

    fun gestureSwipeSpring() = spring<IntOffset>(
        dampingRatio = 0.85f,
        stiffness = Spring.StiffnessMedium
    )
}

@Composable
fun VeloTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val veloColors = if (darkTheme) DarkVeloColors else LightVeloColors
    val m3Scheme = if (darkTheme) darkColorScheme(background = veloColors.background)
                   else lightColorScheme(background = veloColors.background)

    CompositionLocalProvider(LocalVeloColors provides veloColors) {
        MaterialTheme(colorScheme = m3Scheme, content = content)
    }
}

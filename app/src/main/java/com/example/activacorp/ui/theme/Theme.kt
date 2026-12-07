package com.example.activacorp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

/**
 * ESQUEMA DE COLORES: Modo Oscuro (DarkColorScheme) - ActivaCorp UI/UX
 * Paleta refinada Esmeralda + Coral + Violeta con contenedores avanzados M3.
 */
private val DarkColorScheme = darkColorScheme(
    primary = PrimaryEmeraldDark,
    onPrimary = OnPrimaryEmeraldDark,
    primaryContainer = PrimaryContainerEmeraldDark,
    onPrimaryContainer = OnPrimaryContainerEmeraldDark,

    secondary = SecondaryCoralDark,
    onSecondary = OnSecondaryCoralDark,
    secondaryContainer = SecondaryContainerCoralDark,
    onSecondaryContainer = OnSecondaryContainerCoralDark,

    tertiary = TertiaryPurpleDark,
    onTertiary = OnTertiaryPurpleDark,
    tertiaryContainer = TertiaryContainerPurpleDark,
    onTertiaryContainer = OnTertiaryContainerPurpleDark,

    background = BackgroundDark,
    onBackground = OnBackgroundDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,

    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark,

    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,

    error = StateError,
    onError = OnPrimaryEmeraldDark
)

/**
 * ESQUEMA DE COLORES: Modo Claro (LightColorScheme) - ActivaCorp UI/UX
 * Paleta corporativa esmeralda vibrante con slates limpios y contenedores de alta definición.
 */
private val LightColorScheme = lightColorScheme(
    primary = PrimaryEmerald,
    onPrimary = OnPrimaryEmerald,
    primaryContainer = PrimaryContainerEmerald,
    onPrimaryContainer = OnPrimaryContainerEmerald,

    secondary = SecondaryCoral,
    onSecondary = OnSecondaryCoral,
    secondaryContainer = SecondaryContainerCoral,
    onSecondaryContainer = OnSecondaryContainerCoral,

    tertiary = TertiaryPurple,
    onTertiary = OnTertiaryPurple,
    tertiaryContainer = TertiaryContainerPurple,
    onTertiaryContainer = OnTertiaryContainerPurple,

    background = BackgroundLight,
    onBackground = OnBackgroundLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,

    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,

    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,

    error = StateError,
    onError = OnPrimaryEmerald
)

/**
 * TEMA DE LA APLICACIÓN: ActivacorpTheme (Material Design 3 Avanzado)
 * Proporciona una identidad visual personalizada, profesional e inmersiva
 * con diseño de vanguardia (Esmeralda, Coral y Violeta) adaptado para evaluación académica y profesional.
 */
@Composable
fun ActivacorpTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Desactivado por defecto para garantizar consistencia de marca corporativa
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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

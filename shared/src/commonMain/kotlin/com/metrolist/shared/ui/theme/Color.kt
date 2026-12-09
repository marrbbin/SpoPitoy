/*
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.shared.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val SpotifyBackground = Color(0xFF121212)
val SpotifySurfaceElevated = Color(0xFF181818)
val SpotifySurfaceHigh = Color(0xFF242424)
val SpotifySurfaceHighlight = Color(0xFF282828)
val SpotifySurfaceLowest = Color(0xFF0A0A0A)
val SpotifySurfaceDim = Color(0xFF0C0C0C)
val SpotifySurfaceBright = Color(0xFF333333)
val SpotifyGreen = Color(0xFF1DB954)
val SpotifyGreenHighlight = Color(0xFF1ED760)
val SpotifyGreenContainer = Color(0xFF183B24)
val SpotifyTextPrimary = Color(0xFFFFFFFF)
val SpotifyTextSecondary = Color(0xFFB3B3B3)
val SpotifyOutline = Color(0xFF535353)
val SpotifyError = Color(0xFFCF6679)

val SpotifyDarkColorScheme: ColorScheme =
    darkColorScheme(
        primary = SpotifyGreen,
        onPrimary = Color.Black,
        primaryContainer = SpotifyGreenContainer,
        onPrimaryContainer = SpotifyGreenHighlight,
        inversePrimary = Color(0xFF158A3E),
        secondary = SpotifyGreenHighlight,
        onSecondary = Color.Black,
        secondaryContainer = SpotifySurfaceHighlight,
        onSecondaryContainer = SpotifyTextPrimary,
        tertiary = SpotifyGreenHighlight,
        onTertiary = Color.Black,
        tertiaryContainer = SpotifySurfaceHighlight,
        onTertiaryContainer = SpotifyTextSecondary,
        background = SpotifyBackground,
        onBackground = SpotifyTextPrimary,
        surface = SpotifyBackground,
        onSurface = SpotifyTextPrimary,
        surfaceVariant = SpotifySurfaceHighlight,
        onSurfaceVariant = SpotifyTextSecondary,
        surfaceTint = SpotifyGreen,
        inverseSurface = SpotifyTextPrimary,
        inverseOnSurface = SpotifyBackground,
        error = SpotifyError,
        onError = Color.Black,
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = SpotifyOutline,
        outlineVariant = SpotifySurfaceHighlight,
        scrim = Color.Black,
        surfaceBright = SpotifySurfaceBright,
        surfaceDim = SpotifySurfaceDim,
        surfaceContainerLowest = SpotifySurfaceLowest,
        surfaceContainerLow = SpotifySurfaceElevated,
        surfaceContainer = SpotifySurfaceElevated,
        surfaceContainerHigh = SpotifySurfaceHigh,
        surfaceContainerHighest = SpotifySurfaceHighlight,
    )

val SpotifyLightColorScheme: ColorScheme =
    lightColorScheme(
        primary = SpotifyGreen,
        onPrimary = Color.Black,
        primaryContainer = Color(0xFFC8F7D6),
        onPrimaryContainer = Color(0xFF062912),
        inversePrimary = SpotifyGreenHighlight,
        secondary = Color(0xFF158A3E),
        onSecondary = Color.White,
        secondaryContainer = Color(0xFFE8ECE9),
        onSecondaryContainer = Color(0xFF121212),
        tertiary = Color(0xFF158A3E),
        onTertiary = Color.White,
        tertiaryContainer = Color(0xFFE8ECE9),
        onTertiaryContainer = Color(0xFF424242),
        background = Color(0xFFFFFFFF),
        onBackground = Color(0xFF121212),
        surface = Color(0xFFFFFFFF),
        onSurface = Color(0xFF121212),
        surfaceVariant = Color(0xFFEEEEEE),
        onSurfaceVariant = Color(0xFF535353),
        surfaceTint = SpotifyGreen,
        inverseSurface = SpotifyBackground,
        inverseOnSurface = SpotifyTextPrimary,
        error = Color(0xFFB00020),
        onError = Color.White,
        outline = Color(0xFF757575),
        outlineVariant = Color(0xFFE0E0E0),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF6F6F6),
        surfaceContainer = Color(0xFFF2F2F2),
        surfaceContainerHigh = Color(0xFFEAEAEA),
        surfaceContainerHighest = Color(0xFFE0E0E0),
    )

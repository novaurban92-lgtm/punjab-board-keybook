package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val LightBlueWhiteScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = BlueOnPrimary,
    primaryContainer = BluePrimaryContainer,
    onPrimaryContainer = BlueOnPrimaryContainer,
    secondary = SkySecondary,
    onSecondary = BlueOnPrimary,
    secondaryContainer = SkySecondaryContainer,
    onSecondaryContainer = SkyOnSecondaryContainer,
    tertiary = TealTertiary,
    onTertiary = BlueOnPrimary,
    tertiaryContainer = TealTertiaryContainer,
    onTertiaryContainer = TealOnTertiaryContainer,
    background = WhiteBackground,
    onBackground = InkPrimary,
    surface = PureWhiteSurface,
    onSurface = InkPrimary,
    surfaceVariant = IceSurfaceVariant,
    onSurfaceVariant = InkSecondary,
    surfaceContainerLow = PureWhiteSurface,
    surfaceContainer = IceSurfaceContainer,
    surfaceContainerHigh = IceSurfaceContainerHigh,
    outline = OutlineBlue,
    outlineVariant = OutlineSubtle,
    error = ErrorRed,
    onError = BlueOnPrimary,
    errorContainer = ErrorRedContainer
)

private val DarkBlueScheme = darkColorScheme(
    primary = BluePrimaryLight,
    onPrimary = DarkBackground,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = SkySecondaryContainer,
    onSecondary = DarkBackground,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = DarkOnSurface,
    tertiary = TealTertiaryContainer,
    onTertiary = DarkBackground,
    tertiaryContainer = DarkSurfaceVariant,
    onTertiaryContainer = TealTertiaryContainer,
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainerLow = DarkSurface,
    surfaceContainer = DarkSurfaceVariant,
    outline = BluePrimaryLight.copy(alpha = 0.4f),
    outlineVariant = DarkSurfaceVariant
)

val KeybookShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PunjabKeybookTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkBlueScheme else LightBlueWhiteScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = KeybookTypography,
        shapes = KeybookShapes,
        content = content
    )
}

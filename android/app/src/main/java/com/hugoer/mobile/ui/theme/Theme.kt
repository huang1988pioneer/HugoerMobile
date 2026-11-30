package com.hugoer.mobile.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Ink = Color(0xFF101C18)
private val InkRaised = Color(0xFF17241F)
private val Paper = Color(0xFFF5F3EB)
private val PaperCard = Color(0xFFFFFDF6)
private val Sage = Color(0xFFA9D2B8)
private val Forest = Color(0xFF245C4A)

private val DarkColors = darkColorScheme(
    primary = Sage,
    onPrimary = Color(0xFF0E3025),
    primaryContainer = Color(0xFF294D3E),
    onPrimaryContainer = Color(0xFFDCEADC),
    inversePrimary = Forest,
    secondary = Color(0xFFD8C5A2),
    onSecondary = Color(0xFF3A483D),
    secondaryContainer = Color(0xFF51463E),
    onSecondaryContainer = Color(0xFFF1E4D8),
    tertiary = Color(0xFFEDBA7D),
    onTertiary = Color(0xFF3F2E1C),
    tertiaryContainer = Color(0xFF594332),
    onTertiaryContainer = Color(0xFFDCEADC),
    background = Ink,
    onBackground = Color(0xFFE6EBE1),
    surface = InkRaised,
    onSurface = Color(0xFFE6EBE1),
    surfaceVariant = Color(0xFF26362E),
    onSurfaceVariant = Color(0xFFBBC8BA),
    surfaceTint = Sage,
    outline = Color(0xFF738278),
    outlineVariant = Color(0xFF3A483D),
    surfaceBright = Color(0xFF39463D),
    surfaceDim = Ink,
    surfaceContainerLowest = Color(0xFF0D1814),
    surfaceContainerLow = InkRaised,
    surfaceContainer = Color(0xFF1E2C25),
    surfaceContainerHigh = Color(0xFF26362E),
    surfaceContainerHighest = Color(0xFF314138),
    inverseSurface = Color(0xFFE6EBE1),
    inverseOnSurface = Color(0xFF1A2921)
)

private val LightColors = lightColorScheme(
    primary = Forest,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDCEADC),
    onPrimaryContainer = Color(0xFF12382B),
    inversePrimary = Sage,
    secondary = Color(0xFF6B5C50),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFF3E4D6),
    onSecondaryContainer = Color(0xFF261910),
    tertiary = Color(0xFF6E5638),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFF8E0C0),
    onTertiaryContainer = Color(0xFF271800),
    background = Paper,
    onBackground = Color(0xFF1A2921),
    surface = PaperCard,
    onSurface = Color(0xFF1A2921),
    surfaceVariant = Color(0xFFE5EADF),
    onSurfaceVariant = Color(0xFF49584C),
    surfaceTint = Forest,
    outline = Color(0xFF778476),
    outlineVariant = Color(0xFFCDD3C4),
    surfaceBright = PaperCard,
    surfaceDim = Color(0xFFE7DED4),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF8F7EF),
    surfaceContainer = Color(0xFFEEEFE5),
    surfaceContainerHigh = Color(0xFFE5E9DF),
    surfaceContainerHighest = Color(0xFFDEE4D8),
    inverseSurface = Color(0xFF283D32),
    inverseOnSurface = Color(0xFFF7F0E8)
)

@Composable
fun HugoerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content
    )
}

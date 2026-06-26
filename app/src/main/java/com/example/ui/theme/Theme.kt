package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme =
  lightColorScheme(
    primary = AppleBlue,
    secondary = AppleTeal,
    tertiary = AppleGray,
    background = PureWhite,
    surface = PureWhite,
    onPrimary = PureWhite,
    onSecondary = TextDark,
    onTertiary = PureWhite,
    onBackground = TextDark,
    onSurface = TextDark,
    surfaceVariant = AppleLightGray,
    onSurfaceVariant = TextDark,
    outline = AppleMediumGray
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = false,
  dynamicColor: Boolean = false,
  content: @Composable () -> Unit,
) {
  // Always enforce the premium White Apple theme as requested
  MaterialTheme(
    colorScheme = LightColorScheme,
    typography = Typography,
    content = content
  )
}

package io.github.takusan23.komadroid.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.core.view.WindowInsetsControllerCompat

private val amoledDarkScheme = darkColorScheme(
    primary = pixelBlue,
    onPrimary = amoledBlack,
    primaryContainer = controlSurface,
    onPrimaryContainer = primaryText,
    secondary = pixelBlue,
    onSecondary = amoledBlack,
    secondaryContainer = controlSurface,
    onSecondaryContainer = primaryText,
    tertiary = pixelBlue,
    onTertiary = amoledBlack,
    tertiaryContainer = controlSurface,
    onTertiaryContainer = primaryText,
    error = pixelError,
    onError = amoledBlack,
    errorContainer = controlSurface,
    onErrorContainer = pixelError,
    background = amoledBlack,
    onBackground = primaryText,
    surface = surfaceAmoled,
    onSurface = primaryText,
    surfaceVariant = controlSurface,
    onSurfaceVariant = secondaryText,
    outline = borderDivider,
    outlineVariant = borderDivider,
    scrim = amoledBlack,
    inverseSurface = primaryText,
    inverseOnSurface = amoledBlack,
    inversePrimary = pixelBlue,
    surfaceDim = amoledBlack,
    surfaceBright = controlSurface,
    surfaceContainerLowest = amoledBlack,
    surfaceContainerLow = surfaceAmoled,
    surfaceContainer = surfaceAmoled,
    surfaceContainerHigh = controlSurface,
    surfaceContainerHighest = controlSurface
)

@Composable
fun KomaDroidTheme(
    content: @Composable () -> Unit
) {
    // システムバーをダークに（ライトアイコン）
    val context = androidx.compose.ui.platform.LocalContext.current
    LaunchedEffect(key1 = Unit) {
        if (context is android.app.Activity) {
            WindowInsetsControllerCompat(context.window, context.window.decorView).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = amoledDarkScheme,
        typography = AppTypography,
        content = content
    )
}

package danishecom.nordic.home.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = DNHMEPrimary,
    onPrimary = DNHMEOnPrimary,
    secondary = DNHMEAccent,
    onSecondary = DNHMEOnPrimary,
    tertiary = DNHMEAccent,
    background = DNHMEBackground,
    onBackground = DNHMEOnSurface,
    surface = DNHMESurface,
    onSurface = DNHMEOnSurface,
    onSurfaceVariant = DNHMEMuted,
    outline = DNHMEBorder,
    surfaceVariant = DNHMEBackground,
)

@Composable
fun ProductAppDNHMETheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

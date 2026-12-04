package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.core.i18n.ThemeMode

private val NihongoLightColorScheme = lightColorScheme(
    primary = DeepNavy,
    onPrimary = WarmIvory,
    primaryContainer = SoftNavyContainer,
    onPrimaryContainer = DeepNavy,
    secondary = RichGold,
    onSecondary = Color.White,
    secondaryContainer = SoftGoldTint,
    onSecondaryContainer = Color(0xFF4A360B),
    tertiary = JadeSuccess,
    onTertiary = Color.White,
    tertiaryContainer = JadeContainer,
    onTertiaryContainer = Color(0xFF0D3B2A),
    background = WarmIvory,
    onBackground = InkPrimary,
    surface = PurePaper,
    onSurface = InkPrimary,
    surfaceVariant = WarmAlabaster,
    onSurfaceVariant = InkSecondary,
    outline = SoftSandBorder,
    error = CrimsonError,
    onError = Color.White,
    errorContainer = CrimsonContainer,
    onErrorContainer = Color(0xFF5D1313)
)

private val NihongoDarkColorScheme = darkColorScheme(
    primary = LightNavyPrimary,
    onPrimary = LightNavyOnPrimary,
    primaryContainer = MidnightIndigo,
    onPrimaryContainer = Color(0xFFE6EEFF),
    secondary = AntiqueGold,
    onSecondary = Color(0xFF281D03),
    secondaryContainer = DarkGoldSurface,
    onSecondaryContainer = SoftGoldTint,
    tertiary = Color(0xFF6DD5AE),
    onTertiary = Color(0xFF043826),
    tertiaryContainer = Color(0xFF144232),
    onTertiaryContainer = JadeContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnBackground,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    error = Color(0xFFF28B82),
    onError = Color(0xFF5C1111),
    errorContainer = Color(0xFF4A1818),
    onErrorContainer = CrimsonContainer
)

val NihongoShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NihongoAcademyTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val useDarkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    MaterialTheme(
        colorScheme = if (useDarkTheme) NihongoDarkColorScheme else NihongoLightColorScheme,
        typography = NihongoTypography,
        shapes = NihongoShapes,
        content = content
    )
}

package com.finflow.expensetracker.presentation.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.ThemeMode

private data class Palette(
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val secondary: Color,
    val onSecondary: Color,
    val secondaryContainer: Color,
    val onSecondaryContainer: Color,
    val tertiary: Color,
    val onTertiary: Color,
    val tertiaryContainer: Color,
    val onTertiaryContainer: Color
)

private val EmeraldLight = Palette(
    primary = Navy900,
    onPrimary = Color.White,
    primaryContainer = Emerald100,
    onPrimaryContainer = Emerald600,
    secondary = Emerald500,
    onSecondary = Color.White,
    secondaryContainer = Emerald100,
    onSecondaryContainer = Emerald600,
    tertiary = Coral500,
    onTertiary = Color.White,
    tertiaryContainer = Coral100,
    onTertiaryContainer = Coral600
)

private val OceanLight = Palette(
    primary = Ocean900,
    onPrimary = Color.White,
    primaryContainer = OceanContainerLight,
    onPrimaryContainer = Ocean700,
    secondary = Ocean500,
    onSecondary = Color.White,
    secondaryContainer = Ocean100,
    onSecondaryContainer = Ocean700,
    tertiary = Teal500,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCCFBF1),
    onTertiaryContainer = Color(0xFF0F766E)
)

private val RoyalLight = Palette(
    primary = Royal900,
    onPrimary = Color.White,
    primaryContainer = Royal100,
    onPrimaryContainer = Royal700,
    secondary = Royal500,
    onSecondary = Color.White,
    secondaryContainer = Royal100,
    onSecondaryContainer = Royal700,
    tertiary = Pink500,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFCE7F3),
    onTertiaryContainer = Color(0xFFBE185D)
)

private val AmberLight = Palette(
    primary = Amber900,
    onPrimary = Color.White,
    primaryContainer = Amber100,
    onPrimaryContainer = Amber700,
    secondary = Amber600,
    onSecondary = Color.White,
    secondaryContainer = Amber100,
    onSecondaryContainer = Amber700,
    tertiary = Color(0xFFEA580C),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFFFEDD5),
    onTertiaryContainer = Color(0xFFC2410C)
)

private val EmeraldDark = Palette(
    primary = Emerald500,
    onPrimary = Navy900,
    primaryContainer = Navy700,
    onPrimaryContainer = Emerald100,
    secondary = Emerald500,
    onSecondary = Navy900,
    secondaryContainer = Navy700,
    onSecondaryContainer = Emerald100,
    tertiary = Coral500,
    onTertiary = Navy900,
    tertiaryContainer = Color(0xFF4C1D24),
    onTertiaryContainer = Coral100
)

private val OceanDark = Palette(
    primary = Sky500,
    onPrimary = Navy900,
    primaryContainer = Color(0xFF0C4A6E),
    onPrimaryContainer = Ocean100,
    secondary = Ocean500,
    onSecondary = Navy900,
    secondaryContainer = Color(0xFF0C4A6E),
    onSecondaryContainer = Ocean100,
    tertiary = Teal500,
    onTertiary = Navy900,
    tertiaryContainer = Color(0xFF134E4A),
    onTertiaryContainer = Color(0xFFCCFBF1)
)

private val RoyalDark = Palette(
    primary = Royal400,
    onPrimary = Navy900,
    primaryContainer = Color(0xFF3B1E70),
    onPrimaryContainer = Royal100,
    secondary = Royal500,
    onSecondary = Navy900,
    secondaryContainer = Color(0xFF3B1E70),
    onSecondaryContainer = Royal100,
    tertiary = Pink500,
    onTertiary = Navy900,
    tertiaryContainer = Color(0xFF500724),
    onTertiaryContainer = Color(0xFFFCE7F3)
)

private val AmberDark = Palette(
    primary = Amber300,
    onPrimary = Navy900,
    primaryContainer = Color(0xFF5B2E07),
    onPrimaryContainer = Amber100,
    secondary = Amber600,
    onSecondary = Navy900,
    secondaryContainer = Color(0xFF5B2E07),
    onSecondaryContainer = Amber100,
    tertiary = Color(0xFFFB923C),
    onTertiary = Navy900,
    tertiaryContainer = Color(0xFF7C2D12),
    onTertiaryContainer = Color(0xFFFFEDD5)
)

private fun lightScheme(palette: Palette) = lightColorScheme(
    primary = palette.primary,
    onPrimary = palette.onPrimary,
    primaryContainer = palette.primaryContainer,
    onPrimaryContainer = palette.onPrimaryContainer,
    secondary = palette.secondary,
    onSecondary = palette.onSecondary,
    secondaryContainer = palette.secondaryContainer,
    onSecondaryContainer = palette.onSecondaryContainer,
    tertiary = palette.tertiary,
    onTertiary = palette.onTertiary,
    tertiaryContainer = palette.tertiaryContainer,
    onTertiaryContainer = palette.onTertiaryContainer,
    background = Navy50,
    onBackground = Navy900,
    surface = Color.White,
    onSurface = Navy900,
    surfaceVariant = Color(0xFFEEF1F6),
    onSurfaceVariant = Navy700,
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),
    error = Coral600,
    onError = Color.White
)

private fun darkScheme(palette: Palette) = darkColorScheme(
    primary = palette.primary,
    onPrimary = palette.onPrimary,
    primaryContainer = palette.primaryContainer,
    onPrimaryContainer = palette.onPrimaryContainer,
    secondary = palette.secondary,
    onSecondary = palette.onSecondary,
    secondaryContainer = palette.secondaryContainer,
    onSecondaryContainer = palette.onSecondaryContainer,
    tertiary = palette.tertiary,
    onTertiary = palette.onTertiary,
    tertiaryContainer = palette.tertiaryContainer,
    onTertiaryContainer = palette.onTertiaryContainer,
    background = DarkBackground,
    onBackground = Color(0xFFE2E8F0),
    surface = DarkSurface,
    onSurface = Color(0xFFE2E8F0),
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFB6C2D2),
    outline = Color(0xFF475569),
    outlineVariant = Color(0xFF2A3547),
    error = Coral500,
    onError = Navy900
)

@Composable
fun FinFlowTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    appTheme: AppTheme = AppTheme.EMERALD_FINTECH,
    content: @Composable () -> Unit
) {
    val darkTheme = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }
    val palette = when (appTheme) {
        AppTheme.EMERALD_FINTECH -> if (darkTheme) EmeraldDark else EmeraldLight
        AppTheme.OCEAN_BLUE -> if (darkTheme) OceanDark else OceanLight
        AppTheme.ROYAL_PURPLE -> if (darkTheme) RoyalDark else RoyalLight
        AppTheme.AMBER_GOLD -> if (darkTheme) AmberDark else AmberLight
    }
    val colorScheme = if (darkTheme) darkScheme(palette) else lightScheme(palette)

    val view = LocalView.current
    val context = LocalContext.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (context as? Activity)?.window ?: return@SideEffect
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FinFlowTypography,
        content = content
    )
}

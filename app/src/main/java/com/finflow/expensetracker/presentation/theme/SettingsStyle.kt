package com.finflow.expensetracker.presentation.theme

import androidx.compose.ui.graphics.Color
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.CurrencyCode

/**
 * Presentation mapping for currency and theme labels and colors.
 */
object SettingsStyle {

    fun currencyLabelRes(currency: CurrencyCode): Int = when (currency) {
        CurrencyCode.EGP -> R.string.currency_egp
        CurrencyCode.USD -> R.string.currency_usd
        CurrencyCode.SAR -> R.string.currency_sar
        CurrencyCode.AED -> R.string.currency_aed
        CurrencyCode.EUR -> R.string.currency_eur
    }

    fun currencySymbolRes(currency: CurrencyCode): Int = when (currency) {
        CurrencyCode.EGP -> R.string.currency_symbol_egp
        CurrencyCode.USD -> R.string.currency_symbol_usd
        CurrencyCode.SAR -> R.string.currency_symbol_sar
        CurrencyCode.AED -> R.string.currency_symbol_aed
        CurrencyCode.EUR -> R.string.currency_symbol_eur
    }

    fun themeLabelRes(theme: AppTheme): Int = when (theme) {
        AppTheme.EMERALD_FINTECH -> R.string.theme_emerald_fintech
        AppTheme.OCEAN_BLUE -> R.string.theme_ocean_blue
        AppTheme.ROYAL_PURPLE -> R.string.theme_royal_purple
        AppTheme.AMBER_GOLD -> R.string.theme_amber_gold
    }

    fun themeSwatchColors(theme: AppTheme): List<Color> = when (theme) {
        AppTheme.EMERALD_FINTECH -> listOf(Navy900, Emerald500, Coral500)
        AppTheme.OCEAN_BLUE -> listOf(Ocean900, Ocean500, Teal500)
        AppTheme.ROYAL_PURPLE -> listOf(Royal900, Royal500, Pink500)
        AppTheme.AMBER_GOLD -> listOf(Amber900, Amber600, Amber300)
    }
}

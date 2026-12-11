package com.finflow.expensetracker.domain.model

/**
 * How the app chooses between light and dark colors.
 */
enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

/**
 * Color palettes the user can pick from.
 */
enum class AppTheme {
    EMERALD_FINTECH,
    OCEAN_BLUE,
    ROYAL_PURPLE,
    AMBER_GOLD
}

/**
 * Currencies the app can show amounts in. The code is the ISO 4217 value.
 */
enum class CurrencyCode(val code: String) {
    EGP("EGP"),
    USD("USD"),
    SAR("SAR"),
    AED("AED"),
    EUR("EUR");

    companion object {
        val DEFAULT = SAR

        fun fromCode(code: String?): CurrencyCode =
            entries.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: DEFAULT
    }
}

/**
 * Every stored user preference.
 */
data class UserSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val appTheme: AppTheme = AppTheme.EMERALD_FINTECH,
    val currencyCode: CurrencyCode = CurrencyCode.DEFAULT
)

package com.finflow.expensetracker.presentation.util

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat

/**
 * Switches the whole application between English and Arabic at runtime.
 */
object AppLanguage {

    const val ENGLISH = "en"
    const val ARABIC = "ar"

    fun current(context: Context): String {
        val appLocales = AppCompatDelegate.getApplicationLocales()
        if (!appLocales.isEmpty) {
            return appLocales.toLanguageTags().substringBefore(',').substringBefore('-')
        }
        return context.resources.configuration.locales[0]?.language ?: ENGLISH
    }

    fun isArabic(context: Context): Boolean = current(context) == ARABIC

    fun setLanguage(languageTag: String) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(languageTag))
    }

    fun toggle(context: Context) {
        setLanguage(if (isArabic(context)) ENGLISH else ARABIC)
    }
}

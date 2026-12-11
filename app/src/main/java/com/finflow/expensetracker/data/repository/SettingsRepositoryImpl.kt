package com.finflow.expensetracker.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.ThemeMode
import com.finflow.expensetracker.domain.model.UserSettings
import com.finflow.expensetracker.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : SettingsRepository {

    override val userSettings: Flow<UserSettings> = dataStore.data
        .catch { throwable ->
            if (throwable is IOException) {
                emit(emptyPreferences())
            } else {
                throw throwable
            }
        }
        .map { preferences -> preferences.toUserSettings() }

    override suspend fun updateThemeMode(mode: ThemeMode) {
        dataStore.edit { preferences -> preferences[THEME_MODE] = mode.name }
    }

    override suspend fun updateAppTheme(theme: AppTheme) {
        dataStore.edit { preferences -> preferences[APP_THEME] = theme.name }
    }

    override suspend fun updateCurrencyCode(code: String) {
        dataStore.edit { preferences -> preferences[CURRENCY_CODE] = code.uppercase() }
    }

    private fun Preferences.toUserSettings(): UserSettings = UserSettings(
        themeMode = this[THEME_MODE]
            ?.let { stored -> ThemeMode.entries.firstOrNull { it.name == stored } }
            ?: ThemeMode.SYSTEM,
        appTheme = this[APP_THEME]
            ?.let { stored -> AppTheme.entries.firstOrNull { it.name == stored } }
            ?: AppTheme.EMERALD_FINTECH,
        currencyCode = CurrencyCode.fromCode(this[CURRENCY_CODE])
    )

    private companion object {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val APP_THEME = stringPreferencesKey("app_theme")
        val CURRENCY_CODE = stringPreferencesKey("currency_code")
    }
}

package com.finflow.expensetracker.domain.repository

import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.ThemeMode
import com.finflow.expensetracker.domain.model.UserSettings
import kotlinx.coroutines.flow.Flow

/**
 * Storage contract for user preferences.
 */
interface SettingsRepository {
    val userSettings: Flow<UserSettings>

    suspend fun updateThemeMode(mode: ThemeMode)

    suspend fun updateAppTheme(theme: AppTheme)

    suspend fun updateCurrencyCode(code: String)
}

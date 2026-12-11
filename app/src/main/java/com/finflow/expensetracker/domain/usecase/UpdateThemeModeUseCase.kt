package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.ThemeMode
import com.finflow.expensetracker.domain.repository.SettingsRepository
import javax.inject.Inject

/**
 * Stores the light, dark or system appearance choice.
 */
class UpdateThemeModeUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(mode: ThemeMode) {
        repository.updateThemeMode(mode)
    }
}

package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.repository.SettingsRepository
import javax.inject.Inject

/**
 * Stores the chosen color palette.
 */
class UpdateAppThemeUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(theme: AppTheme) {
        repository.updateAppTheme(theme)
    }
}

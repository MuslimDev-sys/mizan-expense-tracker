package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.UserSettings
import com.finflow.expensetracker.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Streams the stored user preferences.
 */
class GetUserSettingsUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    operator fun invoke(): Flow<UserSettings> = repository.userSettings
}

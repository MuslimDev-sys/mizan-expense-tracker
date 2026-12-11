package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.repository.SettingsRepository
import javax.inject.Inject

/**
 * Stores the chosen currency for every amount in the app.
 */
class UpdateCurrencyUseCase @Inject constructor(
    private val repository: SettingsRepository
) {
    suspend operator fun invoke(currency: CurrencyCode) {
        repository.updateCurrencyCode(currency.code)
    }
}

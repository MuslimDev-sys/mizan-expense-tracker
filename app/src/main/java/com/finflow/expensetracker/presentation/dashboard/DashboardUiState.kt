package com.finflow.expensetracker.presentation.dashboard

import com.finflow.expensetracker.domain.model.BudgetSummary
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.Transaction

data class DashboardUiState(
    val summary: BudgetSummary = BudgetSummary(),
    val recentTransactions: List<Transaction> = emptyList(),
    val currency: CurrencyCode = CurrencyCode.DEFAULT,
    val isLoading: Boolean = true
) {
    val isEmpty: Boolean
        get() = !isLoading && summary.isEmpty && recentTransactions.isEmpty()
}

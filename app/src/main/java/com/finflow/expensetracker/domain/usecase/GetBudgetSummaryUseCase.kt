package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.BudgetSummary
import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import javax.inject.Inject

/**
 * Builds the dashboard totals from a list of transactions.
 */
class GetBudgetSummaryUseCase @Inject constructor() {

    operator fun invoke(transactions: List<Transaction>): BudgetSummary {
        var income = 0L
        var expenses = 0L
        val categoryTotals = mutableMapOf<Category, Long>()

        transactions.forEach { transaction ->
            if (transaction.type == TransactionType.INCOME) {
                income += transaction.amountCents
            } else {
                expenses += transaction.amountCents
                categoryTotals[transaction.category] =
                    (categoryTotals[transaction.category] ?: 0L) + transaction.amountCents
            }
        }

        return BudgetSummary(
            totalIncomeCents = income,
            totalExpensesCents = expenses,
            categoryTotalsCents = categoryTotals.toSortedMap().toList()
                .sortedByDescending { it.second }
                .toMap()
        )
    }
}

package com.finflow.expensetracker.domain.model

/**
 * Aggregated totals for the dashboard.
 */
data class BudgetSummary(
    val totalIncomeCents: Long = 0L,
    val totalExpensesCents: Long = 0L,
    val categoryTotalsCents: Map<Category, Long> = emptyMap()
) {
    val netBalanceCents: Long
        get() = totalIncomeCents - totalExpensesCents

    val isEmpty: Boolean
        get() = totalIncomeCents == 0L && totalExpensesCents == 0L

    /**
     * Share of the total expenses for one category, from 0f to 1f.
     */
    fun shareOfExpenses(category: Category): Float {
        if (totalExpensesCents <= 0L) return 0f
        val value = categoryTotalsCents[category] ?: 0L
        return value.toFloat() / totalExpensesCents.toFloat()
    }
}

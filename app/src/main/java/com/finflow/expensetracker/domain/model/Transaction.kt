package com.finflow.expensetracker.domain.model

/**
 * A single money movement. Amounts are stored in minor units (cents) to avoid
 * floating point rounding problems.
 */
data class Transaction(
    val id: Long = 0L,
    val amountCents: Long,
    val type: TransactionType,
    val category: Category,
    val note: String,
    val dateMillis: Long
) {
    val signedAmountCents: Long
        get() = if (type == TransactionType.INCOME) amountCents else -amountCents
}

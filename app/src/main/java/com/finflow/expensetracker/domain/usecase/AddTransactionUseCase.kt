package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.repository.TransactionRepository
import javax.inject.Inject

/**
 * Validates and stores a new transaction.
 */
class AddTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Result<Long> {
        if (transaction.amountCents <= 0L) {
            return Result.failure(IllegalArgumentException("Amount must be greater than zero"))
        }
        if (transaction.note.length > MAX_NOTE_LENGTH) {
            return Result.failure(IllegalArgumentException("Note is too long"))
        }
        return runCatching { repository.addTransaction(transaction.copy(id = 0L)) }
    }

    companion object {
        const val MAX_NOTE_LENGTH = 200
    }
}

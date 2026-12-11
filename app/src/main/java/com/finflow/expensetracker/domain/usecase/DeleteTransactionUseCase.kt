package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.repository.TransactionRepository
import javax.inject.Inject

/**
 * Removes one stored transaction.
 */
class DeleteTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) {
        if (transaction.id > 0L) {
            repository.deleteTransaction(transaction.id)
        }
    }
}

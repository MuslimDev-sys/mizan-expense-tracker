package com.finflow.expensetracker.domain.usecase

import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Streams every stored transaction, newest first.
 */
class GetTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(): Flow<List<Transaction>> = repository.observeTransactions()
}

package com.finflow.expensetracker.domain.repository

import com.finflow.expensetracker.domain.model.Transaction
import kotlinx.coroutines.flow.Flow

/**
 * Storage contract for transactions. Implementations live in the data layer.
 */
interface TransactionRepository {
    fun observeTransactions(): Flow<List<Transaction>>

    suspend fun addTransaction(transaction: Transaction): Long

    suspend fun deleteTransaction(transactionId: Long)
}

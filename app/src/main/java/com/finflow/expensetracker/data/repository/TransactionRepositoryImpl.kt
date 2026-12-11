package com.finflow.expensetracker.data.repository

import com.finflow.expensetracker.data.local.TransactionDao
import com.finflow.expensetracker.data.mapper.TransactionMapper
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepositoryImpl @Inject constructor(
    private val dao: TransactionDao
) : TransactionRepository {

    override fun observeTransactions(): Flow<List<Transaction>> =
        dao.observeAll().map(TransactionMapper::toDomain)

    override suspend fun addTransaction(transaction: Transaction): Long =
        dao.insert(TransactionMapper.toEntity(transaction))

    override suspend fun deleteTransaction(transactionId: Long) =
        dao.deleteById(transactionId)
}

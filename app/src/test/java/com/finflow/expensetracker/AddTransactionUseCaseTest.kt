package com.finflow.expensetracker

import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import com.finflow.expensetracker.domain.repository.TransactionRepository
import com.finflow.expensetracker.domain.usecase.AddTransactionUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AddTransactionUseCaseTest {

    private fun transaction(amountCents: Long, note: String = "Coffee") = Transaction(
        id = 0L,
        amountCents = amountCents,
        type = TransactionType.EXPENSE,
        category = Category.FOOD,
        note = note,
        dateMillis = 1_700_000_000_000L
    )

    @Test
    fun `saves a transaction with a positive amount`() = runTest {
        val repository = FakeTransactionRepository()
        val useCase = AddTransactionUseCase(repository)

        val result = useCase(transaction(amountCents = 1250L))

        assertTrue(result.isSuccess)
        assertEquals(1, repository.stored.size)
        assertEquals(1250L, repository.stored.first().amountCents)
        assertEquals(1L, result.getOrNull())
    }

    @Test
    fun `rejects a zero amount`() = runTest {
        val repository = FakeTransactionRepository()
        val useCase = AddTransactionUseCase(repository)

        val result = useCase(transaction(amountCents = 0L))

        assertTrue(result.isFailure)
        assertTrue(result.exceptionOrNull() is IllegalArgumentException)
        assertTrue(repository.stored.isEmpty())
    }

    @Test
    fun `rejects a negative amount`() = runTest {
        val repository = FakeTransactionRepository()
        val useCase = AddTransactionUseCase(repository)

        val result = useCase(transaction(amountCents = -500L))

        assertTrue(result.isFailure)
        assertTrue(repository.stored.isEmpty())
    }

    @Test
    fun `rejects a note longer than the maximum`() = runTest {
        val repository = FakeTransactionRepository()
        val useCase = AddTransactionUseCase(repository)

        val result = useCase(
            transaction(
                amountCents = 1000L,
                note = "n".repeat(AddTransactionUseCase.MAX_NOTE_LENGTH + 1)
            )
        )

        assertTrue(result.isFailure)
        assertTrue(repository.stored.isEmpty())
    }

    @Test
    fun `stores the transaction with a generated id`() = runTest {
        val repository = FakeTransactionRepository()
        val useCase = AddTransactionUseCase(repository)

        useCase(transaction(amountCents = 4200L).copy(id = 99L))

        assertEquals(0L, repository.stored.single().id)
    }

    private class FakeTransactionRepository : TransactionRepository {
        val stored = mutableListOf<Transaction>()

        override fun observeTransactions(): Flow<List<Transaction>> = flowOf(stored)

        override suspend fun addTransaction(transaction: Transaction): Long {
            stored.add(transaction)
            return stored.size.toLong()
        }

        override suspend fun deleteTransaction(transactionId: Long) {
            stored.removeAll { it.id == transactionId }
        }
    }
}

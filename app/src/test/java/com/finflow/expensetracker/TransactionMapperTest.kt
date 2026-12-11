package com.finflow.expensetracker

import com.finflow.expensetracker.data.local.TransactionEntity
import com.finflow.expensetracker.data.mapper.TransactionMapper
import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import org.junit.Assert.assertEquals
import org.junit.Test

class TransactionMapperTest {

    private val domain = Transaction(
        id = 7L,
        amountCents = 12_345L,
        type = TransactionType.INCOME,
        category = Category.SALARY,
        note = "Monthly salary",
        dateMillis = 1_700_000_000_000L
    )

    private val entity = TransactionEntity(
        id = 7L,
        amountCents = 12_345L,
        type = TransactionType.INCOME,
        category = Category.SALARY,
        note = "Monthly salary",
        dateMillis = 1_700_000_000_000L
    )

    @Test
    fun `maps entity to domain`() {
        val result = TransactionMapper.toDomain(entity)

        assertEquals(domain, result)
        assertEquals(TransactionType.INCOME, result.type)
        assertEquals(Category.SALARY, result.category)
    }

    @Test
    fun `maps domain to entity`() {
        val result = TransactionMapper.toEntity(domain)

        assertEquals(entity, result)
        assertEquals(12_345L, result.amountCents)
        assertEquals(1_700_000_000_000L, result.dateMillis)
    }

    @Test
    fun `maps a list of entities to domain`() {
        val second = entity.copy(id = 8L, type = TransactionType.EXPENSE, category = Category.FOOD)
        val result = TransactionMapper.toDomain(listOf(entity, second))

        assertEquals(2, result.size)
        assertEquals(7L, result[0].id)
        assertEquals(TransactionType.EXPENSE, result[1].type)
        assertEquals(Category.FOOD, result[1].category)
    }

    @Test
    fun `round trip keeps every field`() {
        val restored = TransactionMapper.toDomain(TransactionMapper.toEntity(domain))

        assertEquals(domain, restored)
    }
}

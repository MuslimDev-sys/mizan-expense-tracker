package com.finflow.expensetracker

import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import com.finflow.expensetracker.domain.usecase.GetBudgetSummaryUseCase
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetBudgetSummaryUseCaseTest {

    private val useCase = GetBudgetSummaryUseCase()

    private fun income(amount: Long, category: Category = Category.SALARY) = Transaction(
        amountCents = amount,
        type = TransactionType.INCOME,
        category = category,
        note = "Income",
        dateMillis = 1_700_000_000_000L
    )

    private fun expense(amount: Long, category: Category) = Transaction(
        amountCents = amount,
        type = TransactionType.EXPENSE,
        category = category,
        note = "Expense",
        dateMillis = 1_700_000_100_000L
    )

    @Test
    fun `empty list gives a zero summary`() {
        val summary = useCase(emptyList())

        assertEquals(0L, summary.totalIncomeCents)
        assertEquals(0L, summary.totalExpensesCents)
        assertEquals(0L, summary.netBalanceCents)
        assertTrue(summary.categoryTotalsCents.isEmpty())
        assertTrue(summary.isEmpty)
    }

    @Test
    fun `calculates income, expenses and net balance`() {
        val transactions = listOf(
            income(750_000L),
            income(50_000L, Category.FREELANCE),
            expense(12_500L, Category.FOOD),
            expense(3_000L, Category.TRANSPORT)
        )

        val summary = useCase(transactions)

        assertEquals(800_000L, summary.totalIncomeCents)
        assertEquals(15_500L, summary.totalExpensesCents)
        assertEquals(784_500L, summary.netBalanceCents)
        assertEquals(false, summary.isEmpty)
    }

    @Test
    fun `groups expense amounts by category`() {
        val transactions = listOf(
            expense(10_000L, Category.FOOD),
            expense(2_500L, Category.FOOD),
            expense(7_000L, Category.BILLS),
            income(100_000L, Category.SALARY)
        )

        val summary = useCase(transactions)

        assertEquals(12_500L, summary.categoryTotalsCents[Category.FOOD])
        assertEquals(7_000L, summary.categoryTotalsCents[Category.BILLS])
        assertEquals(2, summary.categoryTotalsCents.size)
        assertEquals(null, summary.categoryTotalsCents[Category.SALARY])
    }

    @Test
    fun `negative net balance when expenses are higher`() {
        val summary = useCase(listOf(expense(5_000L, Category.SHOPPING), income(1_000L)))

        assertEquals(-4_000L, summary.netBalanceCents)
    }

    @Test
    fun `category share is relative to total expenses`() {
        val summary = useCase(
            listOf(
                expense(7_500L, Category.FOOD),
                expense(2_500L, Category.BILLS)
            )
        )

        assertEquals(0.75f, summary.shareOfExpenses(Category.FOOD), 0.0001f)
        assertEquals(0.25f, summary.shareOfExpenses(Category.BILLS), 0.0001f)
        assertEquals(0f, summary.shareOfExpenses(Category.GIFT), 0.0001f)
    }
}

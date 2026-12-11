package com.finflow.expensetracker

import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.presentation.add_transaction.AddTransactionViewModel
import com.finflow.expensetracker.presentation.util.AmountFormatter
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Locale

class CurrencyFormattingTest {

    @Test
    fun `formats cents with two decimals and grouping`() {
        assertEquals("1,234.56", AmountFormatter.formatDecimal(123_456L, Locale.US))
        assertEquals("0.00", AmountFormatter.formatDecimal(0L, Locale.US))
        assertEquals("0.05", AmountFormatter.formatDecimal(5L, Locale.US))
        assertEquals("1,000,000.00", AmountFormatter.formatDecimal(100_000_000L, Locale.US))
    }

    @Test
    fun `every currency code has a three letter code`() {
        CurrencyCode.entries.forEach { currency ->
            assertEquals(3, currency.code.length)
        }
    }

    @Test
    fun `default currency is SAR`() {
        assertEquals(CurrencyCode.SAR, CurrencyCode.DEFAULT)
        assertEquals(5, CurrencyCode.entries.size)
    }

    @Test
    fun `parses typed amounts into cents`() {
        assertEquals(1234L, AddTransactionViewModel.parseAmountToCents("12.34"))
        assertEquals(1234L, AddTransactionViewModel.parseAmountToCents("12,34"))
        assertEquals(1000L, AddTransactionViewModel.parseAmountToCents("10"))
        assertEquals(0L, AddTransactionViewModel.parseAmountToCents("0"))
        assertNull(AddTransactionViewModel.parseAmountToCents("abc"))
        assertNull(AddTransactionViewModel.parseAmountToCents(""))
    }
}

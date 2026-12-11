package com.finflow.expensetracker.presentation.util

import android.content.Context
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.presentation.theme.SettingsStyle
import java.math.BigDecimal
import java.text.NumberFormat
import java.util.Locale

/**
 * Formats minor units (cents) for display, using the locale and currency of the app.
 */
object AmountFormatter {

    fun format(
        context: Context,
        cents: Long,
        currency: CurrencyCode = CurrencyCode.DEFAULT,
        withSymbol: Boolean = true
    ): String {
        val amount = formatDecimal(cents, context.resources.configuration.locales[0])
        return if (withSymbol) {
            val symbol = context.getString(SettingsStyle.currencySymbolRes(currency))
            context.getString(R.string.amount_format, amount, symbol)
        } else {
            amount
        }
    }

    fun formatSigned(
        context: Context,
        cents: Long,
        isIncome: Boolean,
        currency: CurrencyCode = CurrencyCode.DEFAULT
    ): String {
        val prefix = context.getString(
            if (isIncome) R.string.amount_prefix_income else R.string.amount_prefix_expense
        )
        return prefix + format(context, kotlin.math.abs(cents), currency)
    }

    /**
     * Pure number formatting, so it can be unit tested without the Android framework.
     */
    fun formatDecimal(cents: Long, locale: Locale): String {
        val formatter = NumberFormat.getNumberInstance(locale).apply {
            minimumFractionDigits = 2
            maximumFractionDigits = 2
        }
        return formatter.format(BigDecimal.valueOf(cents, 2))
    }
}

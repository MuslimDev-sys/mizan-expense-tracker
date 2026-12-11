package com.finflow.expensetracker.presentation.util

import android.content.Context
import java.text.DateFormat
import java.util.Date

/**
 * Locale-aware, short date text for transaction rows.
 */
object DateFormatter {

    fun format(context: Context, dateMillis: Long): String {
        val locale = context.resources.configuration.locales[0] ?: java.util.Locale.getDefault()
        val formatter = DateFormat.getDateInstance(DateFormat.MEDIUM, locale)
        return formatter.format(Date(dateMillis))
    }
}

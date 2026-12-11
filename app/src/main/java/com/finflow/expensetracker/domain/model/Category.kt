package com.finflow.expensetracker.domain.model

/**
 * Expense and income categories.
 *
 * [iconKey] is a stable identifier that the presentation layer maps to an icon and
 * a localized label, so the domain layer stays free of Android framework types.
 */
enum class Category(
    val iconKey: String,
    val isIncomeCategory: Boolean
) {
    FOOD("food", false),
    TRANSPORT("transport", false),
    SHOPPING("shopping", false),
    BILLS("bills", false),
    HEALTH("health", false),
    ENTERTAINMENT("entertainment", false),
    EDUCATION("education", false),
    SALARY("salary", true),
    FREELANCE("freelance", true),
    INVESTMENT("investment", true),
    GIFT("gift", false),
    OTHER("other", false);

    companion object {
        fun forType(type: TransactionType): List<Category> =
            entries.filter {
                if (type == TransactionType.INCOME) it.isIncomeCategory else !it.isIncomeCategory
            }
    }
}

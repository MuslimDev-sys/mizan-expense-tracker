package com.finflow.expensetracker.presentation.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.Paid
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Work
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.Category

/**
 * Presentation-side mapping for domain categories.
 */
object CategoryStyle {

    fun labelRes(category: Category): Int = when (category) {
        Category.FOOD -> R.string.category_food
        Category.TRANSPORT -> R.string.category_transport
        Category.SHOPPING -> R.string.category_shopping
        Category.BILLS -> R.string.category_bills
        Category.HEALTH -> R.string.category_health
        Category.ENTERTAINMENT -> R.string.category_entertainment
        Category.EDUCATION -> R.string.category_education
        Category.SALARY -> R.string.category_salary
        Category.FREELANCE -> R.string.category_freelance
        Category.INVESTMENT -> R.string.category_investment
        Category.GIFT -> R.string.category_gift
        Category.OTHER -> R.string.category_other
    }

    fun icon(category: Category): ImageVector = when (category) {
        Category.FOOD -> Icons.Filled.Restaurant
        Category.TRANSPORT -> Icons.Filled.DirectionsBus
        Category.SHOPPING -> Icons.Filled.ShoppingBag
        Category.BILLS -> Icons.Filled.Receipt
        Category.HEALTH -> Icons.Filled.Spa
        Category.ENTERTAINMENT -> Icons.Filled.Movie
        Category.EDUCATION -> Icons.AutoMirrored.Filled.MenuBook
        Category.SALARY -> Icons.Filled.Paid
        Category.FREELANCE -> Icons.Filled.Work
        Category.INVESTMENT -> Icons.AutoMirrored.Filled.ShowChart
        Category.GIFT -> Icons.Filled.CardGiftcard
        Category.OTHER -> Icons.Filled.Category
    }

    fun color(category: Category): Color = when (category) {
        Category.FOOD -> Amber500
        Category.TRANSPORT -> Sky500
        Category.SHOPPING -> Violet500
        Category.BILLS -> Indigo500
        Category.HEALTH -> Teal500
        Category.ENTERTAINMENT -> Pink500
        Category.EDUCATION -> Lime500
        Category.SALARY -> Emerald500
        Category.FREELANCE -> Rose500
        Category.INVESTMENT -> Emerald600
        Category.GIFT -> Rose500
        Category.OTHER -> Navy700
    }
}

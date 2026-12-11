package com.finflow.expensetracker.presentation.navigation

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ReceiptLong
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SpaceDashboard
import androidx.compose.ui.graphics.vector.ImageVector
import com.finflow.expensetracker.R

sealed class Screen(
    val route: String,
    @StringRes val labelRes: Int,
    val icon: ImageVector
) {
    data object Dashboard : Screen(
        route = "dashboard",
        labelRes = R.string.tab_dashboard,
        icon = Icons.Filled.SpaceDashboard
    )

    data object Transactions : Screen(
        route = "transactions",
        labelRes = R.string.tab_transactions,
        icon = Icons.AutoMirrored.Filled.ReceiptLong
    )

    data object Settings : Screen(
        route = "settings",
        labelRes = R.string.tab_settings,
        icon = Icons.Filled.Settings
    )

    data object AddTransaction : Screen(
        route = "add_transaction",
        labelRes = R.string.add_transaction_title,
        icon = Icons.Filled.SpaceDashboard
    )
}

val bottomBarScreens = listOf(Screen.Dashboard, Screen.Transactions, Screen.Settings)

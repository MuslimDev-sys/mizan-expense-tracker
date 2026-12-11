package com.finflow.expensetracker.presentation.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Wallet
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.presentation.components.BalanceCard
import com.finflow.expensetracker.presentation.components.CategoryBreakdownChart
import com.finflow.expensetracker.presentation.components.DeleteConfirmationDialog
import com.finflow.expensetracker.presentation.components.EmptyState
import com.finflow.expensetracker.presentation.components.FinFlowTopBar
import com.finflow.expensetracker.presentation.components.TransactionItem

@Composable
fun DashboardScreen(
    onSeeAll: () -> Unit,
    onShowMessage: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var pendingDelete by remember { mutableStateOf<Transaction?>(null) }

    LaunchedEffect(viewModel) {
        viewModel.deleted.collect { onShowMessage(R.string.transaction_deleted) }
    }

    Column(modifier = modifier.fillMaxSize()) {
        FinFlowTopBar(title = stringResource(R.string.dashboard_title))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                BalanceCard(
                    totalBalanceCents = uiState.summary.netBalanceCents,
                    totalIncomeCents = uiState.summary.totalIncomeCents,
                    totalExpensesCents = uiState.summary.totalExpensesCents,
                    currency = uiState.currency
                )
            }

            item {
                CategoryBreakdownChart(
                    summary = uiState.summary,
                    currency = uiState.currency
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.recent_transactions),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onSeeAll) {
                        Text(text = stringResource(R.string.see_all))
                    }
                }
            }

            if (uiState.isEmpty) {
                item {
                    EmptyState(
                        icon = Icons.Outlined.Wallet,
                        title = stringResource(R.string.dashboard_empty_title),
                        message = stringResource(R.string.dashboard_empty_message)
                    )
                }
            } else {
                items(items = uiState.recentTransactions, key = { it.id }) { transaction ->
                    TransactionItem(
                        transaction = transaction,
                        currency = uiState.currency,
                        onDelete = { pendingDelete = it }
                    )
                }
            }
        }
    }

    pendingDelete?.let { transaction ->
        DeleteConfirmationDialog(
            onConfirm = {
                viewModel.onDeleteTransaction(transaction)
                pendingDelete = null
            },
            onDismiss = { pendingDelete = null }
        )
    }
}

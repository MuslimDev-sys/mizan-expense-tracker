package com.finflow.expensetracker.presentation.transactions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.presentation.components.DeleteConfirmationDialog
import com.finflow.expensetracker.presentation.components.EmptyState
import com.finflow.expensetracker.presentation.components.FinFlowTopBar
import com.finflow.expensetracker.presentation.components.TransactionItem

@Composable
fun TransactionsScreen(
    onShowMessage: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: TransactionsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var pendingDelete by remember { mutableStateOf<Transaction?>(null) }

    LaunchedEffect(viewModel) {
        viewModel.deleted.collect { onShowMessage(R.string.transaction_deleted) }
    }

    Column(modifier = modifier.fillMaxSize()) {
        FinFlowTopBar(title = stringResource(R.string.transactions_title))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = uiState.query,
                onValueChange = viewModel::onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(text = stringResource(R.string.search_hint)) },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null
                    )
                },
                singleLine = true,
                shape = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(
                    selected = uiState.filter == TransactionFilter.ALL,
                    onClick = { viewModel.onFilterChange(TransactionFilter.ALL) },
                    label = { Text(text = stringResource(R.string.filter_all)) }
                )
                FilterChip(
                    selected = uiState.filter == TransactionFilter.INCOME,
                    onClick = { viewModel.onFilterChange(TransactionFilter.INCOME) },
                    label = { Text(text = stringResource(R.string.filter_income)) }
                )
                FilterChip(
                    selected = uiState.filter == TransactionFilter.EXPENSE,
                    onClick = { viewModel.onFilterChange(TransactionFilter.EXPENSE) },
                    label = { Text(text = stringResource(R.string.filter_expense)) }
                )
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (uiState.hasNoData) {
                item {
                    EmptyState(
                        icon = Icons.AutoMirrored.Outlined.ReceiptLong,
                        title = stringResource(R.string.transactions_empty_title),
                        message = stringResource(R.string.transactions_empty_message)
                    )
                }
            } else if (uiState.transactions.isEmpty()) {
                item {
                    EmptyState(
                        icon = Icons.Outlined.SearchOff,
                        title = stringResource(R.string.search_empty_title),
                        message = stringResource(R.string.search_empty_message)
                    )
                }
            } else {
                items(items = uiState.transactions, key = { it.id }) { transaction ->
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

package com.finflow.expensetracker.presentation.transactions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import com.finflow.expensetracker.domain.usecase.DeleteTransactionUseCase
import com.finflow.expensetracker.domain.usecase.GetTransactionsUseCase
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class TransactionFilter {
    ALL,
    INCOME,
    EXPENSE
}

data class TransactionsUiState(
    val transactions: List<Transaction> = emptyList(),
    val filter: TransactionFilter = TransactionFilter.ALL,
    val query: String = "",
    val currency: CurrencyCode = CurrencyCode.DEFAULT,
    val isLoading: Boolean = true
) {
    val hasNoData: Boolean
        get() = !isLoading && transactions.isEmpty() && query.isBlank() && filter == TransactionFilter.ALL
}

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    getTransactions: GetTransactionsUseCase,
    getSettings: GetUserSettingsUseCase,
    private val deleteTransaction: DeleteTransactionUseCase
) : ViewModel() {

    private val filter = MutableStateFlow(TransactionFilter.ALL)
    private val query = MutableStateFlow("")

    val uiState: StateFlow<TransactionsUiState> =
        combine(
            getTransactions(),
            filter,
            query,
            getSettings()
        ) { transactions, currentFilter, currentQuery, settings ->
            val filtered = transactions.filter { transaction ->
                val matchesFilter = when (currentFilter) {
                    TransactionFilter.ALL -> true
                    TransactionFilter.INCOME -> transaction.type == TransactionType.INCOME
                    TransactionFilter.EXPENSE -> transaction.type == TransactionType.EXPENSE
                }
                val matchesQuery = currentQuery.isBlank() ||
                    transaction.note.contains(currentQuery, ignoreCase = true) ||
                    transaction.category.name.contains(currentQuery, ignoreCase = true)
                matchesFilter && matchesQuery
            }
            TransactionsUiState(
                transactions = filtered,
                filter = currentFilter,
                query = currentQuery,
                currency = settings.currencyCode,
                isLoading = false
            )
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = TransactionsUiState()
        )

    private val _deleted = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val deleted: SharedFlow<Unit> = _deleted.asSharedFlow()

    fun onFilterChange(newFilter: TransactionFilter) {
        filter.value = newFilter
    }

    fun onQueryChange(newQuery: String) {
        query.value = newQuery
    }

    fun onDeleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            deleteTransaction(transaction)
            _deleted.emit(Unit)
        }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

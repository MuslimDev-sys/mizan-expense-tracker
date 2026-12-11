package com.finflow.expensetracker.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.usecase.DeleteTransactionUseCase
import com.finflow.expensetracker.domain.usecase.GetBudgetSummaryUseCase
import com.finflow.expensetracker.domain.usecase.GetTransactionsUseCase
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    getTransactions: GetTransactionsUseCase,
    getSettings: GetUserSettingsUseCase,
    private val getBudgetSummary: GetBudgetSummaryUseCase,
    private val deleteTransaction: DeleteTransactionUseCase
) : ViewModel() {

    val uiState = combine(
        getTransactions(),
        getSettings()
    ) { transactions, settings ->
        DashboardUiState(
            summary = getBudgetSummary(transactions),
            recentTransactions = transactions.take(RECENT_LIMIT),
            currency = settings.currencyCode,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
        initialValue = DashboardUiState()
    )

    private val _deleted = MutableSharedFlow<Unit>(extraBufferCapacity = 1)
    val deleted: SharedFlow<Unit> = _deleted.asSharedFlow()

    fun onDeleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            deleteTransaction(transaction)
            _deleted.emit(Unit)
        }
    }

    private companion object {
        const val RECENT_LIMIT = 5
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

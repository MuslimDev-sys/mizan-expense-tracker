package com.finflow.expensetracker.presentation.add_transaction

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finflow.expensetracker.R
import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.Transaction
import com.finflow.expensetracker.domain.model.TransactionType
import com.finflow.expensetracker.domain.usecase.AddTransactionUseCase
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.math.BigDecimal
import java.math.RoundingMode
import javax.inject.Inject

data class AddTransactionUiState(
    val amountText: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val category: Category = Category.FOOD,
    val note: String = "",
    @StringRes val messageRes: Int? = null,
    val isSaving: Boolean = false
) {
    val availableCategories: List<Category>
        get() = Category.forType(type)

    val canSave: Boolean
        get() = !isSaving && amountText.isNotBlank()
}

@HiltViewModel
class AddTransactionViewModel @Inject constructor(
    addTransaction: AddTransactionUseCase,
    getSettings: GetUserSettingsUseCase
) : ViewModel() {

    private val addTransactionUseCase = addTransaction

    val currency: StateFlow<CurrencyCode> = getSettings()
        .map { it.currencyCode }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = CurrencyCode.DEFAULT
        )


    private val _uiState = MutableStateFlow(AddTransactionUiState())
    val uiState: StateFlow<AddTransactionUiState> = _uiState.asStateFlow()

    private val _saved = Channel<Unit>(Channel.BUFFERED)
    val saved = _saved.receiveAsFlow()

    fun onAmountChange(value: String) {
        val sanitized = value.filter { it.isDigit() || it == '.' || it == ',' }.take(MAX_AMOUNT_LENGTH)
        _uiState.value = _uiState.value.copy(amountText = sanitized, messageRes = null)
    }

    fun onTypeChange(type: TransactionType) {
        val state = _uiState.value
        if (state.type == type) return
        _uiState.value = state.copy(
            type = type,
            category = Category.forType(type).first()
        )
    }

    fun onCategorySelected(category: Category) {
        _uiState.value = _uiState.value.copy(category = category)
    }

    fun onNoteChange(note: String) {
        _uiState.value = _uiState.value.copy(note = note.take(AddTransactionUseCase.MAX_NOTE_LENGTH))
    }

    fun selectCategoryByIndex(index: Int) {
        val categories = _uiState.value.availableCategories
        if (index in categories.indices) {
            onCategorySelected(categories[index])
        }
    }

    fun onSave() {
        val state = _uiState.value
        if (state.isSaving) return

        val amountCents = parseAmountToCents(state.amountText)
        if (amountCents == null || amountCents <= 0L) {
            _uiState.value = state.copy(messageRes = R.string.error_positive_amount)
            return
        }

        _uiState.value = state.copy(isSaving = true, messageRes = null)
        viewModelScope.launch {
            val transaction = Transaction(
                amountCents = amountCents,
                type = state.type,
                category = state.category,
                note = state.note.trim(),
                dateMillis = System.currentTimeMillis()
            )
            addTransactionUseCase(transaction)
                .onSuccess {
                    _uiState.value = AddTransactionUiState()
                    _saved.send(Unit)
                }
                .onFailure {
                    _uiState.value = _uiState.value.copy(
                        isSaving = false,
                        messageRes = R.string.error_save_failed
                    )
                }
        }
    }

    companion object {
        private const val MAX_AMOUNT_LENGTH = 12
        private const val STOP_TIMEOUT_MILLIS = 5_000L

        fun parseAmountToCents(text: String): Long? {
            val normalized = text.trim().replace(',', '.')
            if (normalized.isEmpty()) return null
            val value = normalized.toBigDecimalOrNull() ?: return null
            return runCatching {
                value.setScale(2, RoundingMode.HALF_UP)
                    .movePointRight(2)
                    .longValueExact()
            }.getOrElse { null }
        }

        fun formatCents(cents: Long): String =
            BigDecimal.valueOf(cents, 2).stripTrailingZeros().toPlainString()
    }
}

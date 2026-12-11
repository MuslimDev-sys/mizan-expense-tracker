package com.finflow.expensetracker.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.ThemeMode
import com.finflow.expensetracker.domain.model.UserSettings
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import com.finflow.expensetracker.domain.usecase.UpdateAppThemeUseCase
import com.finflow.expensetracker.domain.usecase.UpdateCurrencyUseCase
import com.finflow.expensetracker.domain.usecase.UpdateThemeModeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    getUserSettings: GetUserSettingsUseCase,
    private val updateThemeMode: UpdateThemeModeUseCase,
    private val updateAppTheme: UpdateAppThemeUseCase,
    private val updateCurrency: UpdateCurrencyUseCase
) : ViewModel() {

    val uiState: StateFlow<UserSettings> = getUserSettings()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
            initialValue = UserSettings()
        )

    fun onThemeModeSelected(mode: ThemeMode) {
        viewModelScope.launch { updateThemeMode(mode) }
    }

    fun onAppThemeSelected(theme: AppTheme) {
        viewModelScope.launch { updateAppTheme(theme) }
    }

    fun onCurrencySelected(currency: CurrencyCode) {
        viewModelScope.launch { updateCurrency(currency) }
    }

    private companion object {
        const val STOP_TIMEOUT_MILLIS = 5_000L
    }
}

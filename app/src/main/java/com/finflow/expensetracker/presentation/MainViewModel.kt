package com.finflow.expensetracker.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.finflow.expensetracker.domain.model.UserSettings
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * Supplies the theme and currency choices to the activity.
 */
@HiltViewModel
class MainViewModel @Inject constructor(
    getUserSettings: GetUserSettingsUseCase
) : ViewModel() {

    val uiState: StateFlow<UserSettings> = getUserSettings()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = UserSettings()
        )
}

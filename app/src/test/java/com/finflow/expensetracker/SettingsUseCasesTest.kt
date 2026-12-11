package com.finflow.expensetracker

import com.finflow.expensetracker.domain.model.AppTheme
import com.finflow.expensetracker.domain.model.CurrencyCode
import com.finflow.expensetracker.domain.model.ThemeMode
import com.finflow.expensetracker.domain.model.UserSettings
import com.finflow.expensetracker.domain.repository.SettingsRepository
import com.finflow.expensetracker.domain.usecase.GetUserSettingsUseCase
import com.finflow.expensetracker.domain.usecase.UpdateAppThemeUseCase
import com.finflow.expensetracker.domain.usecase.UpdateCurrencyUseCase
import com.finflow.expensetracker.domain.usecase.UpdateThemeModeUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class SettingsUseCasesTest {

    private val defaultSettings = UserSettings(
        themeMode = ThemeMode.SYSTEM,
        appTheme = AppTheme.EMERALD_FINTECH,
        currencyCode = CurrencyCode.SAR
    )

    @Test
    fun `get settings streams the stored values`() = runTest {
        val repository = FakeSettingsRepository(defaultSettings)
        val useCase = GetUserSettingsUseCase(repository)

        val result = useCase().first()

        assertEquals(ThemeMode.SYSTEM, result.themeMode)
        assertEquals(AppTheme.EMERALD_FINTECH, result.appTheme)
        assertEquals(CurrencyCode.SAR, result.currencyCode)
    }

    @Test
    fun `get settings emits new values after an update`() = runTest {
        val repository = FakeSettingsRepository(defaultSettings)
        val useCase = GetUserSettingsUseCase(repository)

        repository.updateThemeMode(ThemeMode.DARK)

        assertEquals(ThemeMode.DARK, useCase().first().themeMode)
    }

    @Test
    fun `update theme mode stores the mode`() = runTest {
        val repository = FakeSettingsRepository(defaultSettings)
        val useCase = UpdateThemeModeUseCase(repository)

        useCase(ThemeMode.LIGHT)

        assertEquals(ThemeMode.LIGHT, repository.lastThemeMode)
        assertEquals(ThemeMode.LIGHT, repository.settings.first().themeMode)
    }

    @Test
    fun `update app theme stores the palette`() = runTest {
        val repository = FakeSettingsRepository(defaultSettings)
        val useCase = UpdateAppThemeUseCase(repository)

        useCase(AppTheme.OCEAN_BLUE)

        assertEquals(AppTheme.OCEAN_BLUE, repository.lastAppTheme)
        assertEquals(AppTheme.OCEAN_BLUE, repository.settings.first().appTheme)
    }

    @Test
    fun `update currency stores the currency code`() = runTest {
        val repository = FakeSettingsRepository(defaultSettings)
        val useCase = UpdateCurrencyUseCase(repository)

        useCase(CurrencyCode.EGP)

        assertEquals("EGP", repository.lastCurrencyCode)
        assertEquals(CurrencyCode.EGP, repository.settings.first().currencyCode)
    }

    @Test
    fun `currency codes map from text and fall back to the default`() {
        assertEquals(CurrencyCode.USD, CurrencyCode.fromCode("USD"))
        assertEquals(CurrencyCode.EUR, CurrencyCode.fromCode("eur"))
        assertEquals(CurrencyCode.DEFAULT, CurrencyCode.fromCode("XYZ"))
        assertEquals(CurrencyCode.DEFAULT, CurrencyCode.fromCode(null))
    }

    private class FakeSettingsRepository(initial: UserSettings) : SettingsRepository {
        val settings = MutableStateFlow(initial)
        private val state = settings
        var lastThemeMode: ThemeMode? = null
        var lastAppTheme: AppTheme? = null
        var lastCurrencyCode: String? = null

        override val userSettings: Flow<UserSettings> = state

        override suspend fun updateThemeMode(mode: ThemeMode) {
            lastThemeMode = mode
            state.value = state.value.copy(themeMode = mode)
        }

        override suspend fun updateAppTheme(theme: AppTheme) {
            lastAppTheme = theme
            state.value = state.value.copy(appTheme = theme)
        }

        override suspend fun updateCurrencyCode(code: String) {
            lastCurrencyCode = code
            state.value = state.value.copy(currencyCode = CurrencyCode.fromCode(code))
        }
    }
}

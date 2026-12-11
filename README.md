# Mizan — Expense &amp; Budget Tracker

[![Android CI](https://github.com/MuslimDev-sys/mizan-expense-tracker/actions/workflows/android-ci.yml/badge.svg)](https://github.com/MuslimDev-sys/mizan-expense-tracker/actions/workflows/android-ci.yml)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Room](https://img.shields.io/badge/Room-2.8-3DDC84?logo=android&logoColor=white)](https://developer.android.com/training/data-storage/room)
[![DataStore](https://img.shields.io/badge/DataStore-Preferences-3DDC84?logo=android&logoColor=white)](https://developer.android.com/topic/libraries/architecture/datastore)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

A native Android app to track income and expenses, watch the running balance, and see where the money goes.
It is built with Kotlin, Jetpack Compose and Material 3, stores records in Room and preferences in DataStore, and supports English and Arabic with a full right-to-left layout.

## Screenshots

| Dashboard (English) | Dashboard (Arabic, RTL) | Add transaction | Settings |
| --- | --- | --- | --- |
| ![Dashboard in English](assets/screenshots/dashboard_en.png) | ![Dashboard in Arabic](assets/screenshots/dashboard_ar_rtl.png) | ![Add transaction](assets/screenshots/add_transaction.png) | ![Settings](assets/screenshots/settings_screen.png) |

## Features

- **Balance overview** — total balance, total income and total expenses in one card.
- **Category breakdown** — a donut chart drawn with Compose `Canvas`, so there is no chart dependency.
- **Transaction list** — searchable, filterable by All / Income / Expense, with delete confirmation.
- **Add transaction** — amount validation, income/expense segmented control, category grid and a note.
- **Multi-theme** — four Material 3 palettes: Emerald, Ocean Blue, Royal Purple and Amber Gold. A preview swatch shows each one, and the choice applies in one tap.
- **Dark mode** — System, Light or Dark, applied instantly across the app.
- **Multi-currency** — EGP, USD, SAR, AED or EUR. Every amount, chart legend and input label updates at once.
- **Settings** — one screen for language, currency, appearance and theme, stored with Jetpack DataStore.
- **Bilingual and RTL** — English and Arabic strings, `supportsRtl`, and an in-app `EN / عربي` toggle that switches the whole app at runtime.
- **Offline first** — records live in a local Room database, preferences in DataStore, and the UI reads Kotlin `Flow`s.

## Architecture

The project follows Clean Architecture with three layers and a strict dependency direction: `presentation → domain ← data`.

```
com.finflow.expensetracker
├── di/                    Hilt modules (database, settings DataStore, repository bindings)
├── domain/                Pure Kotlin — no Android, Room or DataStore imports
│   ├── model/             Transaction, TransactionType, Category, BudgetSummary, UserSettings
│   ├── repository/        TransactionRepository, SettingsRepository
│   └── usecase/           GetTransactions, AddTransaction, DeleteTransaction, GetBudgetSummary,
│                          GetUserSettings, UpdateThemeMode, UpdateAppTheme, UpdateCurrency
├── data/
│   ├── local/             ExpenseDatabase, TransactionDao, TransactionEntity, Converters, SettingsDataStore
│   ├── mapper/            TransactionMapper (entity ↔ domain)
│   └── repository/        TransactionRepositoryImpl, SettingsRepositoryImpl
└── presentation/
    ├── theme/             Color, Type, Theme (4 palettes), CategoryStyle, SettingsStyle
    ├── navigation/        Screen, NavGraph (3 tabs + FAB)
    ├── components/        BalanceCard, CategoryBreakdownChart, TransactionItem, EmptyState, ...
    ├── dashboard/         DashboardScreen, DashboardViewModel, DashboardUiState
    ├── transactions/      TransactionsScreen, TransactionsViewModel
    ├── add_transaction/   AddTransactionScreen, AddTransactionViewModel
    └── settings/          SettingsScreen, SettingsViewModel
```

Each ViewModel talks only to use cases, and each use case talks only to a repository interface.
Settings are stored behind `SettingsRepository`, so the presentation layer never sees DataStore.
Amounts are stored in minor units (cents) so money math stays exact.

## Tech stack

| Area | Choice |
| --- | --- |
| Language | Kotlin 2.2 |
| UI | Jetpack Compose, Material 3 |
| Architecture | Clean Architecture, MVVM, use cases |
| DI | Hilt (KSP) |
| Persistence | Room (KSP) and DataStore Preferences |
| Async | Kotlin Coroutines, Flow |
| Navigation | Navigation Compose |
| Localization | `strings.xml` (en, ar), `AppCompatDelegate` app locales, `locales_config.xml` |
| Testing | JUnit 4, kotlinx-coroutines-test |
| Build | Gradle 8.14, AGP 8.13, version catalog |

## Quality checks

```bash
./gradlew lintDebug testDebugUnitTest assembleDebug
```

The unit tests cover amount validation in `AddTransactionUseCase`, the totals and category grouping of `GetBudgetSummaryUseCase`, both directions of `TransactionMapper`, the four settings use cases, currency code mapping and amount formatting.
Lint runs with `abortOnError = true`, so a new error fails the build.

## Build and run

Requirements: JDK 17 and an Android SDK with API 36.

```bash
git clone https://github.com/MuslimDev-sys/mizan-expense-tracker.git
cd mizan-expense-tracker
./gradlew installDebug
```

## Download

The latest APK is attached to the [Releases page](https://github.com/MuslimDev-sys/mizan-expense-tracker/releases).

## License

[MIT](LICENSE) © 2026 MuslimDev-sys

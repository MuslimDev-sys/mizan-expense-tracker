package com.finflow.expensetracker.di

import com.finflow.expensetracker.data.repository.SettingsRepositoryImpl
import com.finflow.expensetracker.data.repository.TransactionRepositoryImpl
import com.finflow.expensetracker.domain.repository.SettingsRepository
import com.finflow.expensetracker.domain.repository.TransactionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        impl: TransactionRepositoryImpl
    ): TransactionRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        impl: SettingsRepositoryImpl
    ): SettingsRepository
}

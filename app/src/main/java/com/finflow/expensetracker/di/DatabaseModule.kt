package com.finflow.expensetracker.di

import android.content.Context
import androidx.room.Room
import com.finflow.expensetracker.data.local.ExpenseDatabase
import com.finflow.expensetracker.data.local.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ExpenseDatabase =
        Room.databaseBuilder(
            context,
            ExpenseDatabase::class.java,
            ExpenseDatabase.DATABASE_NAME
        ).fallbackToDestructiveMigration(dropAllTables = true).build()

    @Provides
    fun provideTransactionDao(database: ExpenseDatabase): TransactionDao =
        database.transactionDao()
}

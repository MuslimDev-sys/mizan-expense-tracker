package com.finflow.expensetracker.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.finflow.expensetracker.domain.model.Category
import com.finflow.expensetracker.domain.model.TransactionType

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0L,
    @ColumnInfo(name = "amount_cents")
    val amountCents: Long,
    @ColumnInfo(name = "type")
    val type: TransactionType,
    @ColumnInfo(name = "category")
    val category: Category,
    @ColumnInfo(name = "note")
    val note: String,
    @ColumnInfo(name = "date_millis")
    val dateMillis: Long
)

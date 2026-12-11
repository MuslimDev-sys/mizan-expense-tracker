package com.finflow.expensetracker.data.mapper

import com.finflow.expensetracker.data.local.TransactionEntity
import com.finflow.expensetracker.domain.model.Transaction

/**
 * Converts between the Room entity and the domain model.
 */
object TransactionMapper {

    fun toDomain(entity: TransactionEntity): Transaction = Transaction(
        id = entity.id,
        amountCents = entity.amountCents,
        type = entity.type,
        category = entity.category,
        note = entity.note,
        dateMillis = entity.dateMillis
    )

    fun toEntity(transaction: Transaction): TransactionEntity = TransactionEntity(
        id = transaction.id,
        amountCents = transaction.amountCents,
        type = transaction.type,
        category = transaction.category,
        note = transaction.note,
        dateMillis = transaction.dateMillis
    )

    fun toDomain(entities: List<TransactionEntity>): List<Transaction> =
        entities.map(::toDomain)
}

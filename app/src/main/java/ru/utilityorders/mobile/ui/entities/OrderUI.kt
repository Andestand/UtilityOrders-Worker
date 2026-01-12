package ru.utilityorders.mobile.ui.entities

import java.math.BigDecimal
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

data class OrderUI(
    val id: UUID,
    val header: String,
    val workerID: UUID,
    val consumerID: UUID,
    val costOfWork: BigDecimal,
    val address: String,
    val executionDate: LocalDate,
    val atWork: Boolean,
    val dateOfAdded: OffsetDateTime
)
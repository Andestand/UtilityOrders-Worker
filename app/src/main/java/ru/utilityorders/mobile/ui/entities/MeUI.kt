package ru.utilityorders.mobile.ui.entities

import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

data class MeUI(
    val id: UUID,
    val firstName: String,
    val lastName: String,
    val surname: String,
    val dateOfBirth: LocalDate,
    val dateOfRegistration: OffsetDateTime
)
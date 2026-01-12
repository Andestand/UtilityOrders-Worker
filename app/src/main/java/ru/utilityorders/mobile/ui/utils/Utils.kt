package ru.utilityorders.mobile.ui.utils

import android.annotation.SuppressLint
import ru.utilityorders.mobile.data.entities.MeData
import ru.utilityorders.mobile.data.entities.OrderData
import ru.utilityorders.mobile.ui.entities.MeUI
import ru.utilityorders.mobile.ui.entities.OrderUI
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

fun List<OrderData>.toUI() = map { it.toUI() }

@SuppressLint("NewApi")
fun OrderData.toUI() =
    OrderUI(
        id = UUID.fromString(id),
        header = header,
        workerID = UUID.fromString(workerID),
        consumerID = UUID.fromString(consumerID),
        costOfWork = costOfWork.toBigDecimal(),
        address = address,
        atWork = atWork,
        dateOfAdded = OffsetDateTime.parse(dateOfAdded)
    )

@SuppressLint("NewApi")
fun MeData.toUI() =
    MeUI(
        id = UUID.fromString(id),
        firstName = firstName,
        lastName = lastName,
        surname = surname,
        dateOfBirth = LocalDate.parse(dateOfBirth),
        dateOfRegistration = OffsetDateTime.parse(dateOfRegistration)
    )
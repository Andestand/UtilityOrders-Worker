package ru.utilityorders.mobile.data.entities

import kotlinx.serialization.Serializable

@Serializable
data class MeData(
    val id: String,
    val firstName: String,
    val lastName: String,
    val surname: String,
    val dateOfBirth: String,
    val dateOfRegistration: String
)
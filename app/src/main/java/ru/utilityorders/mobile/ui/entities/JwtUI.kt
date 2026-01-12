package ru.utilityorders.mobile.ui.entities

data class JwtUI(
    val accessToken: String,
    val refreshToken: String? = null
)

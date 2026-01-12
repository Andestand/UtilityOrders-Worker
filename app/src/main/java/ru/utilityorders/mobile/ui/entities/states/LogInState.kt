package ru.utilityorders.mobile.ui.entities.states

import ru.utilityorders.mobile.core.ResponseEnum

data class LogInState(
    val state: ResponseEnum = ResponseEnum.UNKNOWN,
    val isEnableLogInButton: Boolean = true,
    val messageInvalid: String? = null,
    val isErrorField: Boolean = false
)
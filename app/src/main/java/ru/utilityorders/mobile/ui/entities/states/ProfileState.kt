package ru.utilityorders.mobile.ui.entities.states

import ru.utilityorders.mobile.core.ResponseEnum
import ru.utilityorders.mobile.ui.entities.MeUI

data class ProfileState(
    val state: ResponseEnum = ResponseEnum.UNKNOWN,
    val content: MeUI? = null,
    val messageInvalid: String? = null
)

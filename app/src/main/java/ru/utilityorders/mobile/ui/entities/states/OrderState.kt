package ru.utilityorders.mobile.ui.entities.states

import ru.utilityorders.mobile.core.ResponseEnum
import ru.utilityorders.mobile.ui.entities.OrderUI

data class OrderState(
    val state: ResponseEnum = ResponseEnum.UNKNOWN,
    val list: List<OrderUI> = emptyList(),
    val message: String? = null
)
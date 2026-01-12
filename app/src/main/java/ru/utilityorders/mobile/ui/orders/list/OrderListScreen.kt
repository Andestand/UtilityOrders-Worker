package ru.utilityorders.mobile.ui.orders.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ru.utilityorders.mobile.core.ResponseEnum
import ru.utilityorders.mobile.ui.components.DisplayLoading
import ru.utilityorders.mobile.ui.components.OrderItem
import ru.utilityorders.mobile.ui.components.StateDisplay
import ru.utilityorders.mobile.ui.entities.OrderUI
import ru.utilityorders.mobile.ui.entities.states.OrderState
import java.util.UUID

@Composable
fun OrderListScreen(state: OrderState, proceedClick: (UUID) -> Unit) =
    when(state.state) {
        ResponseEnum.SUCCESS -> ViewOrderList(state.list, proceedClick)
        ResponseEnum.LOADING -> DisplayLoading()
        ResponseEnum.INVALID -> TODO()

        ResponseEnum.UNKNOWN,
        ResponseEnum.ERROR_TIMEOUT,
        ResponseEnum.ERROR_IO,
        ResponseEnum.ERROR_SERIALIZATION -> StateDisplay("unknown")
    }

@Composable
private fun ViewOrderList(list: List<OrderUI>, proceedClick: (UUID) -> Unit) =
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp, 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(list) {
            OrderItem(it, {}, proceedClick)
        }
    }
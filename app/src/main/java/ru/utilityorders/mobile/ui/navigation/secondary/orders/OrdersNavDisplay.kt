package ru.utilityorders.mobile.ui.navigation.secondary.orders

import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import ru.utilityorders.mobile.ui.entities.states.OrderState
import ru.utilityorders.mobile.ui.orders.list.OrderListScreen
import ru.utilityorders.mobile.ui.orders.map.OrderMapScreen
import java.util.UUID

@Composable
fun OrdersNavDisplay(
    state: OrderState,
    proceedClick: (UUID) -> Unit,
    backstack: SnapshotStateList<Any>,
    modifier: Modifier = Modifier
) =
    NavDisplay(
        backStack = backstack,
        entryProvider = entryProvider {
            entry<OrderList> {
                OrderListScreen(state, proceedClick)
            }
            entry<OrderMap> {
                OrderMapScreen()
            }
        },
        modifier = modifier
    )
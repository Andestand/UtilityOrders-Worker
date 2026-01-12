package ru.utilityorders.mobile.ui.orders

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.utilityorders.mobile.R
import ru.utilityorders.mobile.ui.entities.states.OrderState
import ru.utilityorders.mobile.ui.navigation.secondary.orders.OrderList
import ru.utilityorders.mobile.ui.navigation.secondary.orders.OrderMap
import ru.utilityorders.mobile.ui.navigation.secondary.orders.OrdersNavDisplay
import ru.utilityorders.mobile.ui.utils.KoinPreview
import java.util.UUID

@Composable
@Preview
private fun OrdersScreenPreview() =
    KoinPreview { OrdersScreen(OrderState()) {} }

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalMaterial3ExpressiveApi::class
)
@Composable
fun OrdersScreen(state: OrderState, proceedClick: (UUID) -> Unit) {
    var selectedIndex by remember { mutableStateOf<Any>(OrderList) }

    val options = listOf(
        stringResource(R.string.list) to OrderList,
        stringResource(R.string.map) to OrderMap
    )
    val backstackOrders = remember { mutableStateListOf<Any>(OrderList) }

    Scaffold(
        topBar = {
            Column {
                CenterAlignedTopAppBar(
                    { Text(stringResource(R.string.orders)) }
                )
                ButtonGroup(
                    modifier = Modifier
                        .padding(4.dp)
                        .fillMaxWidth(),
                    overflowIndicator = {}
                ) {
                    options.forEach { item ->
                        toggleableItem(
                            weight = 1f,
                            checked = item.second == selectedIndex,
                            onCheckedChange = {
                                selectedIndex = item.second
                                backstackOrders.add(item.second)
                            },
                            label = item.first
                        )
                    }
                }
            }
        },
        contentWindowInsets = WindowInsets()
    ) { paddingValues ->
        OrdersNavDisplay(
            state = state,
            proceedClick = proceedClick,
            backstack = backstackOrders,
            modifier = Modifier
                .padding(paddingValues)
        )
    }
}
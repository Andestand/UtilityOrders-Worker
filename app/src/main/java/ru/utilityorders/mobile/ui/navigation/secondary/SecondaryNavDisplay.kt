package ru.utilityorders.mobile.ui.navigation.secondary

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import org.koin.compose.viewmodel.koinViewModel
import ru.utilityorders.mobile.ui.navigation.secondary.keys.*
import ru.utilityorders.mobile.ui.orders.OrdersScreen
import ru.utilityorders.mobile.ui.orders.OrdersViewModel
import ru.utilityorders.mobile.ui.profile.ProfileScreen
import ru.utilityorders.mobile.ui.profile.ProfileViewModel

@Composable
fun SecondaryNavDisplay(modifier: Modifier, backstack: SnapshotStateList<Any>) =
    NavDisplay(
        entryProvider = entryProvider {
            entry<Orders> {
                val vm = koinViewModel<OrdersViewModel>()
                val state by vm.stateflow.collectAsState()

                OrdersScreen(state) { vm.proceedToOrder(it) }
            }
            entry<Profile> {
                val vm = koinViewModel<ProfileViewModel>()
                val state by vm.stateflow.collectAsState()

                ProfileScreen(state)
            }
        },
        backStack = backstack,
        modifier = modifier
    )
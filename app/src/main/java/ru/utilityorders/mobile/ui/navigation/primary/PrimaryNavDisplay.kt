package ru.utilityorders.mobile.ui.navigation.primary

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import org.koin.compose.viewmodel.koinViewModel
import ru.utilityorders.mobile.ui.log_in.LogInScreen
import ru.utilityorders.mobile.ui.log_in.LogInViewModel
import ru.utilityorders.mobile.ui.main.MainScreen
import ru.utilityorders.mobile.ui.navigation.primary.key.*
import ru.utilityorders.mobile.ui.qr_code.QrCodeScreen

@Composable
fun PrimaryNavDisplay() {
    val backstack = remember { mutableStateListOf<Any>(LogIn) }

    NavDisplay(
        entryProvider = entryProvider {
            entry<Main> {
                MainScreen()
            }
            entry<LogIn> {
                val vm = koinViewModel<LogInViewModel>()
                val state by vm.stateflow.collectAsState()

                LogInScreen(
                    state = state,
                    logIn = { vm.login(it) },
                    logInByQrCode = { backstack.add(QrCode) }
                )
            }
            entry<Order> {}
            entry<QrCode> {
                QrCodeScreen()
            }
        },
        backStack = backstack
    )
}
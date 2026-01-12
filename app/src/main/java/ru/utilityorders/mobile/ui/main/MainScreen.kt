package ru.utilityorders.mobile.ui.main

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.utilityorders.mobile.ui.components.BottomNavBar
import ru.utilityorders.mobile.ui.navigation.secondary.SecondaryNavDisplay
import ru.utilityorders.mobile.ui.navigation.secondary.keys.Orders
import ru.utilityorders.mobile.ui.theme.UtilityOrdersTheme

@Composable
@Preview
private fun MainScreenPreview() =
    UtilityOrdersTheme { MainScreen() }

@Composable
fun MainScreen() {
    val backstackSecondary = remember { mutableStateListOf<Any>(Orders) }

    Scaffold(
        bottomBar = {
            BottomNavBar(backstackSecondary)
        },
        contentWindowInsets = WindowInsets()
    ) { paddingValues ->
        SecondaryNavDisplay(
            Modifier.padding(paddingValues),
            backstackSecondary
        )
    }
}
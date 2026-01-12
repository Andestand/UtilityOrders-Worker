package ru.utilityorders.mobile.ui.orders.map


import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ru.utilityorders.mobile.R

@Composable
fun OrderMapScreen() {
    OrderMap()
}

@Composable
private fun OrderMap() {
    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                text = {
                    Text(stringResource(R.string.show_list))
                },
                icon = {
                    Icon(painterResource(R.drawable.outline_list_alt_24), null)
                },
                onClick = {}
            )
        },
        contentWindowInsets = WindowInsets()
    ) { paddingValues -> paddingValues }
}
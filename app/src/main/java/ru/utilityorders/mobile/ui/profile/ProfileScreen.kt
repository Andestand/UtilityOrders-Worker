package ru.utilityorders.mobile.ui.profile

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ru.utilityorders.mobile.R
import ru.utilityorders.mobile.ui.entities.states.ProfileState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(state: ProfileState) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                { Text(stringResource(R.string.profile)) }
            )
        },
        contentWindowInsets = WindowInsets()
    ) { paddingValues -> paddingValues

    }
}
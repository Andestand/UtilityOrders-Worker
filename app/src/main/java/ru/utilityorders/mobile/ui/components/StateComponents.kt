package ru.utilityorders.mobile.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun StateDisplay(value: String) =
    Box(Modifier.fillMaxSize(), Alignment.Center) {
        Text(value)
    }

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun DisplayLoading() =
    Box(Modifier.fillMaxSize(), Alignment.Center) {
        LoadingIndicator()
    }

@Composable
fun TryAgainDisplay() {
    Row {
        Text("")
    }
}
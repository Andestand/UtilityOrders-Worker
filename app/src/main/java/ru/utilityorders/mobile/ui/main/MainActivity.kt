package ru.utilityorders.mobile.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.utilityorders.mobile.ui.navigation.primary.PrimaryNavDisplay
import ru.utilityorders.mobile.ui.theme.UtilityOrdersTheme

class MainActivity: ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            UtilityOrdersTheme {
                PrimaryNavDisplay()
            }
        }
    }
}
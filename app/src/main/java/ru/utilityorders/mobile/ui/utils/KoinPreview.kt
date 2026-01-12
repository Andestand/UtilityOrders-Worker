package ru.utilityorders.mobile.ui.utils

import androidx.compose.runtime.Composable
import org.koin.android.ext.koin.androidLogger
import org.koin.compose.KoinApplicationPreview
import org.koin.core.logger.Level
import ru.utilityorders.mobile.di.SourceModule
import ru.utilityorders.mobile.di.ViewModelsModule
import ru.utilityorders.mobile.ui.theme.UtilityOrdersTheme

@Composable
fun KoinPreview(content: @Composable () -> Unit) {
    KoinApplicationPreview(
        application = {
            androidLogger(Level.DEBUG)
            modules(
                SourceModule,
                ViewModelsModule
            )
        }
    ) {
        UtilityOrdersTheme { content() }
    }
}
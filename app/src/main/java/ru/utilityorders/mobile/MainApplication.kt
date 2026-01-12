package ru.utilityorders.mobile

import android.app.Application
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import ru.utilityorders.mobile.core.Core
import ru.utilityorders.mobile.core.CoreProvider
import ru.utilityorders.mobile.di.*

class MainApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger(Level.DEBUG)
            androidContext(this@MainApplication)
            modules(
                ViewModelsModule,
                SourceModule,
                KoinModule
            )
        }

        val defaultCoreProvider by inject<CoreProvider>()
        Core.init(defaultCoreProvider)
    }
}
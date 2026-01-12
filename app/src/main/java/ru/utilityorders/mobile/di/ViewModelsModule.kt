package ru.utilityorders.mobile.di

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.utilityorders.mobile.ui.log_in.LogInViewModel
import ru.utilityorders.mobile.ui.orders.OrdersViewModel
import ru.utilityorders.mobile.ui.profile.ProfileViewModel

val ViewModelsModule = module {
    viewModelOf(::OrdersViewModel)
    viewModelOf(::LogInViewModel)
    viewModelOf(::ProfileViewModel)
}
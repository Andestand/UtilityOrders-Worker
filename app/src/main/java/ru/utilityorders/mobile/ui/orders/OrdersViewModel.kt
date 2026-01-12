package ru.utilityorders.mobile.ui.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.utilityorders.mobile.core.Response
import ru.utilityorders.mobile.core.ResponseEnum
import ru.utilityorders.mobile.data.sources.UserRemoteSource
import ru.utilityorders.mobile.ui.entities.states.OrderState
import ru.utilityorders.mobile.ui.utils.toUI
import java.util.UUID

class OrdersViewModel(private val remote: UserRemoteSource): ViewModel() {

    private fun fetchOrderListFlow() = flow {
        emit(Response.Loading)
        emit(
            remote.orders()
                .mapSuccess { it?.toUI()!! }
                .mapInvalid { it?.message!! }
        )
    }

    private fun proceedToOrderFlow(id: UUID) = flow {
        emit(Response.Loading)
        emit(remote.proceedToOrder(id.toString()))
    }

    private val _stateflow = MutableStateFlow(OrderState())
    val stateflow = _stateflow.asStateFlow()

    init { loadOrders() }

    fun proceedToOrder(id: UUID) {
        viewModelScope.launch(Dispatchers.IO) {
            proceedToOrderFlow(id).collect()
        }
    }

    private fun loadOrders() {
        viewModelScope.launch(Dispatchers.IO) {
            fetchOrderListFlow().collect { response ->
                when(response) {
                    is Response.Success ->
                        _stateflow.update { it.copy(ResponseEnum.SUCCESS, response.data) }

                    is Response.Loading ->
                        _stateflow.update { it.copy(ResponseEnum.LOADING) }

                    is Response.Error.Timeout ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_TIMEOUT) }

                    is Response.Unknown ->
                        _stateflow.update { it.copy(ResponseEnum.UNKNOWN) }

                    is Response.Error.IO ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_IO) }

                    is Response.Error.Serialization ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_SERIALIZATION) }

                    is Response.Invalid ->
                        _stateflow.update {
                            it.copy(ResponseEnum.INVALID, message = response.data)
                        }
                }
            }
        }
    }
}
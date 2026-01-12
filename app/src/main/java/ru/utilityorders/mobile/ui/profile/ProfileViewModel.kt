package ru.utilityorders.mobile.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.utilityorders.mobile.core.Response
import ru.utilityorders.mobile.core.ResponseEnum
import ru.utilityorders.mobile.data.sources.UserRemoteSource
import ru.utilityorders.mobile.ui.entities.states.ProfileState
import ru.utilityorders.mobile.ui.utils.toUI

class ProfileViewModel(private val remote: UserRemoteSource): ViewModel() {

    private fun fetchMe() = flow {
        emit(Response.Loading)
        emit(
            remote.me()
                .mapSuccess { it?.toUI()!! }
                .mapInvalid { it?.message!! }
        )
    }

    private val _stateflow = MutableStateFlow(ProfileState())
    val stateflow = _stateflow.asStateFlow()

    init { loadMe() }

    private fun loadMe() {
        viewModelScope.launch(Dispatchers.IO) {
            fetchMe().collect { response ->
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
                            it.copy(ResponseEnum.INVALID, messageInvalid = response.data)
                        }
                }
            }
        }
    }
}
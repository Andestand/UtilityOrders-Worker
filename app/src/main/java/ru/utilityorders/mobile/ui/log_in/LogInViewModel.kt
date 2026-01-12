package ru.utilityorders.mobile.ui.log_in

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
import ru.utilityorders.mobile.data.entities.SettingsData
import ru.utilityorders.mobile.data.sources.JwtStorageLocalSource
import ru.utilityorders.mobile.data.sources.UserRemoteSource
import ru.utilityorders.mobile.ui.entities.states.LogInState

class LogInViewModel(
    private val remote: UserRemoteSource,
    private val locale: JwtStorageLocalSource
): ViewModel() {

    private fun addJwtFlow(value: SettingsData) = flow {
        emit(Response.Loading)
        emit(locale.addProperty(value))
    }
    
    private fun logIn(userToken: String) = flow {
        emit(Response.Loading)
        emit(
            remote.signIn(userToken)
                .mapInvalid { it?.message!! }
        )
    }

    private val _stateflow = MutableStateFlow(LogInState())
    val stateflow = _stateflow.asStateFlow()

    private fun addJWT(value: SettingsData) {
        viewModelScope.launch(Dispatchers.IO) {
            addJwtFlow(value).collect()
        }
    }

    fun login(userToken: String) {
        viewModelScope.launch(Dispatchers.IO) {
            logIn(userToken).collect { response ->
                when(response) {
                    is Response.Success -> {
                        val accessToken = response.data.accessToken
                        val refreshToken = response.data.refreshToken

                        _stateflow.update {
                            it.copy(
                                state = ResponseEnum.SUCCESS,
                                messageInvalid = null,
                                isErrorField = false
                            )
                        }
                        addJWT(SettingsData(accessToken, refreshToken))
                    }
                    is Response.Loading ->
                        _stateflow.update { it.copy(ResponseEnum.LOADING) }

                    is Response.Invalid ->
                        _stateflow.update {
                            it.copy(
                                state = ResponseEnum.INVALID,
                                messageInvalid = response.data,
                                isErrorField = true
                            )
                        }

                    is Response.Error.Timeout ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_TIMEOUT) }

                    is Response.Unknown ->
                        _stateflow.update { it.copy(ResponseEnum.UNKNOWN) }

                    is Response.Error.IO ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_IO) }

                    is Response.Error.Serialization ->
                        _stateflow.update { it.copy(ResponseEnum.ERROR_SERIALIZATION) }
                }
            }
        }
    }
}
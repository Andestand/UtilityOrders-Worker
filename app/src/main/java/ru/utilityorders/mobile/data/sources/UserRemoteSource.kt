package ru.utilityorders.mobile.data.sources

import ru.utilityorders.mobile.core.Response
import ru.utilityorders.mobile.data.entities.JwtResponse
import ru.utilityorders.mobile.data.entities.MeData
import ru.utilityorders.mobile.data.entities.MessageResponse
import ru.utilityorders.mobile.data.entities.OrderData

interface UserRemoteSource {

    suspend fun signIn(token: String): Response<JwtResponse, MessageResponse>

    suspend fun me(): Response<MeData, MessageResponse>

    suspend fun orders(): Response<List<OrderData>, MessageResponse>

    suspend fun proceedToOrder(orderID: String): Response<Any, MessageResponse>

    suspend fun orderCompleted(orderID: String): Response<Any, MessageResponse>

    suspend fun cancelOrder(orderID: String): Response<Any, MessageResponse>

    suspend fun logout(): Response<Any, Any>
}
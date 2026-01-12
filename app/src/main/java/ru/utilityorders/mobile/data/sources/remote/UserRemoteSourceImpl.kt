package ru.utilityorders.mobile.data.sources.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.resources.get
import io.ktor.client.plugins.resources.post
import io.ktor.client.request.setBody
import io.ktor.http.HttpStatusCode
import ru.utilityorders.mobile.core.Response
import ru.utilityorders.mobile.core.networkExceptionWrapper
import ru.utilityorders.mobile.data.entities.JwtResponse
import ru.utilityorders.mobile.data.entities.MeData
import ru.utilityorders.mobile.data.entities.MessageResponse
import ru.utilityorders.mobile.data.entities.OrderData
import ru.utilityorders.mobile.data.entities.resources.MeRes
import ru.utilityorders.mobile.data.entities.resources.MeRes.Orders.Order
import ru.utilityorders.mobile.data.entities.resources.WorkerLogInRes
import ru.utilityorders.mobile.data.sources.UserRemoteSource

class UserRemoteSourceImpl(private val client: HttpClient): UserRemoteSource {

    override suspend fun signIn(token: String) =
        networkExceptionWrapper {
            val post = client.post(WorkerLogInRes()) { setBody(token) }

            when(post.status) {
                HttpStatusCode.OK -> Response.Success(post.body<JwtResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun me() =
        networkExceptionWrapper {
            val get = client.get(MeRes())

            when(get.status) {
                HttpStatusCode.OK -> Response.Success(get.body<MeData>())
                HttpStatusCode.BadRequest -> Response.Invalid(get.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(get.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun orders() =
        networkExceptionWrapper {
            val get = client.get(MeRes.Orders())

            when(get.status) {
                HttpStatusCode.OK -> Response.Success(get.body<List<OrderData>>())
                HttpStatusCode.BadRequest -> Response.Invalid(get.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(get.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun proceedToOrder(orderID: String) =
        networkExceptionWrapper {
            val post = client.post(Order.ProceedToOrder(Order(orderID)))

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<Any>())
                HttpStatusCode.NotFound -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun orderCompleted(orderID: String) =
        networkExceptionWrapper {
            val post = client.post(Order.OrderCompleted(Order(orderID)))

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<Any>())
                HttpStatusCode.NotFound -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun cancelOrder(orderID: String) =
        networkExceptionWrapper {
            val post = client.post(Order.CancelOrder(Order(orderID)))

            when(post.status) {
                HttpStatusCode.NoContent -> Response.Success(post.body<Any>())
                HttpStatusCode.NotFound -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                HttpStatusCode.Unauthorized -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }

    override suspend fun logout() =
        networkExceptionWrapper {
            val post = client.post(MeRes.Logout())

            when(post.status) {
                HttpStatusCode.OK -> Response.Success(post.body<Any>())
                HttpStatusCode.BadRequest -> Response.Invalid(post.body<MessageResponse>())
                else -> Response.Unknown
            }
        }
}
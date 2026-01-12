package ru.utilityorders.mobile.data.entities.resources

import io.ktor.resources.Resource

@Resource("worker/sign_in")
data class WorkerLogInRes(val parent: ApiRes = ApiRes())
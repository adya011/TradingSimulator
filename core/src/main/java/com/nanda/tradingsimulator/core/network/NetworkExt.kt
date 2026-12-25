package com.nanda.tradingsimulator.core.network

import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.ResponseResult
import java.io.IOException
import java.net.HttpURLConnection
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import retrofit2.HttpException

/** For a single call, such as placing an order. Runs on [Dispatchers.IO]. */
suspend fun <T> callApi(call: suspend () -> T): ResponseResult<T> = withContext(Dispatchers.IO) {
    try {
        ResponseResult.Success(call())
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        ResponseResult.Error(e.toApiError())
    }
}

/** For loading screen data. */
fun <T> apiFlow(call: suspend () -> T): Flow<ResponseResult<T>> = flow { emit(callApi(call)) }

private fun Exception.toApiError(): ApiError = when (this) {
    is HttpException if code() == HttpURLConnection.HTTP_UNAUTHORIZED -> ApiError.Unauthorized
    is HttpException -> ApiError.Server(code(), message())
    is IOException -> ApiError.Offline
    else -> ApiError.Unknown
}

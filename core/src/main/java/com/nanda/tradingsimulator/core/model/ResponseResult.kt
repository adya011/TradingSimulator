package com.nanda.tradingsimulator.core.model

/** What every repository returns. */
sealed class ResponseResult<out T> {
    data class Success<T>(val data: T) : ResponseResult<T>()
    data class Error(val error: ApiError) : ResponseResult<Nothing>()
}

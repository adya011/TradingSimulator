package com.nanda.tradingsimulator.core.model

import androidx.annotation.StringRes
import com.nanda.tradingsimulator.core.R

/** Why a request failed. */
sealed class ApiError {
    data object Unauthorized : ApiError()
    data object Offline : ApiError()
    data class Server(val code: Int, val message: String?) : ApiError()
    data object Unknown : ApiError()
}

/** True for errors that end the session. HandleUiEvents shows these for every screen. */
fun ApiError.endsSession(): Boolean = this is ApiError.Unauthorized

/** Text that is safe to show. Never show [ApiError.Server.message] directly. */
@StringRes
fun ApiError.messageRes(): Int = when (this) {
    ApiError.Unauthorized -> R.string.core_error_unauthorized
    ApiError.Offline -> R.string.core_error_no_internet
    is ApiError.Server, ApiError.Unknown -> R.string.core_error_generic
}

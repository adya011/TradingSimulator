package com.nanda.tradingsimulator.core.base

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.ResponseResult
import com.nanda.tradingsimulator.core.model.endsSession
import com.nanda.tradingsimulator.core.model.messageRes
import com.nanda.tradingsimulator.core.model.state.UiEvent
import com.nanda.tradingsimulator.core.model.state.UiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

/** Every ViewModel extends this. */
abstract class BaseViewModel : ViewModel() {

    private val _events = MutableSharedFlow<UiEvent>(extraBufferCapacity = EVENT_BUFFER)
    val events: SharedFlow<UiEvent> = _events.asSharedFlow()

    protected fun sendEvent(event: UiEvent) {
        _events.tryEmit(event)
    }

    /** Use this instead of `viewModelScope.launch`. An unexpected exception becomes a toast, not a crash. */
    protected fun launch(block: suspend CoroutineScope.() -> Unit): Job = viewModelScope.launch {
        try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Unhandled error in ${this@BaseViewModel::class.simpleName}", e)
            sendEvent(UiEvent.ShowMessage(ApiError.Unknown.messageRes()))
        }
    }

    /**
     * Loads data into [target]: Loading, then Success, Empty or Error.
     * No data or an empty list becomes Empty. Errors that end the session also go to HandleUiEvents.
     */
    protected suspend fun <T, R> Flow<ResponseResult<T>>.loadInto(
        target: MutableStateFlow<UiState<R>>,
        transform: (T & Any) -> R,
    ) {
        target.value = UiState.Loading
        try {
            collect { result -> target.value = result.toUiState(transform) }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Could not load data in ${this@BaseViewModel::class.simpleName}", e)
            target.value = UiState.Error(ApiError.Unknown)
        }
    }

    private fun <T, R> ResponseResult<T>.toUiState(transform: (T & Any) -> R): UiState<R> = when (this) {
        is ResponseResult.Success -> {
            val value = data
            if (value == null || (value is Collection<*> && value.isEmpty())) {
                UiState.Empty
            } else {
                UiState.Success(transform(value))
            }
        }
        is ResponseResult.Error -> {
            if (error.endsSession()) sendEvent(UiEvent.SessionEnded(error))
            UiState.Error(error)
        }
    }

    private companion object {
        const val TAG = "BaseViewModel"
        const val EVENT_BUFFER = 16
    }
}

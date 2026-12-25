package com.nanda.tradingsimulator.core.model.state

import com.nanda.tradingsimulator.core.model.ApiError

/** What one part of a screen shows right now. */
sealed interface UiState<out T> {
    /** Nothing was asked for yet. */
    data object Idle : UiState<Nothing>
    data object Loading : UiState<Nothing>
    data object Empty : UiState<Nothing>
    data class Success<out T>(val data: T) : UiState<T>
    data class Error(val error: ApiError) : UiState<Nothing>
}

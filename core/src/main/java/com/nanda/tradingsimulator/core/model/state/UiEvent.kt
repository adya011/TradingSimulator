package com.nanda.tradingsimulator.core.model.state

import androidx.annotation.StringRes
import com.nanda.tradingsimulator.core.model.ApiError

/** Something that happens once. HandleUiEvents handles it. */
sealed interface UiEvent {
    data class ShowMessage(@param:StringRes val messageRes: Int) : UiEvent
    data class SessionEnded(val error: ApiError) : UiEvent
    data object Finish : UiEvent
}

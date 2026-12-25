package com.nanda.tradingsimulator.core.base

import android.content.Context
import android.widget.Toast
import androidx.activity.compose.LocalActivity
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.nanda.tradingsimulator.core.model.messageRes
import com.nanda.tradingsimulator.core.model.state.UiEvent

/** Handles the ViewModel's one-time events. Every `…Route` calls it once. */
@Composable
fun HandleUiEvents(viewModel: BaseViewModel) {
    val context = LocalContext.current
    val activity = LocalActivity.current
    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(viewModel, context, activity, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.events.collect { event ->
                when (event) {
                    is UiEvent.ShowMessage -> context.showToast(event.messageRes)
                    // Errors that end the session. When the app gets a login screen, open it from here.
                    is UiEvent.SessionEnded -> context.showToast(event.error.messageRes())
                    UiEvent.Finish -> activity?.finish()
                }
            }
        }
    }
}

private fun Context.showToast(@StringRes messageRes: Int) =
    Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show()

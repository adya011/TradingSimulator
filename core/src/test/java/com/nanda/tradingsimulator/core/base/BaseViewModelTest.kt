package com.nanda.tradingsimulator.core.base

import app.cash.turbine.test
import com.nanda.tradingsimulator.core.R
import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.ResponseResult
import com.nanda.tradingsimulator.core.model.state.UiEvent
import com.nanda.tradingsimulator.core.model.state.UiState
import com.nanda.tradingsimulator.core.test.MainDispatcherRule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class BaseViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val viewModel = FakeViewModel()

    @Test
    fun `load - data arrives - goes from Idle to Loading to Success`() = runTest {
        viewModel.state.test {
            assertEquals(UiState.Idle, awaitItem())
            viewModel.load(flow {
                kotlinx.coroutines.yield()
                emit(ResponseResult.Success(listOf(1, 2)))
            })
            assertEquals(UiState.Loading, awaitItem())
            assertEquals(UiState.Success(2), awaitItem())
        }
    }

    @Test
    fun `load - null or empty list - becomes Empty`() {
        viewModel.load(flowOf(ResponseResult.Success(null)))
        assertEquals(UiState.Empty, viewModel.state.value)
        viewModel.load(flowOf(ResponseResult.Success(emptyList())))
        assertEquals(UiState.Empty, viewModel.state.value)
    }

    @Test
    fun `load - ordinary error - stays on the screen`() = runTest {
        viewModel.events.test {
            viewModel.load(flowOf(ResponseResult.Error(ApiError.Offline)))
            assertEquals(UiState.Error(ApiError.Offline), viewModel.state.value)
            expectNoEvents()
        }
    }

    @Test
    fun `load - session ended - also sends an event`() = runTest {
        viewModel.events.test {
            viewModel.load(flowOf(ResponseResult.Error(ApiError.Unauthorized)))
            assertEquals(UiEvent.SessionEnded(ApiError.Unauthorized), awaitItem())
        }
    }

    @Test
    fun `load - mapper crashes - shows an error instead of loading forever`() {
        viewModel.load(flowOf(ResponseResult.Success(listOf(1)))) { error("bad data") }
        assertEquals(UiState.Error(ApiError.Unknown), viewModel.state.value)
    }

    @Test
    fun `launch - unexpected exception - shows a toast`() = runTest {
        viewModel.events.test {
            viewModel.crash()
            assertEquals(UiEvent.ShowMessage(R.string.core_error_generic), awaitItem())
        }
    }

    private class FakeViewModel : BaseViewModel() {
        val state = MutableStateFlow<UiState<Int>>(UiState.Idle)

        fun load(source: Flow<ResponseResult<List<Int>?>>, transform: (List<Int>) -> Int = { it.size }) {
            launch { source.loadInto(state, transform) }
        }

        fun crash() {
            launch { error("unexpected") }
        }
    }
}

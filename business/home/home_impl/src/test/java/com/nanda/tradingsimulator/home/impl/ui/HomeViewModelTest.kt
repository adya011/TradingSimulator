package com.nanda.tradingsimulator.home.impl.ui

import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.ResponseResult
import com.nanda.tradingsimulator.core.model.state.UiState
import com.nanda.tradingsimulator.core.test.MainDispatcherRule
import com.nanda.tradingsimulator.home.api.model.HomeItemResponse
import com.nanda.tradingsimulator.home.api.repository.HomeRepository
import com.nanda.tradingsimulator.home.impl.mapper.HomeMapper
import com.nanda.tradingsimulator.home.impl.model.HomeUiData
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class HomeViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = mockk<HomeRepository>()

    @Test
    fun `loadItems - no answer yet - shows Loading`() {
        every { repository.getItems() } returns emptyFlow()
        assertEquals(UiState.Loading, createViewModel().uiState.value)
    }

    @Test
    fun `loadItems - no items - shows Empty`() {
        every { repository.getItems() } returns flowOf(ResponseResult.Success(emptyList()))
        assertEquals(UiState.Empty, createViewModel().uiState.value)
    }

    @Test
    fun `loadItems - items arrive - shows them ready to display`() {
        val items = listOf(HomeItemResponse(id = "1", title = "Example"))
        every { repository.getItems() } returns flowOf(ResponseResult.Success(items))
        assertEquals(UiState.Success(listOf(HomeUiData("1", "Example"))), createViewModel().uiState.value)
    }

    @Test
    fun `loadItems - offline then retry - recovers`() {
        every { repository.getItems() } returnsMany listOf(
            flowOf(ResponseResult.Error(ApiError.Offline)),
            flowOf(ResponseResult.Success(emptyList())),
        )
        val viewModel = createViewModel()
        assertEquals(UiState.Error(ApiError.Offline), viewModel.uiState.value)

        viewModel.loadItems()
        assertEquals(UiState.Empty, viewModel.uiState.value)
    }

    private fun createViewModel() = HomeViewModel(repository, HomeMapper())
}

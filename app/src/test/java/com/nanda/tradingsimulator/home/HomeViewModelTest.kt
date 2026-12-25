package com.nanda.tradingsimulator.home

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val dispatcher = StandardTestDispatcher()
    private val repository = FakeRepository()

    @Before
    fun setUp() = Dispatchers.setMain(dispatcher)

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `starts in the loading state`() = runTest(dispatcher) {
        assertEquals(HomeUiState.Loading, HomeViewModel(repository).uiState.value)
    }

    @Test
    fun `shows the empty state when there is no data`() = runTest(dispatcher) {
        val viewModel = HomeViewModel(repository)
        advanceUntilIdle()
        assertEquals(HomeUiState.Empty, viewModel.uiState.value)
    }

    @Test
    fun `shows the items when loading succeeds`() = runTest(dispatcher) {
        val items = listOf(HomeItem(id = "1", title = "Example"))
        repository.result = Result.success(items)
        val viewModel = HomeViewModel(repository)
        advanceUntilIdle()
        assertEquals(HomeUiState.Success(items), viewModel.uiState.value)
    }

    @Test
    fun `recovers from an error after a retry`() = runTest(dispatcher) {
        repository.result = Result.failure(IOException("offline"))
        val viewModel = HomeViewModel(repository)
        advanceUntilIdle()
        assertEquals(HomeUiState.Error, viewModel.uiState.value)

        repository.result = Result.success(emptyList())
        viewModel.load()
        advanceUntilIdle()
        assertEquals(HomeUiState.Empty, viewModel.uiState.value)
    }

    private class FakeRepository : HomeRepository {
        var result: Result<List<HomeItem>> = Result.success(emptyList())
        override suspend fun load() = result
    }
}

package com.nanda.tradingsimulator.home.impl.ui

import com.nanda.tradingsimulator.core.base.BaseViewModel
import com.nanda.tradingsimulator.core.model.state.UiState
import com.nanda.tradingsimulator.home.api.repository.HomeRepository
import com.nanda.tradingsimulator.home.impl.mapper.HomeMapper
import com.nanda.tradingsimulator.home.impl.model.HomeUiData
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository,
    private val mapper: HomeMapper,
) : BaseViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<HomeUiData>>>(UiState.Idle)
    val uiState: StateFlow<UiState<List<HomeUiData>>> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        loadItems()
    }

    fun loadItems() {
        loadJob?.cancel()
        loadJob = launch {
            repository.getItems().loadInto(
                target = _uiState,
                transform = mapper::toUiData,
            )
        }
    }
}

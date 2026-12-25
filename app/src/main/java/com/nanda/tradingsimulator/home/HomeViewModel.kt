package com.nanda.tradingsimulator.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(
    private val repository: HomeRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        load()
    }

    fun load() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            _uiState.value = repository.load().fold(
                onSuccess = { items ->
                    if (items.isEmpty()) HomeUiState.Empty else HomeUiState.Success(items)
                },
                onFailure = { HomeUiState.Error },
            )
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer { HomeViewModel(DefaultHomeRepository()) }
        }
    }
}

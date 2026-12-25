package com.nanda.tradingsimulator.home

// TODO: replace the fields with what Home really shows.
data class HomeItem(
    val id: String,
    val title: String,
)

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data object Empty : HomeUiState
    data class Success(val items: List<HomeItem>) : HomeUiState
    data object Error : HomeUiState
}

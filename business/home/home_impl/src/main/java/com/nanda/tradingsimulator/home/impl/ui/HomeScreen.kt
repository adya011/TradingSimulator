package com.nanda.tradingsimulator.home.impl.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nanda.tradingsimulator.core.base.HandleUiEvents
import com.nanda.tradingsimulator.core.model.ApiError
import com.nanda.tradingsimulator.core.model.messageRes
import com.nanda.tradingsimulator.core.model.state.UiState
import com.nanda.tradingsimulator.home.impl.R
import com.nanda.tradingsimulator.home.impl.model.HomeUiData
import com.nanda.tradingsimulator.uikit.state.EmptyState
import com.nanda.tradingsimulator.uikit.state.ErrorState
import com.nanda.tradingsimulator.uikit.state.LoadingState
import com.nanda.tradingsimulator.uikit.theme.Dimens
import com.nanda.tradingsimulator.uikit.theme.TradingSimulatorTheme

@Composable
internal fun HomeRoute(modifier: Modifier = Modifier, viewModel: HomeViewModel = hiltViewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HandleUiEvents(viewModel)
    HomeScreen(uiState = uiState, onRetry = viewModel::loadItems, modifier = modifier)
}

@Composable
internal fun HomeScreen(
    uiState: UiState<List<HomeUiData>>,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.home_title),
            modifier = Modifier.padding(Dimens.SpacingLarge),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        when (uiState) {
            UiState.Idle -> Unit
            UiState.Loading -> LoadingState()
            UiState.Empty -> EmptyState(stringResource(R.string.home_empty))
            is UiState.Error -> ErrorState(stringResource(uiState.error.messageRes()), onRetry)
            is UiState.Success -> HomeList(uiState.data)
        }
    }
}

@Composable
private fun HomeList(rows: List<HomeUiData>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(rows, key = { it.id }) { row ->
            Text(
                text = row.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Dimens.TouchTarget)
                    .padding(horizontal = Dimens.SpacingLarge, vertical = Dimens.SpacingSmall)
                    .wrapContentHeight(),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenSuccessPreview() {
    TradingSimulatorTheme {
        HomeScreen(uiState = UiState.Success(listOf(HomeUiData(id = "1", title = "Example"))), onRetry = {})
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenErrorPreview() {
    TradingSimulatorTheme {
        HomeScreen(uiState = UiState.Error(ApiError.Offline), onRetry = {})
    }
}

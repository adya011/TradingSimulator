package com.nanda.tradingsimulator.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nanda.tradingsimulator.R
import com.nanda.tradingsimulator.ui.theme.TradingSimulatorTheme

@Composable
fun HomeRoute(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = HomeViewModel.Factory),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    HomeScreen(uiState = uiState, onRetry = viewModel::load, modifier = modifier)
}

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = stringResource(R.string.home_title),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        when (uiState) {
            HomeUiState.Loading -> Centered { CircularProgressIndicator() }
            HomeUiState.Empty -> Centered { Message(stringResource(R.string.home_empty)) }
            HomeUiState.Error -> Centered {
                Message(stringResource(R.string.home_error))
                Button(onClick = onRetry) { Text(stringResource(R.string.home_retry)) }
            }
            is HomeUiState.Success -> LazyColumn(Modifier.padding(top = 16.dp)) {
                items(uiState.items, key = { it.id }) { item ->
                    Text(
                        text = item.title,
                        modifier = Modifier.padding(vertical = 12.dp),
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }
        }
    }
}

@Composable
private fun Centered(content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) { content() }
    }
}

@Composable
private fun Message(text: String) {
    Text(text = text, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenSuccessPreview() {
    TradingSimulatorTheme {
        HomeScreen(
            uiState = HomeUiState.Success(listOf(HomeItem(id = "1", title = "Example"))),
            onRetry = {},
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenErrorPreview() {
    TradingSimulatorTheme { HomeScreen(uiState = HomeUiState.Error, onRetry = {}) }
}

package com.nanda.tradingsimulator.uikit.state

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.nanda.tradingsimulator.uikit.R
import com.nanda.tradingsimulator.uikit.theme.Dimens
import com.nanda.tradingsimulator.uikit.theme.TradingSimulatorTheme

@Composable
fun LoadingState(modifier: Modifier = Modifier) {
    val description = stringResource(R.string.uikit_loading)
    CenteredState(modifier) {
        CircularProgressIndicator(Modifier.semantics { contentDescription = description })
    }
}

@Composable
fun EmptyState(message: String, modifier: Modifier = Modifier) {
    CenteredState(modifier) { StateMessage(message) }
}

@Composable
fun ErrorState(message: String, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    CenteredState(modifier) {
        StateMessage(message)
        Button(onClick = onRetry) { Text(stringResource(R.string.uikit_retry)) }
    }
}

@Composable
private fun CenteredState(modifier: Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier.fillMaxSize().padding(Dimens.SpacingLarge),
        verticalArrangement = Arrangement.spacedBy(Dimens.SpacingMedium, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content,
    )
}

@Composable
private fun StateMessage(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
    )
}

@Preview(showBackground = true)
@Composable
private fun ErrorStatePreview() {
    TradingSimulatorTheme { ErrorState(message = "You're offline.", onRetry = {}) }
}

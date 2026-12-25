package com.nanda.tradingsimulator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.nanda.tradingsimulator.home.api.contract.HomeNavigator
import com.nanda.tradingsimulator.uikit.theme.TradingSimulatorTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var homeNavigator: HomeNavigator

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { TradingSimulatorTheme { AppNavHost() } }
    }

    /** Every feature's screens are added here. */
    @Composable
    private fun AppNavHost() {
        val navController = rememberNavController()
        Scaffold { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = homeNavigator.route,
                modifier = Modifier.padding(innerPadding).consumeWindowInsets(innerPadding).imePadding(),
            ) {
                homeNavigator.addTo(this, navController)
            }
        }
    }
}

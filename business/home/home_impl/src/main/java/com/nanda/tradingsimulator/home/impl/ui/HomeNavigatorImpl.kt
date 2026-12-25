package com.nanda.tradingsimulator.home.impl.ui

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.nanda.tradingsimulator.home.api.contract.HomeNavigator
import javax.inject.Inject

internal class HomeNavigatorImpl @Inject constructor() : HomeNavigator {

    override val route = "home"

    override fun addTo(builder: NavGraphBuilder, navController: NavController) {
        builder.composable(route) { HomeRoute() }
    }
}

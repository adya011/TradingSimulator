package com.nanda.tradingsimulator.home.api.contract

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder

/** How other modules open Home without depending on home_impl. */
interface HomeNavigator {
    val route: String

    /** Adds Home to the app's NavHost. */
    fun addTo(builder: NavGraphBuilder, navController: NavController)
}

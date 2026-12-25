package com.nanda.tradingsimulator.convention

object ProjectConstants {
    /** Every module path. Each one also needs an `include` in settings.gradle.kts. */
    object Modules {
        const val CORE = ":core"
        const val UI_KIT = ":uikit"

        const val HOME_API = ":business:home:home_api"
        const val HOME_IMPL = ":business:home:home_impl"
        // tradingsim:constants (scaffold adds new features above this line)
    }
}

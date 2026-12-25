import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.HOME_API

plugins {
    alias(libs.plugins.tradingsim.feature.convention)
}

android {
    namespace = "com.nanda.tradingsimulator.home.impl"
}

dependencies {
    api(project(HOME_API))
}

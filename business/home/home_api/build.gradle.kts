import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.CORE

plugins {
    alias(libs.plugins.tradingsim.library.convention)
}

android {
    namespace = "com.nanda.tradingsimulator.home.api"
}

dependencies {
    api(project(CORE))
}

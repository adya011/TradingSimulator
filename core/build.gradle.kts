plugins {
    alias(libs.plugins.tradingsim.library.convention)
    alias(libs.plugins.tradingsim.compose.convention)
}

android {
    namespace = "com.nanda.tradingsimulator.core"
    testFixtures.enable = true
}

dependencies {
    api(libs.androidx.lifecycle.runtime.ktx)
    api(libs.androidx.lifecycle.viewmodel.ktx)
    api(libs.androidx.navigation.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.retrofit)

    testFixturesApi(libs.junit)
    testFixturesApi(libs.kotlinx.coroutines.test)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
    testImplementation(libs.turbine)
}

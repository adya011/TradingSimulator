plugins {
    `kotlin-dsl`
}

dependencies {
    implementation(libs.android.gradlePlugin)
    implementation(libs.compose.gradlePlugin)
    implementation(libs.hilt.gradlePlugin)
    implementation(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("application") {
            id = "tradingsim.application.convention"
            implementationClass = "ApplicationConventionPlugin"
        }
        register("library") {
            id = "tradingsim.library.convention"
            implementationClass = "LibraryConventionPlugin"
        }
        register("feature") {
            id = "tradingsim.feature.convention"
            implementationClass = "FeatureConventionPlugin"
        }
        register("compose") {
            id = "tradingsim.compose.convention"
            implementationClass = "ComposeConventionPlugin"
        }
        register("hilt") {
            id = "tradingsim.hilt.convention"
            implementationClass = "HiltConventionPlugin"
        }
    }
}

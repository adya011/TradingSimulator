import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.CORE
import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.HOME_IMPL
import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.UI_KIT
// tradingsim:imports (scaffold adds new features above this line)

plugins {
    alias(libs.plugins.tradingsim.application.convention)
}

android {
    namespace = "com.nanda.tradingsimulator"

    defaultConfig {
        applicationId = "com.nanda.tradingsimulator"
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
}

dependencies {
    implementation(project(CORE))
    implementation(project(UI_KIT))
    implementation(project(HOME_IMPL))
    // tradingsim:features (scaffold adds new features above this line)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
}

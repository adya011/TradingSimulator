import com.android.build.api.dsl.ApplicationExtension
import com.nanda.tradingsimulator.convention.TARGET_SDK
import com.nanda.tradingsimulator.convention.configureAndroid
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** For the `app` module only. */
class ApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.application")
        pluginManager.apply("tradingsim.hilt.convention")
        pluginManager.apply("tradingsim.compose.convention")
        extensions.configure<ApplicationExtension> {
            configureAndroid()
            defaultConfig.targetSdk = TARGET_SDK
        }
    }
}

import com.android.build.api.dsl.CommonExtension
import com.nanda.tradingsimulator.convention.lib
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.getByType

/** Jetpack Compose with Material 3. Applied by the application and feature plugins, `core` and `uikit`. */
class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        extensions.getByType<CommonExtension>().buildFeatures.compose = true
        dependencies {
            add("implementation", platform(lib("androidx-compose-bom")))
            add("implementation", lib("androidx-compose-material3"))
            add("implementation", lib("androidx-compose-ui-tooling-preview"))
            add("implementation", lib("androidx-lifecycle-runtime-compose"))
            add("debugImplementation", platform(lib("androidx-compose-bom")))
            add("debugImplementation", lib("androidx-compose-ui-tooling"))
        }
    }
}

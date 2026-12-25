import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.CORE
import com.nanda.tradingsimulator.convention.ProjectConstants.Modules.UI_KIT
import com.nanda.tradingsimulator.convention.lib
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies
import org.gradle.kotlin.dsl.project

/** For every `_impl` module. Adds `core`, `uikit`, the screen libraries and the test libraries. */
class FeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("tradingsim.library.convention")
        pluginManager.apply("tradingsim.compose.convention")
        dependencies {
            add("implementation", project(CORE))
            add("implementation", project(UI_KIT))
            add("implementation", lib("androidx-hilt-viewmodel-compose"))
            add("testImplementation", testFixtures(project(CORE)))
            add("testImplementation", lib("junit"))
            add("testImplementation", lib("kotlinx-coroutines-test"))
            add("testImplementation", lib("mockk"))
            add("testImplementation", lib("turbine"))
        }
    }
}

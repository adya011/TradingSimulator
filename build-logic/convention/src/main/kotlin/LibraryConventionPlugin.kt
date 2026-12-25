import com.android.build.api.dsl.LibraryExtension
import com.nanda.tradingsimulator.convention.configureAndroid
import com.nanda.tradingsimulator.convention.lib
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/** For `core`, `uikit` and every `_api` module. */
class LibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")
        pluginManager.apply("tradingsim.hilt.convention")
        extensions.configure<LibraryExtension> { configureAndroid() }
        dependencies {
            add("implementation", lib("kotlinx-coroutines-android"))
        }
    }
}

package com.depromeet17.sixpack.convention

import com.depromeet17.sixpack.convention.extensions.getBundle
import com.depromeet17.sixpack.convention.extensions.getPlugin
import com.depromeet17.sixpack.convention.extensions.implementation
import com.depromeet17.sixpack.convention.extensions.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class SixPackPresentationPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.run {
                apply("sixpack.compose.library")
                apply("sixpack.hilt")
                apply(libs.getPlugin("kotlin-parcelize").get().pluginId)
            }

            dependencies {

                implementation(libs.getBundle("navigation"))
            }
        }
    }
}

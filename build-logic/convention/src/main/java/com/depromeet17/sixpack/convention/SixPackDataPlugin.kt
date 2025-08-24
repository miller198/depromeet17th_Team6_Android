package com.depromeet17.sixpack.convention

import com.depromeet17.sixpack.convention.extensions.getBundle
import com.depromeet17.sixpack.convention.extensions.getLibrary
import com.depromeet17.sixpack.convention.extensions.getPlugin
import com.depromeet17.sixpack.convention.extensions.implementation
import com.depromeet17.sixpack.convention.extensions.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class SixPackDataPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply {
                apply("sixpack.android.library")
                apply("sixpack.hilt")
                apply(libs.getPlugin("kotlin-parcelize").get().pluginId)
            }

            dependencies {
                implementation(libs.getBundle("network"))
                implementation(libs.getLibrary("androidx-room"))
            }
        }
    }
}

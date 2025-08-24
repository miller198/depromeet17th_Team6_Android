package com.depromeet17.sixpack.convention

import com.depromeet17.sixpack.convention.extensions.androidTestImplementation
import com.depromeet17.sixpack.convention.extensions.getLibrary
import com.depromeet17.sixpack.convention.extensions.implementation
import com.depromeet17.sixpack.convention.extensions.ksp
import com.depromeet17.sixpack.convention.extensions.kspTest
import com.depromeet17.sixpack.convention.extensions.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.dependencies

class HiltPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.run {
                apply("dagger.hilt.android.plugin")
                apply("com.google.devtools.ksp")
            }

            dependencies {
                ksp(libs.getLibrary("hilt.android.compiler"))
                kspTest(libs.getLibrary("hilt.android.compiler"))
                implementation(libs.getLibrary("hilt.android"))
                androidTestImplementation(libs.getLibrary("hilt.android.testing"))
            }
        }
    }
}

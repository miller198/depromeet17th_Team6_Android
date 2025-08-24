package com.depromeet17.sixpack.convention

import com.android.build.gradle.LibraryExtension
import com.depromeet17.sixpack.convention.extensions.configureKotlinAndroid
import com.depromeet17.sixpack.convention.extensions.configureKotlinCoroutine
import com.depromeet17.sixpack.convention.extensions.getBundle
import com.depromeet17.sixpack.convention.extensions.getLibrary
import com.depromeet17.sixpack.convention.extensions.implementation
import com.depromeet17.sixpack.convention.extensions.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

class AndroidLibraryPlugin : Plugin<Project> {
	override fun apply(target: Project) {
		with(target) {
			pluginManager.apply("com.android.library")

			extensions.configure<LibraryExtension> {
				configureKotlinAndroid(this)
				configureKotlinCoroutine(this)
			}

			dependencies {
				implementation(libs.getLibrary("timber"))
				implementation(libs.getBundle("androidx-core"))
			}
		}
	}
}

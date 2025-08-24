package com.depromeet17.sixpack.convention

import com.android.build.gradle.LibraryExtension
import com.depromeet17.sixpack.convention.extensions.configureComposeAndroid
import com.depromeet17.sixpack.convention.extensions.getLibrary
import com.depromeet17.sixpack.convention.extensions.implementation
import com.depromeet17.sixpack.convention.extensions.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/*
 For Compose Feature Module
 */
class AndroidComposePlugin : Plugin<Project> {
	override fun apply(target: Project) {
		with(target) {
			pluginManager.apply("musicroad.android.library")

			extensions.configure<LibraryExtension> {
				configureComposeAndroid(this)
			}

			dependencies {
				implementation(libs.getLibrary("kotlinx.immutable"))
			}
		}
	}
}

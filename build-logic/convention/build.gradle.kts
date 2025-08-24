plugins {
    `kotlin-dsl`
}

group = "com.depromeet17.sixpack.build-logic"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.android.tools.common)
    compileOnly(libs.kotlin.gradlePlugin)
    compileOnly(libs.ksp.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "sixpack.android.application"
            implementationClass = "com.depromeet17.sixpack.convention.AndroidApplicationPlugin"
        }

        register("androidLibrary") {
            id = "sixpack.android.library"
            implementationClass = "com.depromeet17.sixpack.convention.AndroidLibraryPlugin"
        }

        register("composeLibrary") {
            id = "sixpack.compose.library"
            implementationClass = "com.depromeet17.sixpack.convention.AndroidComposePlugin"
        }

        register("javaLibrary") {
            id = "sixpack.java.library"
            implementationClass = "com.depromeet17.sixpack.convention.JavaLibraryPlugin"
        }

        register("hilt") {
            id = "sixpack.hilt"
            implementationClass = "com.depromeet17.sixpack.convention.HiltPlugin"
        }

        register("data") {
            id = "sixpack.data"
            implementationClass = "com.depromeet17.sixpack.convention.SixPackDataPlugin"
        }

        register("presentation") {
            id = "sixpack.presentation"
            implementationClass = "com.depromeet17.sixpack.convention.SixPackPresentationPlugin"
        }
    }
}

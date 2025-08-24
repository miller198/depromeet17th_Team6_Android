plugins {
    alias(libs.plugins.sixpack.android.application)
}

android {
    namespace = "com.depromeet17.sixpack"
}

dependencies {
    implementation(libs.bundles.androidx.core)
    testImplementation(libs.junit)
    androidTestImplementation(libs.bundles.test)

    implementation(project(":presentation"))
    implementation(project(":data"))
    implementation(project(":domain"))
}

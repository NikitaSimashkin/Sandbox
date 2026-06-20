plugins {
    id("ru.kram.sandbox.library")
}

android {
    namespace = "ru.kram.sandbox.features.leanback"

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.leanback)
    implementation(libs.coil)
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}

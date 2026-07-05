plugins {
    alias(libs.plugins.android.application) apply false
//    id("org.jetbrains.kotlin.android") version "2.4.0" apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    id("com.google.devtools.ksp") version "2.3.9" apply false
}
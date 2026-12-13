plugins {
    id("com.android.application")
}

android {
    namespace = "com.sudiptodebnath.filesend"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.sudiptodebnath.filesend"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }
}

dependencies {
    implementation("androidx.activity:activity:1.9.3")
}

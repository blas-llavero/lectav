plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "com.blasllavero.lectav"
    compileSdk = 36
    // Never pass the archival pack directory to the Android resource merger.
    sourceSets.getByName("main").assets.setSrcDirs(listOf(layout.buildDirectory.dir("reviewedAssets")))

    sourceSets.getByName("main").assets.srcDir(layout.buildDirectory.dir("builtinSpeech/assets"))
    sourceSets.getByName("main").jniLibs.srcDir(layout.buildDirectory.dir("builtinSpeech/libs"))
    defaultConfig {
        applicationId = "com.blasllavero.lectav"
        minSdk = 26
        targetSdk = 36
        versionCode = 72
        versionName = "0.9.54"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlin {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    buildFeatures { compose = true }
    packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.09.00"))
    implementation("androidx.activity:activity-compose:1.11.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    // Apache-2.0: temporary browser surface for OAuth (avoids permanent Chrome tabs).
    implementation("androidx.browser:browser:1.10.0")
    implementation("androidx.documentfile:documentfile:1.1.0")
    implementation("androidx.datastore:datastore-preferences:1.1.7")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    // Apache 2.0. Local text extraction of officially downloaded PDF curricula.
    implementation("com.tom-roush:pdfbox-android:2.0.27.0")
    // GPL-3.0: in-process Piper/VITS voice engine (no separate Android TTS app).
    implementation("com.github.techempower-org:VoxSherpa-TTS:v2.11.1")
    // JNI neural inference runtime required by the open engine.
    implementation("com.github.k2-fsa:sherpa-onnx:1.13.4")
    // Apache-2.0: safe streaming extraction of official .tar.bz2 voice packages.
    implementation("org.apache.commons:commons-compress:1.27.1")
    testImplementation("junit:junit:4.13.2")
    // JVM tests need a real JSON parser; the Android SDK's org.json stubs
    // throw "Method not mocked" outside a device runtime.
    testImplementation("org.json:json:20240303")
}

// Surface public catalogue coverage in CI, without printing application data.
tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
    addTestOutputListener(org.gradle.api.tasks.testing.TestOutputListener { _, event ->
        if (event.message.startsWith("LECTAV catalogue ")) logger.lifecycle(event.message.trim())
    })
}

val prepareReviewedAssets = tasks.register<Exec>("prepareReviewedAssets") {
    workingDir(rootProject.projectDir)
    commandLine("node", "catalogue/release-assets.mjs")
    outputs.dir(layout.buildDirectory.dir("reviewedAssets"))
    outputs.upToDateWhen { false }
}
tasks.named("preBuild").configure { dependsOn(prepareReviewedAssets) }

val buildSpeech = tasks.register<Exec>("buildSpeech") {
    workingDir(rootProject.projectDir)
    commandLine("bash","app/speech/build.sh")
    inputs.dir("speech")
    outputs.dir(layout.buildDirectory.dir("builtinSpeech"))
}
tasks.named("preBuild").configure { dependsOn(buildSpeech) }

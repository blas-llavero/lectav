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
        versionCode = 109
        versionName = "0.9.91"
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

// Review new coordinates before they can be packaged. Includes transitive artifacts.
val verifyOpenRuntime = tasks.register("verifyOpenRuntime") {
    doLast {
        val approved = file("src/main/assets/licenses/Runtime.txt").readLines().map {
            val (module,license) = it.split(" ")
            check(license in setOf("Apache-2.0","MIT"))
            module
        }.toSet()
        for (variant in listOf("debug","release")) {
            val artifacts = configurations.getByName(variant+"RuntimeClasspath").incoming.artifacts.artifacts
            check(artifacts.isNotEmpty())
            for (artifact in artifacts) {
                val id = artifact.id.componentIdentifier
                check(id is org.gradle.api.artifacts.component.ModuleComponentIdentifier)
                val coordinate = listOf(id.group,id.module,id.version).joinToString(":")
                check(coordinate in approved) { "Unreviewed dependency: $coordinate" }
            }
            println("LECTAV $variant runtime verified: ${artifacts.size} artifacts")
        }
    }
}
tasks.named("preBuild").configure { dependsOn(verifyOpenRuntime) }

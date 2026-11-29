import org.gradle.api.tasks.bundling.Zip
import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.plugin.mpp.Framework
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.compose.multiplatform)
  alias(libs.plugins.android.kotlin.multiplatform.library)
  alias(libs.plugins.spotless)
  alias(libs.plugins.roborazzi)
  alias(libs.plugins.vanniktech.maven.publish)
}

kotlin {
  android {
    namespace = "dev.tireless.icons.carbon"
    compileSdk = 37
    minSdk = 24

    withHostTest {
      isIncludeAndroidResources = true
    }

    compilerOptions {
      jvmTarget.set(JvmTarget.JVM_17)
    }
  }

  jvm("desktop")

  listOf(
    iosArm64(),
    iosSimulatorArm64(),
  ).forEach { iosTarget ->
    iosTarget.binaries.framework {
      baseName = "CarbonIcons"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      implementation(libs.compose.runtime)
      implementation(libs.compose.foundation)
      implementation(libs.compose.ui)
      implementation(libs.compose.ui.tooling.preview)
    }

    getByName("androidHostTest") {
      dependencies {
        implementation(libs.roborazzi)
        implementation(libs.roborazzi.compose)
        implementation(libs.robolectric)
        implementation(libs.compose.ui.test.junit4)
        implementation(libs.compose.ui.test.manifest)
      }
    }
  }
}

roborazzi {
  outputDir.set(file("src/androidHostTest/snapshots"))
}

group = "dev.tireless"
version = "0.1.0-SNAPSHOT"

val bundledLicenseFiles =
  rootProject
    .files(
      "LICENSE",
      "NOTICE",
      "THIRD_PARTY_NOTICES.md",
    ).filter { it.exists() }
val hasBundledLicenseFiles = bundledLicenseFiles.files.isNotEmpty()
val thirdPartyLicenseDir = rootProject.file("third-party-licenses")

tasks.withType<Jar>().configureEach {
  if (hasBundledLicenseFiles) {
    from(bundledLicenseFiles) { into("META-INF") }
  }
  if (thirdPartyLicenseDir.isDirectory) {
    from(thirdPartyLicenseDir) { into("META-INF/licenses") }
  }
}

tasks.withType<Zip>().configureEach {
  if (name == "bundleAndroidMainAar") {
    if (hasBundledLicenseFiles) {
      from(bundledLicenseFiles) { into("META-INF") }
    }
    if (thirdPartyLicenseDir.isDirectory) {
      from(thirdPartyLicenseDir) { into("META-INF/licenses") }
    }
  }
}

kotlin.targets.withType<KotlinNativeTarget>().configureEach {
  if (!konanTarget.family.isAppleFamily) return@configureEach

  binaries.withType<Framework>().all {
    linkTaskProvider.configure {
      doLast {
        val frameworkDir = outputFile.get().parentFile
        val resourcesDir = frameworkDir.resolve("Resources")
        if (hasBundledLicenseFiles) {
          project.copy {
            from(bundledLicenseFiles)
            into(resourcesDir.resolve("META-INF"))
          }
        }
        if (thirdPartyLicenseDir.isDirectory) {
          project.copy {
            from(thirdPartyLicenseDir)
            into(resourcesDir.resolve("META-INF/licenses"))
          }
        }
      }
    }
  }
}

spotless {
  kotlin {
    target("src/**/*.kt")
    ktlint()
      .customRuleSets(listOf("io.nlopez.compose.rules:ktlint:0.6.8"))
    licenseHeader(
      """
      // SPDX-License-Identifier: Apache-2.0
      // Copyright 2026 tireless.dev

      """.trimIndent(),
    )
  }
  kotlinGradle {
    target("*.kts")
    ktlint()
  }
}

mavenPublishing {
  publishToMavenCentral()

  if (
    providers.gradleProperty("signingInMemoryKey").isPresent ||
    providers.environmentVariable("ORG_GRADLE_PROJECT_signingInMemoryKey").isPresent ||
    providers.gradleProperty("signing.keyId").isPresent
  ) {
    signAllPublications()
  }

  coordinates(group.toString(), "carbon-icons", version.toString())

  pom {
    name.set("carbon-icons")
    description.set("Unofficial Compose Multiplatform vector icon pack derived from Carbon Design System v11 icons")
    inceptionYear.set("2025")
    url.set("https://github.com/tireless-dev/meh")
    licenses {
      license {
        name.set("The Apache License, Version 2.0")
        url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
        distribution.set("repo")
      }
    }
    developers {
      developer {
        id.set("tireless-dev")
        name.set("Jerry Shang")
        email.set("jerryshang@gmail.com")
        url.set("https://tireless.dev")
      }
    }
    scm {
      url.set("https://github.com/tireless-dev/meh")
      connection.set("scm:git:git://github.com/tireless-dev/meh.git")
      developerConnection.set("scm:git:ssh://git@github.com/tireless-dev/meh.git")
    }
  }
}

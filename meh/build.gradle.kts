import com.vanniktech.maven.publish.JavadocJar
import com.vanniktech.maven.publish.KotlinMultiplatform
import com.vanniktech.maven.publish.SourcesJar
import org.gradle.api.tasks.bundling.Zip
import org.gradle.jvm.tasks.Jar
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.abi.ExperimentalAbiValidation
import org.jetbrains.kotlin.gradle.plugin.mpp.Framework
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget
import java.net.URI
import java.util.zip.ZipInputStream

plugins {
  alias(libs.plugins.kotlin.multiplatform)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.compose.multiplatform)
  alias(libs.plugins.android.kotlin.multiplatform.library)
  alias(libs.plugins.roborazzi)
  alias(libs.plugins.kover)
  alias(libs.plugins.dokka)
  alias(libs.plugins.vanniktech.maven.publish)
  id("dev.tireless.preview-strip-plugin")
  id("dev.tireless.spotless")
}

kotlin {
  @OptIn(ExperimentalAbiValidation::class)
  abiValidation {
    filters {
      exclude {
        byNames.add("dev.tireless.meh.preview.**")
        byNames.add("dev.tireless.meh.generated.**")
      }
    }
  }

  android {
    namespace = "dev.tireless.meh"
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

  @OptIn(ExperimentalWasmDsl::class)
  wasmJs {
    browser()
  }

  listOf(
    iosArm64(),
    iosSimulatorArm64(),
  ).forEach { iosTarget ->
    iosTarget.binaries.framework {
      baseName = "meh"
      isStatic = true
    }
  }

  sourceSets {
    commonMain.dependencies {
      implementation(libs.compose.runtime)
      implementation(libs.compose.foundation)
      implementation(libs.compose.ui)
      implementation(libs.compose.ui.tooling.preview)
      implementation(libs.compose.components.resources)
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

dependencies {
  androidRuntimeClasspath(libs.compose.ui.tooling)
}

roborazzi {
  outputDir.set(file("src/androidHostTest/snapshots"))
}

compose.resources {
  packageOfResClass = "dev.tireless.meh.generated.resources"
  publicResClass = true
  generateResClass = always
}

previewResourceStripping {
  resourcePackage.set("dev.tireless.meh.generated.resources")
}

val previewFontDir = layout.projectDirectory.dir("src/commonMain/composeResources/font")
val downloadPreviewFonts =
  tasks.register("downloadPreviewFonts") {
    description = "Downloads IBM Plex Sans SC/TC preview fonts if not already present locally."
    group = "build setup"

    val fontArchives =
      mapOf(
        "https://github.com/IBM/plex/releases/download/%40ibm/plex-sans-sc%401.1.0/ibm-plex-sans-sc.zip" to
          setOf(
            "IBMPlexSansSC-Light.ttf",
            "IBMPlexSansSC-Regular.ttf",
            "IBMPlexSansSC-SemiBold.ttf",
          ),
        "https://github.com/IBM/plex/releases/download/%40ibm/plex-sans-tc%401.1.1/ibm-plex-sans-tc.zip" to
          setOf(
            "IBMPlexSansTC-Light.ttf",
            "IBMPlexSansTC-Regular.ttf",
            "IBMPlexSansTC-SemiBold.ttf",
          ),
      )
    val targetDir = previewFontDir.asFile

    outputs.files(fontArchives.values.flatten().map { targetDir.resolve(it) })
    onlyIf {
      fontArchives.values.flatten().any { !targetDir.resolve(it).exists() }
    }

    doLast {
      targetDir.mkdirs()
      for ((url, expectedFiles) in fontArchives) {
        val missing = expectedFiles.filterNot { targetDir.resolve(it).exists() }.toSet()
        if (missing.isEmpty()) continue
        logger.lifecycle("Downloading preview fonts from $url ...")
        URI(url).toURL().openStream().buffered().use { stream ->
          ZipInputStream(stream).use { zis ->
            generateSequence { zis.nextEntry }.forEach { entry ->
              val fileName = entry.name.substringAfterLast('/')
              if (!entry.isDirectory && fileName in missing) {
                targetDir.resolve(fileName).outputStream().buffered().use { out ->
                  zis.copyTo(out)
                }
              }
              zis.closeEntry()
            }
          }
        }
        val stillMissing = missing.filterNot { targetDir.resolve(it).exists() }
        check(stillMissing.isEmpty()) {
          "Failed to extract required preview fonts from $url: $stillMissing"
        }
      }
    }
  }

tasks
  .matching {
    it.name in
      setOf(
        "copyNonXmlValueResourcesForCommonMain",
        "generateResourceAccessorsForCommonMain",
        "prepareComposeResourcesTaskForCommonMain",
      )
  }.configureEach {
    dependsOn(downloadPreviewFonts)
  }

group = "dev.tireless"
version = "0.3.0-SNAPSHOT"

// Ensure required license/notice files end up in every jar (desktop, metadata, sources, etc.) and Android AAR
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

// Copy license/notice files into iOS frameworks (appears under meh.framework/Resources/META-INF)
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

kover {
  reports {
    filters {
      excludes {
        classes("*.preview.*", "*Preview*", "*.icon.*", "*.theme.icons.*")
      }
    }
    verify {
      rule {
        minBound(80)
      }
    }
  }
}

mavenPublishing {
  configure(
    KotlinMultiplatform(
      javadocJar = JavadocJar.Empty(),
      sourcesJar = SourcesJar.Sources(),
    ),
  )

  publishToMavenCentral()

  if (
    providers.gradleProperty("signingInMemoryKey").isPresent ||
    providers.environmentVariable("ORG_GRADLE_PROJECT_signingInMemoryKey").isPresent ||
    providers.gradleProperty("signing.keyId").isPresent
  ) {
    signAllPublications()
  }

  coordinates(group.toString(), "meh", version.toString())

  pom {
    name.set("meh")
    description.set("A Compose Multiplatform UI library following Carbon Design System v11 guidelines")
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

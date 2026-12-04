plugins {
  `kotlin-dsl`
}

repositories {
  google()
  mavenCentral()
  gradlePluginPortal()
}

dependencies {
  implementation(libs.spotless.gradle.plugin)
  implementation(files(libs.javaClass.superclass.protectionDomain.codeSource.location))
}

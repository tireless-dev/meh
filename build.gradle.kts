plugins {
  alias(libs.plugins.kotlin.multiplatform) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.compose.multiplatform) apply false
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.android.kotlin.multiplatform.library) apply false
  alias(libs.plugins.roborazzi) apply false
  alias(libs.plugins.kover) apply false
  alias(libs.plugins.dokka) apply false
  alias(libs.plugins.vanniktech.maven.publish) apply false
  id("dev.tireless.spotless")
}

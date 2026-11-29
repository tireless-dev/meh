plugins {
  alias(libs.plugins.kotlin.multiplatform) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.compose.multiplatform) apply false
  alias(libs.plugins.android.kotlin.multiplatform.library) apply false
  alias(libs.plugins.roborazzi) apply false
  alias(libs.plugins.kover) apply false
  alias(libs.plugins.vanniktech.maven.publish) apply false
  alias(libs.plugins.spotless)
}

spotless {
  kotlinGradle {
    target("*.kts")
    ktlint()
  }
}

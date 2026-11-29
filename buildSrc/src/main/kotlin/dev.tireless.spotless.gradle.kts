plugins {
  id("com.diffplug.spotless")
}

val composeRulesCoordinate =
  versionCatalogs
    .named("libs")
    .findLibrary("ktlint-compose-rules")
    .get()
    .get()
    .toString()

spotless {
  if (project != rootProject) {
    kotlin {
      target("src/**/*.kt")
      val ktlintStep = ktlint().customRuleSets(listOf(composeRulesCoordinate))
      if (project.path == ":meh") {
        ktlintStep.editorConfigOverride(
          mapOf(
            "compose_allowed_composition_locals" to
              "LocalColors,LocalSpacing,LocalSizes,LocalFontFamily,LocalIcons,LocalTone",
          ),
        )
      }
      licenseHeader(
        """
        // SPDX-License-Identifier: Apache-2.0
        // Copyright 2026 tireless.dev

        """.trimIndent(),
      )
    }
  }
  kotlinGradle {
    target("*.kts")
    ktlint()
  }
}

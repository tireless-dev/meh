// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.icons.carbon

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import dev.tireless.icons.carbon.preview.IconPackBrandDesignAndDevelopmentPreview
import dev.tireless.icons.carbon.preview.IconPackBrandIbmPreview
import dev.tireless.icons.carbon.preview.IconPackBrandSocialPreview
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w800dp-h4000dp-xxhdpi")
class BrandIconSnapshotTest {
  @get:Rule
  val composeTestRule = createComposeRule()

  private fun captureIconPreview(content: @androidx.compose.runtime.Composable () -> Unit) {
    composeTestRule.setContent {
      content()
    }
    composeTestRule.onRoot().captureRoboImage()
  }

  @Test fun designAndDevelopment() = captureIconPreview { IconPackBrandDesignAndDevelopmentPreview() }

  @Test fun ibm() = captureIconPreview { IconPackBrandIbmPreview() }

  @Test fun social() = captureIconPreview { IconPackBrandSocialPreview() }
}

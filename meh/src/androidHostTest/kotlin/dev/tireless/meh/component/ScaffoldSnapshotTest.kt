// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import dev.tireless.meh.preview.component.ScaffoldPreview
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w400dp-h560dp-xxhdpi")
class ScaffoldSnapshotTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun scaffoldLight() {
    composeTestRule.setContent {
      ScaffoldPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }

  @Test
  @Config(qualifiers = "w400dp-h560dp-night-xxhdpi")
  fun scaffoldDark() {
    composeTestRule.setContent {
      ScaffoldPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }
}

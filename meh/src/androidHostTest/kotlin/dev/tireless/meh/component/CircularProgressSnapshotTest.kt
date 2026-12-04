// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import dev.tireless.meh.preview.component.CircularProgressPreview
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w420dp-h340dp-xxhdpi")
class CircularProgressSnapshotTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun circularProgressLight() {
    composeTestRule.setContent {
      CircularProgressPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }

  @Test
  @Config(qualifiers = "w420dp-h340dp-night-xxhdpi")
  fun circularProgressDark() {
    composeTestRule.setContent {
      CircularProgressPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }
}

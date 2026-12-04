// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import dev.tireless.meh.preview.component.WheelPickerPreview
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w380dp-h300dp-xxhdpi")
class WheelPickerSnapshotTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun wheelPickerLight() {
    composeTestRule.setContent {
      WheelPickerPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }

  @Test
  @Config(qualifiers = "w380dp-h300dp-night-xxhdpi")
  fun wheelPickerDark() {
    composeTestRule.setContent {
      WheelPickerPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }
}

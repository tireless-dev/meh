// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onRoot
import com.github.takahirom.roborazzi.captureRoboImage
import dev.tireless.meh.preview.component.AvatarGroupPreview
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w380dp-h320dp-xxhdpi")
class AvatarGroupSnapshotTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun avatarGroupLight() {
    composeTestRule.setContent {
      AvatarGroupPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }

  @Test
  @Config(qualifiers = "w380dp-h320dp-night-xxhdpi")
  fun avatarGroupDark() {
    composeTestRule.setContent {
      AvatarGroupPreview()
    }
    composeTestRule.onRoot().captureRoboImage()
  }
}

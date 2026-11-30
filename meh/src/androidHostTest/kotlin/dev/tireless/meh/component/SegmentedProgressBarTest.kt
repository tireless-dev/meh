// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SegmentedProgressBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun segmentedProgressBarRendersLabelsStatusesAndSemantics() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          SegmentedProgressBar(
            segments = 4,
            completedSegments = 2,
            activeSegmentProgress = 0.5f,
            label = "Provisioning",
            helperText = "Configuring nodes",
            status = SegmentedProgressStatus.Active,
          )
          SegmentedProgressBar(
            segments = 3,
            completedSegments = 3,
            status = SegmentedProgressStatus.Success,
          )
          SegmentedProgressBar(
            segments = 2,
            completedSegments = 1,
            helperText = "Failed step",
            status = SegmentedProgressStatus.Error,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Provisioning").assertIsDisplayed()
    composeTestRule.onNodeWithText("2 / 4").assertIsDisplayed()
    composeTestRule.onNodeWithText("Configuring nodes").assertIsDisplayed()
    composeTestRule.onNodeWithText("Failed step").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("2 of 4 steps completed").assertIsDisplayed()
  }
}

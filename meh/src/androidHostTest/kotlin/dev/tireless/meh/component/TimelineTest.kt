// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class TimelineTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun timelineRendersEntriesAcrossAllStatuses() {
    composeTestRule.setContent {
      MehTheme {
        Timeline(
          entries = listOf(
            TimelineEntry(
              title = "Build complete",
              timestamp = "14:00",
              description = "Signed artifact",
              status = TimelineStatus.Completed,
            ),
            TimelineEntry(
              title = "Deploying",
              timestamp = "14:02",
              status = TimelineStatus.Current,
            ),
            TimelineEntry(
              title = "Latency spike",
              status = TimelineStatus.Warning,
            ),
            TimelineEntry(
              title = "Canary failed",
              status = TimelineStatus.Error,
            ),
            TimelineEntry(
              title = "Global rollout",
              timestamp = "Pending",
              status = TimelineStatus.Pending,
            ),
          ),
        )
      }
    }

    composeTestRule.onNodeWithText("Build complete").assertIsDisplayed()
    composeTestRule.onNodeWithText("14:00").assertIsDisplayed()
    composeTestRule.onNodeWithText("Signed artifact").assertIsDisplayed()
    composeTestRule.onNodeWithText("Deploying").assertIsDisplayed()
    composeTestRule.onNodeWithText("Latency spike").assertIsDisplayed()
    composeTestRule.onNodeWithText("Canary failed").assertIsDisplayed()
    composeTestRule.onNodeWithText("Global rollout").assertIsDisplayed()
  }
}

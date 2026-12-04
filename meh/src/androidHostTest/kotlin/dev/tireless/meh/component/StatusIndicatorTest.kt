// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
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
class StatusIndicatorTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun rendersAllKindsWithDotAndIconVariants() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          StatusIndicator(
            label = "Operational",
            kind = StatusIndicatorKind.Active,
            subtext = "us-east-1",
          )
          StatusIndicator(
            label = "Syncing",
            kind = StatusIndicatorKind.Info,
            showIcon = true,
          )
          StatusIndicator(
            label = "Degraded",
            kind = StatusIndicatorKind.Warning,
            showIcon = true,
          )
          StatusIndicator(
            label = "Outage",
            kind = StatusIndicatorKind.Error,
            showIcon = true,
          )
          StatusIndicator(
            label = "Paused",
            kind = StatusIndicatorKind.Paused,
            size = StatusIndicatorSize.Small,
            showIcon = true,
          )
          StatusIndicator(
            label = "Offline",
            kind = StatusIndicatorKind.Offline,
            size = StatusIndicatorSize.Small,
            showIcon = true,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Operational").assertIsDisplayed()
    composeTestRule.onNodeWithText("us-east-1").assertIsDisplayed()
    composeTestRule.onNodeWithText("Syncing").assertIsDisplayed()
    composeTestRule.onNodeWithText("Degraded").assertIsDisplayed()
    composeTestRule.onNodeWithText("Outage").assertIsDisplayed()
    composeTestRule.onNodeWithText("Paused").assertIsDisplayed()
    composeTestRule.onNodeWithText("Offline").assertIsDisplayed()
  }
}

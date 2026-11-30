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
class MetricTileTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun metricTileDisplaysLabelValueTrendAndCaption() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          MetricTile(
            label = "Throughput",
            value = "42.8k",
            delta = "+12.4%",
            trend = MetricTrend.Positive,
            caption = "req/s",
          )
          MetricTile(
            label = "Errors",
            value = "0.4%",
            delta = "+0.1%",
            trend = MetricTrend.Negative,
          )
          MetricTile(
            label = "Nodes",
            value = "128",
            trend = MetricTrend.Neutral,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Throughput").assertIsDisplayed()
    composeTestRule.onNodeWithText("42.8k").assertIsDisplayed()
    composeTestRule.onNodeWithText("+12.4%").assertIsDisplayed()
    composeTestRule.onNodeWithText("req/s").assertIsDisplayed()
    composeTestRule.onNodeWithText("Errors").assertIsDisplayed()
    composeTestRule.onNodeWithText("Nodes").assertIsDisplayed()
  }
}

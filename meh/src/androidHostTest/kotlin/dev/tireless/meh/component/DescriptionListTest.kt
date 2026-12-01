// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class DescriptionListTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun rendersHorizontalAndStackedLayoutsAndInvokesCopyCallback() {
    var copied = ""

    composeTestRule.setContent {
      MehTheme {
        Column {
          DescriptionList(
            title = "Summary",
            layout = DescriptionListLayout.Horizontal,
            items = listOf(
              DescriptionItem(
                term = "Cluster ID",
                description = "prod-04",
                onCopyClick = { copied = "prod-04" },
              ),
              DescriptionItem(
                term = "Estimate",
                description = "$248.00",
                supportingText = "Monthly",
              ),
            ),
          )
          DescriptionList(
            title = "Endpoint",
            layout = DescriptionListLayout.Stacked,
            items = listOf(
              DescriptionItem(
                term = "Webhook URL",
                description = "https://api.tireless.dev/hooks",
                supportingText = "TLS 1.3",
                onCopyClick = { copied = "webhook" },
              ),
            ),
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Summary").assertIsDisplayed()
    composeTestRule.onNodeWithText("prod-04").assertIsDisplayed()
    composeTestRule.onNodeWithText("https://api.tireless.dev/hooks").assertIsDisplayed()

    composeTestRule.onNodeWithContentDescription("Copy Cluster ID").performClick()
    assertEquals("prod-04", copied)

    composeTestRule.onNodeWithContentDescription("Copy Webhook URL").performClick()
    assertEquals("webhook", copied)
  }
}

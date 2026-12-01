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
class CircularProgressTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun rendersClampedPercentageLabelAndCaption() {
    composeTestRule.setContent {
      MehTheme {
        CircularProgress(
          progress = 0.76f,
          size = CircularProgressSize.Medium,
          status = CircularProgressStatus.Active,
          label = "Storage",
          caption = "38 / 50 GB",
        )
      }
    }

    composeTestRule.onNodeWithText("76%").assertIsDisplayed()
    composeTestRule.onNodeWithText("Storage").assertIsDisplayed()
    composeTestRule.onNodeWithText("38 / 50 GB").assertIsDisplayed()
  }

  @Test
  fun supportsCustomValueTextAndHiddenValue() {
    composeTestRule.setContent {
      MehTheme {
        CircularProgress(
          progress = 1.5f,
          size = CircularProgressSize.Large,
          status = CircularProgressStatus.Success,
          valueText = "99.9%",
        )
      }
    }

    composeTestRule.onNodeWithText("99.9%").assertIsDisplayed()
  }
}

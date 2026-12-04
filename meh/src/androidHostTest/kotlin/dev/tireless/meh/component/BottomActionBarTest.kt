// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class BottomActionBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun bottomActionBarSupportsSummaryAndSplitLayouts() {
    var deployed = false
    var cancelled = false
    var saved = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          BottomActionBar(
            summaryLabel = "Total",
            summaryValue = "$99.00",
            primaryActionLabel = "Deploy",
            onPrimaryActionClick = { deployed = true },
          )
          BottomActionBar(
            secondaryActionLabel = "Cancel",
            onSecondaryActionClick = { cancelled = true },
            primaryActionLabel = "Save",
            onPrimaryActionClick = { saved = true },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Total").assertIsDisplayed()
    composeTestRule.onNodeWithText("$99.00").assertIsDisplayed()
    composeTestRule.onNodeWithText("Deploy").performClick()
    composeTestRule.onNodeWithText("Cancel").performClick()
    composeTestRule.onNodeWithText("Save").performClick()

    assertTrue(deployed)
    assertTrue(cancelled)
    assertTrue(saved)
  }
}

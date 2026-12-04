// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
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
class CoachmarkTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun coachmarkDialogHandlesSkipPrimaryAndClose() {
    var skipped = false
    var nextClicked = false
    var dismissed = false

    composeTestRule.setContent {
      MehTheme {
        var visible by remember { mutableStateOf(true) }
        if (visible) {
          Coachmark(
            stepLabel = "STEP 1 OF 2",
            title = "Swipe actions",
            description = "Swipe any row to reveal quick actions.",
            skipActionLabel = "Skip",
            onSkipActionClick = { skipped = true },
            primaryActionLabel = "Next",
            onPrimaryActionClick = { nextClicked = true },
            onDismissRequest = {
              dismissed = true
              visible = false
            },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("STEP 1 OF 2").assertIsDisplayed()
    composeTestRule.onNodeWithText("Swipe actions").assertIsDisplayed()
    composeTestRule.onNodeWithText("Skip").performClick()
    composeTestRule.onNodeWithText("Next").performClick()
    composeTestRule.onNodeWithContentDescription("Close coachmark").performClick()

    assertTrue(skipped)
    assertTrue(nextClicked)
    assertTrue(dismissed)
    composeTestRule.onNodeWithText("Swipe actions").assertDoesNotExist()
  }
}

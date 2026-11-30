// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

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
class EmptyStateTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun emptyStateRendersContentAndTriggersActions() {
    var primaryClicked = false
    var secondaryClicked = false

    composeTestRule.setContent {
      MehTheme {
        EmptyState(
          icon = MehTheme.icons.Search,
          title = "No results",
          description = "Try clearing your filters.",
          secondaryActionLabel = "Reset",
          onSecondaryActionClick = { secondaryClicked = true },
          primaryActionLabel = "Create",
          onPrimaryActionClick = { primaryClicked = true },
        )
      }
    }

    composeTestRule.onNodeWithText("No results").assertIsDisplayed()
    composeTestRule.onNodeWithText("Try clearing your filters.").assertIsDisplayed()
    composeTestRule.onNodeWithText("Reset").performClick()
    composeTestRule.onNodeWithText("Create").performClick()
    assertTrue(secondaryClicked)
    assertTrue(primaryClicked)
  }
}

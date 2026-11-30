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
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ContextualActionBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun contextualActionBarInvokesClearAndBatchActions() {
    var cleared = false
    var deleted = false
    var disabledClicked = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          ContextualActionBar(
            selectedCount = 3,
            onClearSelection = { cleared = true },
            surface = ContextualActionBarSurface.Brand,
            actions = {
              ContextualActionBarAction(
                icon = MehTheme.icons.TrashCan,
                contentDescription = "Delete selected",
                onClick = { deleted = true },
              )
              ContextualActionBarAction(
                icon = MehTheme.icons.Download,
                contentDescription = "Disabled export",
                enabled = false,
                onClick = { disabledClicked = true },
              )
            },
          )
          ContextualActionBar(
            selectedCount = 7,
            onClearSelection = {},
            clearContentDescription = "Clear inverse selection",
            surface = ContextualActionBarSurface.Inverse,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("3 selected").assertIsDisplayed()
    composeTestRule.onNodeWithText("7 selected").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Delete selected").performClick()
    composeTestRule.onNodeWithContentDescription("Disabled export").performClick()
    composeTestRule.onNodeWithContentDescription("Clear selection").performClick()

    assertTrue(deleted)
    assertFalse(disabledClicked)
    assertTrue(cleared)
  }
}

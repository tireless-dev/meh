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
class BottomSheetTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun bottomSheetHandlesActionsAndDismiss() {
    var primaryClicked = false
    var secondaryClicked = false
    var dismissed = false

    composeTestRule.setContent {
      MehTheme {
        var showDialog by remember { mutableStateOf(true) }
        if (showDialog) {
          BottomSheet(
            label = "Filter",
            title = "Select region",
            onDismissRequest = {
              dismissed = true
              showDialog = false
            },
            primaryButtonText = "Apply",
            onPrimaryButtonClick = { primaryClicked = true },
            secondaryButtonText = "Reset",
            onSecondaryButtonClick = { secondaryClicked = true },
          ) {
            Text(text = "Sheet content")
          }
        }
      }
    }

    composeTestRule.onNodeWithText("Filter").assertIsDisplayed()
    composeTestRule.onNodeWithText("Select region").assertIsDisplayed()
    composeTestRule.onNodeWithText("Sheet content").assertIsDisplayed()

    composeTestRule.onNodeWithText("Apply").performClick()
    assertTrue(primaryClicked)

    composeTestRule.onNodeWithText("Reset").performClick()
    assertTrue(secondaryClicked)

    composeTestRule.onNodeWithContentDescription("Close bottom sheet").performClick()
    assertTrue(dismissed)
    composeTestRule.onNodeWithText("Select region").assertDoesNotExist()
  }
}

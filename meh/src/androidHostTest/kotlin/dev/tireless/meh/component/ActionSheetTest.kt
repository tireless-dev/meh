// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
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
class ActionSheetTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun actionSheetHandlesSelectionDisabledAndCancel() {
    var copied = false
    var disabledClicked = false
    var dismissed = false

    composeTestRule.setContent {
      MehTheme {
        var visible by remember { mutableStateOf(true) }
        if (visible) {
          ActionSheet(
            title = "Actions",
            description = "Choose an operation",
            onDismissRequest = {
              dismissed = true
              visible = false
            },
            actions = listOf(
              ActionSheetAction(
                label = "Copy ID",
                icon = MehTheme.icons.Copy,
                onClick = { copied = true },
              ),
              ActionSheetAction(
                label = "Disabled action",
                enabled = false,
                onClick = { disabledClicked = true },
              ),
              ActionSheetAction(
                label = "Delete",
                danger = true,
                onClick = {},
              ),
            ),
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Actions").assertIsDisplayed()
    composeTestRule.onNodeWithText("Disabled action").performClick()
    assertFalse(disabledClicked)

    composeTestRule.onNodeWithText("Copy ID").performClick()
    assertTrue(copied)
    assertTrue(dismissed)
    composeTestRule.onNodeWithText("Actions").assertDoesNotExist()
  }
}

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
class SpeedDialTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun speedDialExpandsInvokesActionAndCollapses() {
    var exported = false

    composeTestRule.setContent {
      MehTheme {
        var expanded by remember { mutableStateOf(false) }
        SpeedDial(
          expanded = expanded,
          onExpandedChange = { expanded = it },
          actions = listOf(
            SpeedDialAction(
              label = "Export logs",
              icon = MehTheme.icons.Download,
              onClick = { exported = true },
            ),
          ),
        )
      }
    }

    composeTestRule.onNodeWithText("Export logs").assertDoesNotExist()
    composeTestRule.onNodeWithContentDescription("Open actions").performClick()
    composeTestRule.onNodeWithText("Export logs").assertIsDisplayed()
    composeTestRule.onNodeWithText("Export logs").performClick()

    assertTrue(exported)
    composeTestRule.onNodeWithText("Export logs").assertDoesNotExist()
  }
}

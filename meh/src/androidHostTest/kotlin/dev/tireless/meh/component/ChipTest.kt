// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ChipTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun filterChipTogglesSelectionAndRespectsDisabled() {
    var disabledClicked = false

    composeTestRule.setContent {
      MehTheme {
        var selected by remember { mutableStateOf(false) }
        ChipGroup {
          FilterChip(
            label = "Active",
            selected = selected,
            count = 12,
            onClick = { selected = !selected },
          )
          FilterChip(
            label = "Archived",
            selected = false,
            enabled = false,
            onClick = { disabledClicked = true },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Active").assertIsNotSelected()
    composeTestRule.onNodeWithText("Active").performClick()
    composeTestRule.onNodeWithText("Active").assertIsSelected()

    composeTestRule.onNodeWithText("Archived").performClick()
    assertFalse(disabledClicked)
  }
}

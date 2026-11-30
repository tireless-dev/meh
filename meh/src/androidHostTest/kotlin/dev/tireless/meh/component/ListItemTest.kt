// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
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
class ListItemTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun listItemRendersSlotsAndRespectsEnabledClick() {
    var clicked = false
    var disabledClicked = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          ListItem(
            overline = "ACCOUNT",
            headline = "Profile settings",
            supportingText = "Manage email and notifications",
            leadingContent = { Avatar(initials = "JS") },
            trailingContent = { Badge(count = 2) },
            onClick = { clicked = true },
          )
          ListItem(
            headline = "Enterprise audit",
            enabled = false,
            showDivider = false,
            onClick = { disabledClicked = true },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("ACCOUNT").assertIsDisplayed()
    composeTestRule.onNodeWithText("Profile settings").assertIsDisplayed()
    composeTestRule.onNodeWithText("Manage email and notifications").assertIsDisplayed()
    composeTestRule.onNodeWithText("Profile settings").performClick()
    composeTestRule.onNodeWithText("Enterprise audit").performClick()

    assertTrue(clicked)
    assertFalse(disabledClicked)
  }
}

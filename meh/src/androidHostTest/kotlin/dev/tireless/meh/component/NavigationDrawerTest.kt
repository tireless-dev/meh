// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.click
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTouchInput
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
class NavigationDrawerTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun modalNavigationDrawerSelectsItemsAndDismissesOnScrim() {
    var settingsSelected = false
    var disabledClicked = false

    composeTestRule.setContent {
      MehTheme {
        var open by remember { mutableStateOf(true) }
        var current by remember { mutableStateOf("Overview") }
        ModalNavigationDrawer(
          open = open,
          onDismissRequest = { open = false },
          drawerContent = {
            NavigationDrawerSurface(
              header = { Text(text = "Workspace") },
              footer = { Text(text = "v0.2.0") },
            ) {
              NavigationDrawerSectionHeader(title = "MENU")
              NavigationDrawerItem(
                label = "Overview",
                icon = MehTheme.icons.Dashboard,
                selected = current == "Overview",
                onClick = { current = "Overview" },
              )
              NavigationDrawerItem(
                label = "Settings",
                icon = MehTheme.icons.Settings,
                selected = current == "Settings",
                onClick = {
                  current = "Settings"
                  settingsSelected = true
                },
              )
              NavigationDrawerItem(
                label = "Locked",
                enabled = false,
                onClick = { disabledClicked = true },
              )
            }
          },
        ) {
          Text(text = "Main screen")
        }
      }
    }

    composeTestRule.onNodeWithText("Workspace").assertIsDisplayed()
    composeTestRule.onNodeWithText("Overview").assertIsSelected()

    composeTestRule.onNodeWithText("Settings").performClick()
    assertTrue(settingsSelected)
    composeTestRule.onNodeWithText("Settings").assertIsSelected()

    composeTestRule.onNodeWithText("Locked").performClick()
    assertFalse(disabledClicked)

    composeTestRule.onNodeWithContentDescription("Close navigation drawer").performTouchInput {
      click(centerRight)
    }
    composeTestRule.onNodeWithText("Workspace").assertDoesNotExist()
  }
}

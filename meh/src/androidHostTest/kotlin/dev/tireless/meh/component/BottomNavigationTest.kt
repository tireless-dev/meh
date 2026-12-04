// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class BottomNavigationTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun bottomNavigationSwitchesSelectionAndRespectsDisabledItem() {
    var selectedTab = 0

    composeTestRule.setContent {
      MehTheme {
        var current by remember { mutableIntStateOf(0) }
        BottomNavigation {
          BottomNavigationItem(
            label = "Overview",
            icon = MehTheme.icons.Dashboard,
            selected = current == 0,
            onClick = {
              current = 0
              selectedTab = 0
            },
          )
          BottomNavigationItem(
            label = "Activity",
            icon = MehTheme.icons.Activity,
            selected = current == 1,
            onClick = {
              current = 1
              selectedTab = 1
            },
            badge = { Badge(count = 2) },
          )
          BottomNavigationItem(
            label = "Locked",
            icon = MehTheme.icons.Settings,
            selected = current == 2,
            enabled = false,
            alwaysShowLabel = false,
            onClick = {
              current = 2
              selectedTab = 2
            },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Overview").assertIsSelected()
    composeTestRule.onNodeWithText("Activity").performClick()
    composeTestRule.onNodeWithText("Activity").assertIsSelected()
    assertEquals(1, selectedTab)

    composeTestRule.onNodeWithContentDescription("Locked").performClick()
    assertEquals(1, selectedTab)
  }
}

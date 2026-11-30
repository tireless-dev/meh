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
class TopAppBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun topAppBarHandlesNavigationAndActionsAcrossSurfaces() {
    var navigatedUp = false
    var searchClicked = false
    var disabledActionClicked = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          TopAppBar(
            title = "Deployments",
            subtitle = "production",
            navigationIcon = MehTheme.icons.ChevronLeft,
            navigationContentDescription = "Go back",
            onNavigationClick = { navigatedUp = true },
            actions = {
              TopAppBarAction(
                icon = MehTheme.icons.Search,
                contentDescription = "Search deployments",
                selected = true,
                onClick = { searchClicked = true },
              )
              TopAppBarAction(
                icon = MehTheme.icons.Settings,
                contentDescription = "Disabled settings",
                enabled = false,
                onClick = { disabledActionClicked = true },
              )
            },
          )
          TopAppBar(
            title = "Centered Title",
            subtitle = "Details",
            navigationIcon = MehTheme.icons.Close,
            onNavigationClick = {},
            centerTitle = true,
            surface = TopAppBarSurface.Inverse,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Deployments").assertIsDisplayed()
    composeTestRule.onNodeWithText("production").assertIsDisplayed()
    composeTestRule.onNodeWithText("Centered Title").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Go back").performClick()
    composeTestRule.onNodeWithContentDescription("Search deployments").performClick()
    composeTestRule.onNodeWithContentDescription("Disabled settings").performClick()

    assertTrue(navigatedUp)
    assertTrue(searchClicked)
    assertFalse(disabledActionClicked)
  }
}

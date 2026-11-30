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
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class LargeTopAppBarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun largeTopAppBarRendersExpandedAndCollapsedStates() {
    var backClicked = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          LargeTopAppBar(
            title = "Expanded Title",
            subtitle = "Expanded subtitle",
            collapsedFraction = 0f,
            navigationIcon = MehTheme.icons.ChevronLeft,
            navigationContentDescription = "Back expanded",
            onNavigationClick = { backClicked = true },
          )
          LargeTopAppBar(
            title = "Collapsed Title",
            collapsedFraction = 1f,
            surface = TopAppBarSurface.Inverse,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Expanded Title").assertIsDisplayed()
    composeTestRule.onNodeWithText("Expanded subtitle").assertIsDisplayed()
    composeTestRule.onNodeWithText("Collapsed Title").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Back expanded").performClick()
    assertTrue(backClicked)
  }
}

// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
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
class ScaffoldTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun scaffoldRendersAllSlotsAndCenterFab() {
    var fabClicked = false

    composeTestRule.setContent {
      MehTheme {
        Scaffold(
          topBar = { TopAppBar(title = "Clusters") },
          bottomBar = {
            BottomNavigation {
              BottomNavigationItem(
                label = "Home",
                icon = MehTheme.icons.Dashboard,
                selected = true,
                onClick = {},
              )
            }
          },
          floatingActionButton = {
            FloatingActionButton(
              icon = MehTheme.icons.Add,
              contentDescription = "Add cluster",
              onClick = { fabClicked = true },
            )
          },
          floatingActionButtonPosition = FabPosition.Center,
          snackbarHost = { Snackbar(message = "Synced") },
        ) { innerPadding ->
          Text(
            text = "Body content",
            modifier = Modifier.padding(innerPadding),
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Clusters").assertIsDisplayed()
    composeTestRule.onNodeWithText("Home").assertIsDisplayed()
    composeTestRule.onNodeWithText("Body content").assertIsDisplayed()
    composeTestRule.onNodeWithText("Synced").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Add cluster").performClick()
    assertTrue(fabClicked)
  }
}

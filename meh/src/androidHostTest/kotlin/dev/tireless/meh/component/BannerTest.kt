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
class BannerTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun bannerRendersAllKindsAndInvokesActionAndDismiss() {
    var actionClicked = false
    var dismissed = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          Banner(
            message = "Update available",
            kind = BannerKind.Info,
            actionLabel = "Update",
            onActionClick = { actionClicked = true },
            onDismiss = { dismissed = true },
          )
          Banner(message = "Synced", kind = BannerKind.Success)
          Banner(message = "Offline", kind = BannerKind.Warning)
          Banner(message = "Failed", kind = BannerKind.Error)
          Banner(message = "Maintenance", kind = BannerKind.Inverse)
        }
      }
    }

    composeTestRule.onNodeWithText("Update available").assertIsDisplayed()
    composeTestRule.onNodeWithText("Synced").assertIsDisplayed()
    composeTestRule.onNodeWithText("Offline").assertIsDisplayed()
    composeTestRule.onNodeWithText("Failed").assertIsDisplayed()
    composeTestRule.onNodeWithText("Maintenance").assertIsDisplayed()

    composeTestRule.onNodeWithText("Update").performClick()
    composeTestRule.onNodeWithContentDescription("Dismiss banner").performClick()

    assertTrue(actionClicked)
    assertTrue(dismissed)
  }
}

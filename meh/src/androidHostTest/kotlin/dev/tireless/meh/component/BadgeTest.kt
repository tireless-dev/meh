// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class BadgeTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun badgeFormatsCountsCapsMaxAndHidesZeroByDefault() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          Badge(count = 0)
          Badge(count = 0, showZero = true)
          Badge(count = 150, maxCount = 99)
          Badge(text = "BETA", kind = BadgeKind.Primary)
          Badge(kind = BadgeKind.Success, contentDescription = "Online status")
        }
      }
    }

    composeTestRule.onNodeWithText("0").assertIsDisplayed()
    composeTestRule.onNodeWithText("99+").assertIsDisplayed()
    composeTestRule.onNodeWithText("BETA").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Online status").assertIsDisplayed()
  }
}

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
class AvatarTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun avatarFormatsInitialsAndSupportsFallbackAndBadge() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          Avatar(initials = "jerry", size = AvatarSize.Small, color = AvatarColor.Blue)
          Avatar(initials = "mk", size = AvatarSize.Large, color = AvatarColor.Magenta)
          Avatar(
            color = AvatarColor.Green,
            contentDescription = "Anonymous user",
            badge = { Badge(kind = BadgeKind.Success) },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("JE").assertIsDisplayed()
    composeTestRule.onNodeWithText("MK").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Anonymous user").assertIsDisplayed()
  }
}

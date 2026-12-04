// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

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
class AvatarGroupTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun avatarGroupCapsVisibleItemsAndDisplaysOverflowCount() {
    val items = listOf(
      AvatarGroupItem(initials = "JS", color = AvatarColor.Blue),
      AvatarGroupItem(initials = "AL", color = AvatarColor.Teal),
      AvatarGroupItem(initials = "MK", color = AvatarColor.Purple),
      AvatarGroupItem(initials = "RN", color = AvatarColor.Green),
      AvatarGroupItem(initials = "TK", color = AvatarColor.Magenta),
    )

    composeTestRule.setContent {
      MehTheme {
        AvatarGroup(
          items = items,
          maxVisible = 3,
          size = AvatarSize.Medium,
        )
      }
    }

    composeTestRule.onNodeWithText("JS").assertIsDisplayed()
    composeTestRule.onNodeWithText("AL").assertIsDisplayed()
    composeTestRule.onNodeWithText("MK").assertIsDisplayed()
    composeTestRule.onNodeWithText("RN").assertDoesNotExist()
    composeTestRule.onNodeWithText("+2").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("2 more").assertIsDisplayed()
  }
}

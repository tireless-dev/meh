// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class SkeletonTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun skeletonPlaceholdersRenderAnimatedAndStaticVariants() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          SkeletonAvatar(
            size = AvatarSize.Large,
            animated = true,
            modifier = Modifier.testTag("skeleton-avatar"),
          )
          SkeletonText(
            lines = 1,
            heading = true,
            animated = false,
            modifier = Modifier.testTag("skeleton-heading"),
          )
          SkeletonText(
            lines = 3,
            animated = true,
            modifier = Modifier.testTag("skeleton-text"),
          )
          SkeletonPlaceholder(
            animated = false,
            modifier = Modifier
              .fillMaxWidth()
              .height(48.dp)
              .testTag("skeleton-block"),
          )
        }
      }
    }

    composeTestRule.onNodeWithTag("skeleton-avatar").assertIsDisplayed()
    composeTestRule.onNodeWithTag("skeleton-heading").assertIsDisplayed()
    composeTestRule.onNodeWithTag("skeleton-text").assertIsDisplayed()
    composeTestRule.onNodeWithTag("skeleton-block").assertIsDisplayed()
  }
}

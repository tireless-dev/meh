// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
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
class SectionHeaderTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun sectionHeaderRendersTitleSubtitleAndAction() {
    var actionClicked = false

    composeTestRule.setContent {
      MehTheme {
        SectionHeader(
          title = "Clusters",
          subtitle = "4 active regions",
          actionLabel = "See all",
          onActionClick = { actionClicked = true },
          showDivider = true,
        )
      }
    }

    composeTestRule.onNodeWithText("Clusters").assertIsDisplayed()
    composeTestRule.onNodeWithText("4 active regions").assertIsDisplayed()
    composeTestRule.onNodeWithText("See all").performClick()
    assertTrue(actionClicked)
  }
}

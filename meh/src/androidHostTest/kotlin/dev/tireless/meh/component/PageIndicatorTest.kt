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
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class PageIndicatorTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun pageIndicatorSupportsAllStylesAndPageClick() {
    var clickedPage = -1

    composeTestRule.setContent {
      MehTheme {
        Column {
          PageIndicator(
            pageCount = 4,
            currentPage = 1,
            style = PageIndicatorStyle.Bars,
            onPageClick = { clickedPage = it },
          )
          PageIndicator(
            pageCount = 3,
            currentPage = 0,
            style = PageIndicatorStyle.Dots,
          )
          PageIndicator(
            pageCount = 5,
            currentPage = 2,
            style = PageIndicatorStyle.Counter,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("3 / 5").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Page 4").performClick()
    assertEquals(3, clickedPage)
  }
}

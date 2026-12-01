// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.text.BasicText
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class CarouselTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun rendersFirstSlideAndNavigatesViaPageIndicator() {
    composeTestRule.setContent {
      MehTheme {
        Carousel(itemCount = 3) { index ->
          BasicText("Slide ${index + 1}")
        }
      }
    }

    composeTestRule.onNodeWithText("Slide 1").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Page 2").performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("Slide 2").assertIsDisplayed()
  }

  @Test
  fun handlesEmptyCarouselGracefully() {
    composeTestRule.setContent {
      MehTheme {
        Carousel(itemCount = 0) { index ->
          BasicText("Slide $index")
        }
      }
    }

    composeTestRule.waitForIdle()
  }
}

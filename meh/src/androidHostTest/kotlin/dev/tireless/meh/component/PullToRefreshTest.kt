// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import dev.tireless.meh.theme.MehTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class PullToRefreshTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun pullToRefreshBoxDisplaysRefreshingIndicatorAndContent() {
    composeTestRule.setContent {
      MehTheme {
        PullToRefreshBox(
          isRefreshing = true,
          onRefresh = {},
          refreshingLabel = "Syncing clusters...",
        ) {
          Text(text = "Cluster list")
        }
      }
    }

    composeTestRule.onNodeWithText("Syncing clusters...").assertIsDisplayed()
    composeTestRule.onNodeWithText("Cluster list").assertIsDisplayed()
  }

  @Test
  fun pullToRefreshIndicatorShowsPullAndReleaseLabels() {
    composeTestRule.setContent {
      MehTheme {
        Column(modifier = Modifier.fillMaxWidth()) {
          PullToRefreshIndicator(
            isRefreshing = false,
            progress = 0.4f,
            pullLabel = "Pull down",
          )
          PullToRefreshIndicator(
            isRefreshing = false,
            progress = 1f,
            releaseLabel = "Release now",
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Pull down").assertIsDisplayed()
    composeTestRule.onNodeWithText("Release now").assertIsDisplayed()
  }
}

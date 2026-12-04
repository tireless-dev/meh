// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
class DividerTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun horizontalAndVerticalDividersRenderAcrossEmphasesAndCustomColor() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          HorizontalDivider(
            emphasis = DividerEmphasis.Subtle,
            modifier = Modifier.testTag("h-subtle"),
          )
          HorizontalDivider(
            emphasis = DividerEmphasis.Layer,
            startIndent = 16.dp,
            modifier = Modifier.testTag("h-layer"),
          )
          HorizontalDivider(
            emphasis = DividerEmphasis.Strong,
            color = Color.Red,
            modifier = Modifier.testTag("h-custom"),
          )
          Row(modifier = Modifier.height(24.dp)) {
            VerticalDivider(
              emphasis = DividerEmphasis.Subtle,
              modifier = Modifier.testTag("v-subtle"),
            )
            VerticalDivider(
              emphasis = DividerEmphasis.Strong,
              topIndent = 4.dp,
              bottomIndent = 4.dp,
              modifier = Modifier.testTag("v-strong"),
            )
          }
        }
      }
    }

    composeTestRule.onNodeWithTag("h-subtle").assertIsDisplayed()
    composeTestRule.onNodeWithTag("h-layer").assertIsDisplayed()
    composeTestRule.onNodeWithTag("h-custom").assertIsDisplayed()
    composeTestRule.onNodeWithTag("v-subtle").assertIsDisplayed()
    composeTestRule.onNodeWithTag("v-strong").assertIsDisplayed()
  }
}

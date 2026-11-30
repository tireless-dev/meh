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
class CardTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun cardRendersAllSlotsAndHandlesClickAndFooterAction() {
    var cardClicked = false
    var footerClicked = false

    composeTestRule.setContent {
      MehTheme {
        Card(
          overline = "CLUSTER",
          title = "us-east-1",
          subtitle = "4 nodes",
          media = { Text(text = "Media banner") },
          headerAction = { Tag(text = "Healthy", type = TagType.Green) },
          onClick = { cardClicked = true },
          footer = {
            CardFooterAction(
              text = "Logs",
              kind = ButtonKind.Ghost,
              onClick = {},
            )
            CardFooterAction(
              text = "Scale",
              kind = ButtonKind.Primary,
              onClick = { footerClicked = true },
            )
          },
        ) {
          Text(text = "Body summary")
        }
      }
    }

    composeTestRule.onNodeWithText("CLUSTER").assertIsDisplayed()
    composeTestRule.onNodeWithText("us-east-1").assertIsDisplayed()
    composeTestRule.onNodeWithText("4 nodes").assertIsDisplayed()
    composeTestRule.onNodeWithText("Media banner").assertIsDisplayed()
    composeTestRule.onNodeWithText("Healthy").assertIsDisplayed()
    composeTestRule.onNodeWithText("Body summary").assertIsDisplayed()

    composeTestRule.onNodeWithText("Body summary").performClick()
    composeTestRule.onNodeWithText("Scale").performClick()

    assertTrue(cardClicked)
    assertTrue(footerClicked)
  }
}

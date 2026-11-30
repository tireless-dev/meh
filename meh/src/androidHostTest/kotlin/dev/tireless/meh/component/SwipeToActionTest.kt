// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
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
class SwipeToActionTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun swipeToActionTriggersRevealedStartAndEndActionsAndCloses() {
    var deleted = false
    var exported = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          SwipeToAction(
            initialReveal = SwipeRevealState.EndRevealed,
            endActions = listOf(
              SwipeAction(
                label = "Delete",
                icon = MehTheme.icons.TrashCan,
                kind = SwipeActionKind.Danger,
                onClick = { deleted = true },
              ),
            ),
          ) {
            Text(text = "End swipe row")
          }

          SwipeToAction(
            initialReveal = SwipeRevealState.StartRevealed,
            startActions = listOf(
              SwipeAction(
                label = "Export",
                icon = MehTheme.icons.Download,
                kind = SwipeActionKind.Primary,
                onClick = { exported = true },
              ),
            ),
          ) {
            Text(text = "Start swipe row")
          }
        }
      }
    }

    composeTestRule.onNodeWithText("Delete").assertIsDisplayed()
    composeTestRule.onNodeWithText("Delete").performClick()
    assertTrue(deleted)
    composeTestRule.onNodeWithText("Delete").assertDoesNotExist()
    composeTestRule.onNodeWithText("End swipe row").assertIsDisplayed()

    composeTestRule.onNodeWithText("Export").assertIsDisplayed()
    composeTestRule.onNodeWithText("Export").performClick()
    assertTrue(exported)
    composeTestRule.onNodeWithText("Export").assertDoesNotExist()
    composeTestRule.onNodeWithText("Start swipe row").assertIsDisplayed()
  }
}

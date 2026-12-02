// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w900dp-h600dp-xxhdpi")
class AdaptiveScaffoldTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  private val destinations = listOf(
    AdaptiveNavigationItem(id = "home", label = "Home", icon = Icons.Dashboard),
    AdaptiveNavigationItem(id = "alerts", label = "Alerts", icon = Icons.Notification, badgeCount = 4),
    AdaptiveNavigationItem(id = "settings", label = "Settings", icon = Icons.Settings, badgeDot = true),
  )

  @Test
  fun calculatesWindowSizeClassAcrossBreakpoints() {
    val compact = WindowSizeClass.calculateFromSize(width = 390.dp, height = 400.dp)
    assertEquals(WindowWidthSizeClass.Compact, compact.widthSizeClass)
    assertEquals(WindowHeightSizeClass.Compact, compact.heightSizeClass)

    val medium = WindowSizeClass.calculateFromSize(width = 700.dp, height = 700.dp)
    assertEquals(WindowWidthSizeClass.Medium, medium.widthSizeClass)
    assertEquals(WindowHeightSizeClass.Medium, medium.heightSizeClass)

    val expanded = WindowSizeClass.calculateFromSize(width = 1024.dp, height = 960.dp)
    assertEquals(WindowWidthSizeClass.Expanded, expanded.widthSizeClass)
    assertEquals(WindowHeightSizeClass.Expanded, expanded.heightSizeClass)
  }

  @Test
  fun compactViewportUsesBottomBarAndSelectsDestination() {
    var selected by mutableStateOf("home")
    var observedClass by mutableStateOf<WindowWidthSizeClass?>(null)

    composeTestRule.setContent {
      MehTheme {
        Box(modifier = Modifier.size(width = 400.dp, height = 500.dp)) {
          AdaptiveScaffold(
            items = destinations,
            selectedItemId = selected,
            onItemSelect = { selected = it.id },
          ) { sizeClass, padding ->
            observedClass = sizeClass.widthSizeClass
            BasicText("Content: $selected", modifier = Modifier.padding(padding))
          }
        }
      }
    }

    assertEquals(WindowWidthSizeClass.Compact, observedClass)
    composeTestRule.onNodeWithText("Content: home").assertIsDisplayed()
    composeTestRule.onNodeWithText("Alerts").performClick()
    assertEquals("alerts", selected)
  }

  @Test
  fun mediumViewportUsesNavigationRail() {
    var selected by mutableStateOf("home")
    var observedClass by mutableStateOf<WindowWidthSizeClass?>(null)

    composeTestRule.setContent {
      MehTheme {
        Box(modifier = Modifier.size(width = 700.dp, height = 500.dp)) {
          AdaptiveScaffold(
            items = destinations,
            selectedItemId = selected,
            onItemSelect = { selected = it.id },
          ) { sizeClass, padding ->
            observedClass = sizeClass.widthSizeClass
            BasicText("Rail: $selected", modifier = Modifier.padding(padding))
          }
        }
      }
    }

    assertEquals(WindowWidthSizeClass.Medium, observedClass)
    composeTestRule.onNodeWithText("Settings").performClick()
    assertEquals("settings", selected)
  }

  @Test
  fun expandedViewportUsesPermanentDrawer() {
    var selected by mutableStateOf("home")
    var observedClass by mutableStateOf<WindowWidthSizeClass?>(null)

    composeTestRule.setContent {
      MehTheme {
        Box(modifier = Modifier.size(width = 880.dp, height = 500.dp)) {
          AdaptiveScaffold(
            items = destinations,
            selectedItemId = selected,
            onItemSelect = { selected = it.id },
            drawerHeader = { BasicText("Workspace") },
          ) { sizeClass, padding ->
            observedClass = sizeClass.widthSizeClass
            BasicText("Drawer: $selected", modifier = Modifier.padding(padding))
          }
        }
      }
    }

    assertEquals(WindowWidthSizeClass.Expanded, observedClass)
    composeTestRule.onNodeWithText("Workspace").assertIsDisplayed()
    composeTestRule.onNodeWithText("Alerts").performClick()
    assertEquals("alerts", selected)
  }
}

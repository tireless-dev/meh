// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import dev.tireless.meh.theme.MehTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class MobileComponentsTest {

  @get:Rule
  val composeTestRule = createComposeRule()

  @Test
  fun badgeFormatsCountsCapsMaxAndHidesZeroByDefault() {
    composeTestRule.setContent {
      MehTheme {
        Column {
          Badge(count = 0)
          Badge(count = 0, showZero = true)
          Badge(count = 150, maxCount = 99)
          Badge(text = "BETA", kind = BadgeKind.Primary)
          Badge(kind = BadgeKind.Success, contentDescription = "Online status")
        }
      }
    }

    composeTestRule.onNodeWithText("0").assertIsDisplayed()
    composeTestRule.onNodeWithText("99+").assertIsDisplayed()
    composeTestRule.onNodeWithText("BETA").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Online status").assertIsDisplayed()
  }

  @Test
  fun floatingActionButtonHandlesClickDisabledAndCollapsedExtended() {
    var primaryClicks = 0
    var disabledClicks = 0
    var extendedClicks = 0
    var collapsedClicks = 0

    composeTestRule.setContent {
      MehTheme {
        Column {
          FloatingActionButton(
            icon = MehTheme.icons.Add,
            contentDescription = "Create record",
            onClick = { primaryClicks++ },
          )
          FloatingActionButton(
            icon = MehTheme.icons.Add,
            contentDescription = "Disabled action",
            enabled = false,
            kind = FabKind.Tertiary,
            onClick = { disabledClicks++ },
          )
          ExtendedFloatingActionButton(
            text = "Compose",
            icon = MehTheme.icons.Add,
            kind = FabKind.Secondary,
            onClick = { extendedClicks++ },
          )
          ExtendedFloatingActionButton(
            text = "Collapsed action",
            icon = MehTheme.icons.Filter,
            expanded = false,
            kind = FabKind.Danger,
            onClick = { collapsedClicks++ },
          )
        }
      }
    }

    composeTestRule.onNodeWithContentDescription("Create record").performClick()
    composeTestRule.onNodeWithContentDescription("Disabled action").performClick()
    composeTestRule.onNodeWithText("Compose").performClick()
    composeTestRule.onNodeWithContentDescription("Collapsed action").performClick()

    assertEquals(1, primaryClicks)
    assertEquals(0, disabledClicks)
    assertEquals(1, extendedClicks)
    assertEquals(1, collapsedClicks)
  }

  @Test
  fun topAppBarHandlesNavigationAndActionsAcrossSurfaces() {
    var navigatedUp = false
    var searchClicked = false
    var disabledActionClicked = false

    composeTestRule.setContent {
      MehTheme {
        Column {
          TopAppBar(
            title = "Deployments",
            subtitle = "production",
            navigationIcon = MehTheme.icons.ChevronLeft,
            navigationContentDescription = "Go back",
            onNavigationClick = { navigatedUp = true },
            actions = {
              TopAppBarAction(
                icon = MehTheme.icons.Search,
                contentDescription = "Search deployments",
                selected = true,
                onClick = { searchClicked = true },
              )
              TopAppBarAction(
                icon = MehTheme.icons.Settings,
                contentDescription = "Disabled settings",
                enabled = false,
                onClick = { disabledActionClicked = true },
              )
            },
          )
          TopAppBar(
            title = "Centered Title",
            subtitle = "Details",
            navigationIcon = MehTheme.icons.Close,
            onNavigationClick = {},
            centerTitle = true,
            surface = TopAppBarSurface.Inverse,
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Deployments").assertIsDisplayed()
    composeTestRule.onNodeWithText("production").assertIsDisplayed()
    composeTestRule.onNodeWithText("Centered Title").assertIsDisplayed()
    composeTestRule.onNodeWithContentDescription("Go back").performClick()
    composeTestRule.onNodeWithContentDescription("Search deployments").performClick()
    composeTestRule.onNodeWithContentDescription("Disabled settings").performClick()

    assertTrue(navigatedUp)
    assertTrue(searchClicked)
    assertFalse(disabledActionClicked)
  }

  @Test
  fun bottomNavigationSwitchesSelectionAndRespectsDisabledItem() {
    var selectedTab = 0

    composeTestRule.setContent {
      MehTheme {
        var current by remember { mutableIntStateOf(0) }
        BottomNavigation {
          BottomNavigationItem(
            label = "Overview",
            icon = MehTheme.icons.Dashboard,
            selected = current == 0,
            onClick = {
              current = 0
              selectedTab = 0
            },
          )
          BottomNavigationItem(
            label = "Activity",
            icon = MehTheme.icons.Activity,
            selected = current == 1,
            onClick = {
              current = 1
              selectedTab = 1
            },
            badge = { Badge(count = 2) },
          )
          BottomNavigationItem(
            label = "Locked",
            icon = MehTheme.icons.Settings,
            selected = current == 2,
            enabled = false,
            alwaysShowLabel = false,
            onClick = {
              current = 2
              selectedTab = 2
            },
          )
        }
      }
    }

    composeTestRule.onNodeWithText("Overview").assertIsSelected()
    composeTestRule.onNodeWithText("Activity").performClick()
    composeTestRule.onNodeWithText("Activity").assertIsSelected()
    assertEquals(1, selectedTab)

    composeTestRule.onNodeWithContentDescription("Locked").performClick()
    assertEquals(1, selectedTab)
  }

  @Test
  fun bottomSheetSurfaceAndModalDialogHandleActionsAndDismiss() {
    var primaryClicked = false
    var secondaryClicked = false
    var dismissed = false

    composeTestRule.setContent {
      MehTheme {
        var showDialog by remember { mutableStateOf(true) }
        if (showDialog) {
          BottomSheet(
            label = "Filter",
            title = "Select region",
            onDismissRequest = {
              dismissed = true
              showDialog = false
            },
            primaryButtonText = "Apply",
            onPrimaryButtonClick = { primaryClicked = true },
            secondaryButtonText = "Reset",
            onSecondaryButtonClick = { secondaryClicked = true },
          ) {
            Text(text = "Sheet content")
          }
        }
      }
    }

    composeTestRule.onNodeWithText("Filter").assertIsDisplayed()
    composeTestRule.onNodeWithText("Select region").assertIsDisplayed()
    composeTestRule.onNodeWithText("Sheet content").assertIsDisplayed()

    composeTestRule.onNodeWithText("Apply").performClick()
    assertTrue(primaryClicked)

    composeTestRule.onNodeWithText("Reset").performClick()
    assertTrue(secondaryClicked)

    composeTestRule.onNodeWithContentDescription("Close bottom sheet").performClick()
    assertTrue(dismissed)
    composeTestRule.onNodeWithText("Select region").assertDoesNotExist()
  }
}

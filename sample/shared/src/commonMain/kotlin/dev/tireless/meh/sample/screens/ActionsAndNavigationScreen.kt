// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Breadcrumb
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.ComboButton
import dev.tireless.meh.component.ContentSwitcher
import dev.tireless.meh.component.Header
import dev.tireless.meh.component.HeaderGlobalAction
import dev.tireless.meh.component.HeaderNavItem
import dev.tireless.meh.component.HeaderPanel
import dev.tireless.meh.component.IconButton
import dev.tireless.meh.component.IconContentSwitcher
import dev.tireless.meh.component.Link
import dev.tireless.meh.component.MenuButton
import dev.tireless.meh.component.MenuButtonKind
import dev.tireless.meh.component.MenuDivider
import dev.tireless.meh.component.MenuItem
import dev.tireless.meh.component.MenuItemKind
import dev.tireless.meh.component.MenuSelectableItem
import dev.tireless.meh.component.MenuSurface
import dev.tireless.meh.component.OverflowMenu
import dev.tireless.meh.component.Pagination
import dev.tireless.meh.component.PaginationNav
import dev.tireless.meh.component.SideNav
import dev.tireless.meh.component.SideNavDivider
import dev.tireless.meh.component.SideNavItem
import dev.tireless.meh.component.SwitcherItem
import dev.tireless.meh.component.TabVariant
import dev.tireless.meh.component.Tabs
import dev.tireless.meh.component.Text
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.LinkSize
import dev.tireless.meh.theme.MehTheme

@Composable
fun ActionsAndNavigationContent(route: SampleRoute) {
  when (route) {
    SampleRoute.Button -> ButtonShowcase()
    SampleRoute.IconButton -> IconButtonShowcase()
    SampleRoute.Menu -> MenusShowcase()
    SampleRoute.Link -> LinkShowcase()
    SampleRoute.Breadcrumb -> BreadcrumbShowcase()
    SampleRoute.Tabs -> TabsShowcase()
    SampleRoute.ContentSwitcher -> ContentSwitcherShowcase()
    SampleRoute.Pagination -> PaginationShowcase()
    SampleRoute.UiShell -> UiShellShowcase()
    else -> Unit
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ButtonShowcase() {
  var clickCount by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.Button.title,
    subtitle = SampleRoute.Button.subtitle,
  ) {
    ShowcaseSection(
      title = "Button Kinds",
      description = "Clicked $clickCount times",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(text = "Primary", kind = ButtonKind.Primary, onClick = { clickCount++ })
        Button(text = "Secondary", kind = ButtonKind.Secondary, onClick = { clickCount++ })
        Button(text = "Tertiary", kind = ButtonKind.Tertiary, onClick = { clickCount++ })
        Button(text = "Ghost", kind = ButtonKind.Ghost, onClick = { clickCount++ })
        Button(text = "Danger", kind = ButtonKind.Danger.Primary, onClick = { clickCount++ })
        Button(text = "Danger Tertiary", kind = ButtonKind.Danger.Tertiary, onClick = { clickCount++ })
        Button(text = "Danger Ghost", kind = ButtonKind.Danger.Ghost, onClick = { clickCount++ })
        Button(text = "Disabled", enabled = false, onClick = {})
      }
    }

    ShowcaseSection(title = "Button Sizes & Icons") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        Button(text = "Small", size = ControlSize.Small, icon = CarbonIcons.Add, onClick = { clickCount++ })
        Button(text = "Medium", size = ControlSize.Medium, icon = CarbonIcons.Add, onClick = { clickCount++ })
        Button(text = "Large", size = ControlSize.Large, icon = CarbonIcons.ArrowRight, onClick = { clickCount++ })
        Button(
          text = "Extra Large",
          size = ControlSize.XLarge,
          kind = ButtonKind.Secondary,
          icon = CarbonIcons.Launch,
          onClick = { clickCount++ },
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IconButtonShowcase() {
  var selectedIconIndex by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.IconButton.title,
    subtitle = SampleRoute.IconButton.subtitle,
  ) {
    ShowcaseSection(title = "Icon Buttons") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        IconButton(
          icon = CarbonIcons.Add,
          label = "Add item",
          kind = ButtonKind.Primary,
          onClick = { selectedIconIndex = 0 },
        )
        IconButton(
          icon = CarbonIcons.Edit,
          label = "Edit",
          kind = ButtonKind.Secondary,
          onClick = { selectedIconIndex = 1 },
        )
        IconButton(
          icon = CarbonIcons.Download,
          label = "Download",
          kind = ButtonKind.Tertiary,
          onClick = { selectedIconIndex = 2 },
        )
        IconButton(
          icon = CarbonIcons.Favorite,
          label = "Favorite",
          kind = ButtonKind.Ghost,
          selected = selectedIconIndex == 3,
          onClick = { selectedIconIndex = if (selectedIconIndex == 3) -1 else 3 },
        )
        IconButton(
          icon = CarbonIcons.TrashCan,
          label = "Disabled",
          kind = ButtonKind.Ghost,
          enabled = false,
          onClick = {},
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MenusShowcase() {
  var lastAction by remember { mutableStateOf("No menu action triggered yet") }
  var primaryExpanded by remember { mutableStateOf(false) }
  var tertiaryExpanded by remember { mutableStateOf(false) }
  var comboExpanded by remember { mutableStateOf(false) }
  var overflowExpanded by remember { mutableStateOf(false) }
  var autoSave by remember { mutableStateOf(true) }
  var lineWrap by remember { mutableStateOf(false) }

  ShowcasePage(
    title = SampleRoute.Menu.title,
    subtitle = SampleRoute.Menu.subtitle,
  ) {
    ShowcaseSection(
      title = "Menu Button, Combo Button & Overflow Menu",
      description = "Last action: $lastAction",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        MenuButton(
          text = "Actions",
          expanded = primaryExpanded,
          onExpandedChange = { primaryExpanded = it },
        ) {
          MenuItem(text = "New file", onClick = {
            lastAction = "New file"
            primaryExpanded = false
          })
          MenuItem(text = "Duplicate", onClick = {
            lastAction = "Duplicate"
            primaryExpanded = false
          })
          MenuDivider()
          MenuItem(
            text = "Delete",
            kind = MenuItemKind.Danger,
            onClick = {
              lastAction = "Delete"
              primaryExpanded = false
            },
          )
        }

        MenuButton(
          text = "Tertiary Menu",
          kind = MenuButtonKind.Tertiary,
          expanded = tertiaryExpanded,
          onExpandedChange = { tertiaryExpanded = it },
        ) {
          MenuItem(text = "Export CSV", onClick = {
            lastAction = "Export CSV"
            tertiaryExpanded = false
          })
          MenuItem(text = "Export JSON", onClick = {
            lastAction = "Export JSON"
            tertiaryExpanded = false
          })
        }

        ComboButton(
          text = "Deploy",
          onClick = { lastAction = "Primary Deploy clicked" },
          expanded = comboExpanded,
          onExpandedChange = { comboExpanded = it },
        ) {
          MenuItem(text = "Deploy to Staging", onClick = {
            lastAction = "Deploy to Staging"
            comboExpanded = false
          })
          MenuItem(text = "Deploy to Production", onClick = {
            lastAction = "Deploy to Production"
            comboExpanded = false
          })
        }

        OverflowMenu(
          expanded = overflowExpanded,
          onExpandedChange = { overflowExpanded = it },
        ) {
          MenuItem(text = "Rename", onClick = {
            lastAction = "Rename"
            overflowExpanded = false
          })
          MenuItem(text = "Share", onClick = {
            lastAction = "Share"
            overflowExpanded = false
          })
          MenuDivider()
          MenuItem(
            text = "Archive",
            kind = MenuItemKind.Danger,
            onClick = {
              lastAction = "Archive"
              overflowExpanded = false
            },
          )
        }
      }
    }

    ShowcaseSection(title = "Inline Menu Surface with Selectable Items") {
      MenuSurface {
        MenuItem(text = "Cut", onClick = { lastAction = "Cut" })
        MenuItem(text = "Copy", onClick = { lastAction = "Copy" })
        MenuDivider()
        MenuSelectableItem(
          text = "Auto-save",
          selected = autoSave,
          onSelectedChange = {
            autoSave = it
            lastAction = "Auto-save: $it"
          },
        )
        MenuSelectableItem(
          text = "Word wrap",
          selected = lineWrap,
          onSelectedChange = {
            lineWrap = it
            lastAction = "Word wrap: $it"
          },
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LinkShowcase() {
  var lastClicked by remember { mutableStateOf("Click a link to test") }
  var visited by remember { mutableStateOf(false) }

  ShowcasePage(
    title = SampleRoute.Link.title,
    subtitle = SampleRoute.Link.subtitle,
  ) {
    ShowcaseSection(
      title = "Links",
      description = lastClicked,
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing05),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Link(
          text = "Small link",
          size = LinkSize.Small,
          onClick = { lastClicked = "Small link clicked" },
        )
        Link(
          text = "Medium link",
          size = LinkSize.Medium,
          onClick = { lastClicked = "Medium link clicked" },
        )
        Link(
          text = "Large with icon",
          size = LinkSize.Large,
          icon = CarbonIcons.ArrowRight,
          onClick = { lastClicked = "Large link clicked" },
        )
        Link(
          text = "Inline link",
          inline = true,
          onClick = { lastClicked = "Inline link clicked" },
        )
        Link(
          text = if (visited) "Visited link" else "Click to mark visited",
          visited = visited,
          onClick = {
            visited = true
            lastClicked = "Marked link as visited"
          },
        )
        Link(
          text = "Disabled link",
          enabled = false,
          onClick = {},
        )
      }
    }
  }
}

@Composable
private fun BreadcrumbShowcase() {
  var lastClicked by remember { mutableStateOf("Click a breadcrumb item to test") }

  ShowcasePage(
    title = SampleRoute.Breadcrumb.title,
    subtitle = SampleRoute.Breadcrumb.subtitle,
  ) {
    ShowcaseSection(
      title = "Breadcrumb",
      description = lastClicked,
    ) {
      Breadcrumb(
        items = listOf("Home", "Components", "Navigation", "Breadcrumb"),
        onItemClick = { index -> lastClicked = "Breadcrumb index $index clicked" },
      )
    }
  }
}

@Composable
private fun TabsShowcase() {
  var lineTab by remember { mutableIntStateOf(0) }
  var containedTab by remember { mutableIntStateOf(1) }

  ShowcasePage(
    title = SampleRoute.Tabs.title,
    subtitle = SampleRoute.Tabs.subtitle,
  ) {
    ShowcaseSection(title = "Line Tabs") {
      val tabs = listOf("Overview", "Specifications", "Usage", "Accessibility")
      Tabs(
        selectedIndex = lineTab,
        onTabSelect = { lineTab = it },
        tabs = tabs,
        variant = TabVariant.Line,
      )
      Text(
        text = "Selected tab: ${tabs[lineTab]}",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(title = "Contained Tabs") {
      val tabs = listOf("Design", "Code", "Tokens")
      Tabs(
        selectedIndex = containedTab,
        onTabSelect = { containedTab = it },
        tabs = tabs,
        variant = TabVariant.Contained,
      )
      Text(
        text = "Selected contained tab: ${tabs[containedTab]}",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textSecondary,
      )
    }
  }
}

@Composable
private fun ContentSwitcherShowcase() {
  var switcherIndex by remember { mutableIntStateOf(0) }
  var iconSwitcherIndex by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.ContentSwitcher.title,
    subtitle = SampleRoute.ContentSwitcher.subtitle,
  ) {
    ShowcaseSection(title = "Content Switcher & Icon Content Switcher") {
      ContentSwitcher(
        selectedIndex = switcherIndex,
        options = listOf("Day", "Week", "Month"),
        onOptionSelect = { switcherIndex = it },
        modifier = Modifier.width(320.dp),
      )
      IconContentSwitcher(
        selectedIndex = iconSwitcherIndex,
        icons = listOf(CarbonIcons.Grid, CarbonIcons.List, CarbonIcons.TableSplit),
        contentDescriptions = listOf("Grid view", "List view", "Table view"),
        onOptionSelect = { iconSwitcherIndex = it },
      )
    }
  }
}

@Composable
private fun PaginationShowcase() {
  var page by remember { mutableIntStateOf(1) }
  var pageSize by remember { mutableIntStateOf(10) }
  var navPage by remember { mutableIntStateOf(2) }

  ShowcasePage(
    title = SampleRoute.Pagination.title,
    subtitle = SampleRoute.Pagination.subtitle,
  ) {
    ShowcaseSection(
      title = "Table Pagination",
      description = "Showing page $page with $pageSize items per page (out of 103 items).",
    ) {
      Pagination(
        page = page,
        totalItems = 103,
        pageSize = pageSize,
        onPageChange = { page = it },
        onPageSizeChange = {
          pageSize = it
          page = 1
        },
      )
    }

    ShowcaseSection(
      title = "Pagination Nav",
      description = "Current page: ${navPage + 1} of 10",
    ) {
      PaginationNav(
        page = navPage,
        totalPages = 10,
        onPageChange = { navPage = it },
      )
    }
  }
}

@Composable
private fun UiShellShowcase() {
  var miniNavExpanded by remember { mutableStateOf(true) }
  var miniPanelExpanded by remember { mutableStateOf(false) }
  var activeNav by remember { mutableIntStateOf(0) }
  var activeSide by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.UiShell.title,
    subtitle = SampleRoute.UiShell.subtitle,
  ) {
    ShowcaseSection(
      title = "Interactive Mini UI Shell",
      description = "This entire showcase app is also built with meh's UI Shell components.",
    ) {
      Column(
        modifier =
          Modifier
            .fillMaxWidth()
            .border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        Header(
          prefix = "IBM",
          title = "[Platform]",
          isMenuExpanded = miniNavExpanded,
          onMenuClick = { miniNavExpanded = !miniNavExpanded },
          navigation = {
            HeaderNavItem(label = "Dashboard", selected = activeNav == 0, onClick = { activeNav = 0 })
            HeaderNavItem(label = "Deployments", selected = activeNav == 1, onClick = { activeNav = 1 })
          },
          actions = {
            HeaderGlobalAction(
              icon = CarbonIcons.Switcher,
              contentDescription = "App switcher",
              active = miniPanelExpanded,
              onClick = { miniPanelExpanded = !miniPanelExpanded },
            )
          },
        )
        Row(
          modifier =
            Modifier
              .fillMaxWidth()
              .height(220.dp)
              .background(MehTheme.colors.background),
        ) {
          SideNav(
            expanded = miniNavExpanded,
            isRail = true,
            expandedWidth = 180.dp,
          ) {
            SideNavItem(
              label = "Overview",
              icon = CarbonIcons.Dashboard,
              selected = activeSide == 0,
              isRailCollapsed = !miniNavExpanded,
              onClick = { activeSide = 0 },
            )
            SideNavItem(
              label = "Analytics",
              icon = CarbonIcons.ChartLine,
              selected = activeSide == 1,
              isRailCollapsed = !miniNavExpanded,
              onClick = { activeSide = 1 },
            )
            SideNavDivider()
            SideNavItem(
              label = "Settings",
              icon = CarbonIcons.Settings,
              selected = activeSide == 2,
              isRailCollapsed = !miniNavExpanded,
              onClick = { activeSide = 2 },
            )
          }
          Box(
            modifier = Modifier.weight(1f).padding(MehTheme.spacing.spacing05),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = "Main workspace area (toggle left rail or right switcher above)",
              style = MehTheme.typography.body01,
              color = MehTheme.colors.textSecondary,
            )
          }
          HeaderPanel(expanded = miniPanelExpanded, width = 180.dp) {
            SwitcherItem(label = "Cloud Console", selected = true, onClick = {})
            SwitcherItem(label = "Billing", selected = false, onClick = {})
            SwitcherItem(label = "Documentation", selected = false, onClick = {})
          }
        }
      }
    }
  }
}

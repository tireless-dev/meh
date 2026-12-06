// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Header
import dev.tireless.meh.component.HeaderGlobalAction
import dev.tireless.meh.component.HeaderNavItem
import dev.tireless.meh.component.HeaderPanel
import dev.tireless.meh.component.Icon
import dev.tireless.meh.component.SideNav
import dev.tireless.meh.component.SideNavDivider
import dev.tireless.meh.component.SideNavItem
import dev.tireless.meh.component.SideNavMenu
import dev.tireless.meh.component.SideNavMenuItem
import dev.tireless.meh.component.SwitcherDivider
import dev.tireless.meh.component.SwitcherItem
import dev.tireless.meh.component.Text
import dev.tireless.meh.sample.screens.ActionsAndNavigationContent
import dev.tireless.meh.sample.screens.CarbonIconsBrowserScreen
import dev.tireless.meh.sample.screens.DataDisplayContent
import dev.tireless.meh.sample.screens.FeedbackAndOverlaysContent
import dev.tireless.meh.sample.screens.FoundationsContent
import dev.tireless.meh.sample.screens.InputsAndControlsContent
import dev.tireless.meh.sample.screens.MobileContent
import dev.tireless.meh.theme.CarbonTheme
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.Tone
import dev.tireless.meh.theme.gray30

@Composable
fun SampleApp(modifier: Modifier = Modifier) {
  var carbonTheme by remember { mutableStateOf(CarbonTheme.White) }
  var tone by remember { mutableStateOf(Tone.Productive) }
  var currentRoute by remember { mutableStateOf(SampleRoute.Overview) }
  var settingsPanelExpanded by remember { mutableStateOf(false) }

  val expandedGroups =
    remember {
      mutableStateMapOf<SampleGroup, Boolean>().apply {
        SampleGroup.entries.forEach { put(it, true) }
      }
    }

  MehTheme(
    theme = carbonTheme,
    tone = tone,
  ) {
    BoxWithConstraints(
      modifier =
        modifier
          .fillMaxSize()
          .background(MehTheme.colors.background),
    ) {
      val isWide = maxWidth >= 840.dp
      var sideNavExpanded by remember(isWide) { mutableStateOf(isWide) }

      val navigateTo: (SampleRoute) -> Unit = { route ->
        currentRoute = route
        route.group?.let { expandedGroups[it] = true }
        if (!isWide) {
          sideNavExpanded = false
        }
      }

      Column(modifier = Modifier.fillMaxSize()) {
        Header(
          prefix = "tireless.dev",
          title = "meh",
          isMenuExpanded = sideNavExpanded,
          onMenuClick = { sideNavExpanded = !sideNavExpanded },
          navigation =
            if (isWide) {
              {
                HeaderNavItem(
                  label = "Overview",
                  selected = currentRoute == SampleRoute.Overview,
                  onClick = { navigateTo(SampleRoute.Overview) },
                )
                HeaderNavItem(
                  label = "Components",
                  selected =
                    currentRoute != SampleRoute.Overview &&
                      currentRoute != SampleRoute.CarbonIconsBrowser,
                  onClick = { navigateTo(SampleRoute.Button) },
                )
                HeaderNavItem(
                  label = "Carbon Icons",
                  selected = currentRoute == SampleRoute.CarbonIconsBrowser,
                  onClick = { navigateTo(SampleRoute.CarbonIconsBrowser) },
                )
              }
            } else {
              null
            },
          actions = {
            HeaderGlobalAction(
              icon = if (carbonTheme.isDark) CarbonIcons.Sun else CarbonIcons.Asleep,
              contentDescription = if (carbonTheme.isDark) "Switch to White theme" else "Switch to Gray 90 theme",
              onClick = {
                carbonTheme = if (carbonTheme.isDark) CarbonTheme.White else CarbonTheme.Gray90
              },
            )
            HeaderGlobalAction(
              icon = CarbonIcons.Settings,
              contentDescription = "Theme & Tone Settings",
              active = settingsPanelExpanded,
              onClick = { settingsPanelExpanded = !settingsPanelExpanded },
            )
          },
        )

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
          Row(modifier = Modifier.fillMaxSize()) {
            if (isWide && sideNavExpanded) {
              SampleSideNav(
                currentRoute = currentRoute,
                expandedGroups = expandedGroups,
                onToggleGroup = { group ->
                  expandedGroups[group] = !(expandedGroups[group] ?: true)
                },
                onSelectRoute = navigateTo,
                modifier = Modifier.fillMaxHeight(),
              )
            }

            Box(
              modifier =
                Modifier
                  .weight(1f)
                  .fillMaxHeight()
                  .background(MehTheme.colors.background),
            ) {
              SampleRouteContent(
                route = currentRoute,
                carbonTheme = carbonTheme,
                tone = tone,
                onCarbonThemeChange = { carbonTheme = it },
                onToneChange = { tone = it },
                onNavigate = navigateTo,
              )
            }
          }

          if (!isWide && sideNavExpanded) {
            Box(
              modifier =
                Modifier
                  .fillMaxSize()
                  .background(Color.Black.copy(alpha = 0.5f))
                  .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = { sideNavExpanded = false },
                  ),
            )
            SampleSideNav(
              currentRoute = currentRoute,
              expandedGroups = expandedGroups,
              onToggleGroup = { group ->
                expandedGroups[group] = !(expandedGroups[group] ?: true)
              },
              onSelectRoute = navigateTo,
              modifier = Modifier.fillMaxHeight().align(Alignment.CenterStart),
            )
          }

          if (settingsPanelExpanded) {
            HeaderPanel(
              expanded = true,
              modifier = Modifier.fillMaxHeight().align(Alignment.CenterEnd),
            ) {
              Text(
                text = "THEME",
                style = MehTheme.typography.label01,
                color = gray30,
                modifier = Modifier.padding(horizontal = MehTheme.spacing.spacing05),
              )
              Spacer(Modifier.height(MehTheme.spacing.spacing02))
              SwitcherItem(
                label = "White (Light)",
                selected = carbonTheme == CarbonTheme.White,
                onClick = { carbonTheme = CarbonTheme.White },
              )
              SwitcherItem(
                label = "Gray 10 (Light)",
                selected = carbonTheme == CarbonTheme.Gray10,
                onClick = { carbonTheme = CarbonTheme.Gray10 },
              )
              SwitcherItem(
                label = "Gray 90 (Dark)",
                selected = carbonTheme == CarbonTheme.Gray90,
                onClick = { carbonTheme = CarbonTheme.Gray90 },
              )
              SwitcherItem(
                label = "Gray 100 (Dark)",
                selected = carbonTheme == CarbonTheme.Gray100,
                onClick = { carbonTheme = CarbonTheme.Gray100 },
              )
              SwitcherDivider()
              Text(
                text = "TONE",
                style = MehTheme.typography.label01,
                color = gray30,
                modifier = Modifier.padding(horizontal = MehTheme.spacing.spacing05),
              )
              Spacer(Modifier.height(MehTheme.spacing.spacing02))
              SwitcherItem(
                label = "Productive",
                selected = tone == Tone.Productive,
                onClick = { tone = Tone.Productive },
              )
              SwitcherItem(
                label = "Expressive",
                selected = tone == Tone.Expressive,
                onClick = { tone = Tone.Expressive },
              )
              SwitcherDivider()
              Text(
                text = "LIBRARIES",
                style = MehTheme.typography.label01,
                color = gray30,
                modifier = Modifier.padding(horizontal = MehTheme.spacing.spacing05),
              )
              Spacer(Modifier.height(MehTheme.spacing.spacing02))
              SwitcherItem(
                label = "meh UI Components",
                selected = currentRoute != SampleRoute.CarbonIconsBrowser,
                onClick = {
                  navigateTo(SampleRoute.Overview)
                  settingsPanelExpanded = false
                },
              )
              SwitcherItem(
                label = "Carbon Icons (2,372)",
                selected = currentRoute == SampleRoute.CarbonIconsBrowser,
                onClick = {
                  navigateTo(SampleRoute.CarbonIconsBrowser)
                  settingsPanelExpanded = false
                },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun SampleSideNav(
  currentRoute: SampleRoute,
  expandedGroups: Map<SampleGroup, Boolean>,
  onToggleGroup: (SampleGroup) -> Unit,
  onSelectRoute: (SampleRoute) -> Unit,
  modifier: Modifier = Modifier,
) {
  SideNav(
    expanded = true,
    modifier = modifier,
  ) {
    Column(
      modifier =
        Modifier
          .fillMaxSize()
          .verticalScroll(rememberScrollState()),
    ) {
      SideNavItem(
        label = "Carbon Icons (2,372)",
        icon = CarbonIcons.Grid,
        selected = currentRoute == SampleRoute.CarbonIconsBrowser,
        onClick = { onSelectRoute(SampleRoute.CarbonIconsBrowser) },
      )
      SideNavDivider()

      SampleGroup.entries.forEach { group ->
        val routes = SampleRoute.entries.filter { it.group == group }
        val isExpanded = expandedGroups[group] ?: true
        val hasActive = routes.any { it == currentRoute }

        SideNavMenu(
          title = group.title,
          icon = group.icon,
          expanded = isExpanded,
          hasActiveChild = hasActive,
          onExpandedChange = { onToggleGroup(group) },
        ) {
          routes.forEach { route ->
            if (route.isMobileExtension) {
              MobileExtensionSideNavMenuItem(
                label = route.title,
                selected = currentRoute == route,
                onClick = { onSelectRoute(route) },
              )
            } else {
              SideNavMenuItem(
                label = route.title,
                selected = currentRoute == route,
                onClick = { onSelectRoute(route) },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MobileExtensionSideNavMenuItem(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = MehTheme.colors
  val interactionSource = remember { MutableInteractionSource() }
  val isHovered by interactionSource.collectIsHoveredAsState()

  val backgroundColor =
    when {
      selected && isHovered -> colors.layerSelectedHover01
      selected -> colors.layerSelected01
      isHovered -> colors.layerHover01
      else -> Color.Transparent
    }
  val textColor = if (selected || isHovered) colors.textPrimary else colors.textSecondary
  val iconTint = if (selected || isHovered) colors.iconPrimary else colors.iconSecondary
  val indicatorColor = colors.borderInteractive

  Row(
    modifier =
      modifier
        .fillMaxWidth()
        .height(32.dp)
        .background(backgroundColor)
        .drawBehind {
          if (selected) {
            drawRect(
              color = indicatorColor,
              topLeft = Offset.Zero,
              size = Size(3.dp.toPx(), size.height),
            )
          }
        }.hoverable(interactionSource = interactionSource)
        .clickable(
          interactionSource = interactionSource,
          indication = null,
          role = Role.Button,
          onClick = onClick,
        ).semantics { this.selected = selected }
        .padding(start = 56.dp, end = MehTheme.spacing.spacing05),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
  ) {
    val style = if (selected) MehTheme.typography.headingCompact01 else MehTheme.typography.bodyCompact01
    BasicText(
      text = label,
      style = style.copy(color = textColor),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier.weight(1f),
    )
    Icon(
      image = CarbonIcons.ApplicationMobile,
      contentDescription = "Mobile extension",
      tint = iconTint,
      modifier = Modifier.size(14.dp),
    )
  }
}

@Composable
private fun SampleRouteContent(
  route: SampleRoute,
  carbonTheme: CarbonTheme,
  tone: Tone,
  onCarbonThemeChange: (CarbonTheme) -> Unit,
  onToneChange: (Tone) -> Unit,
  onNavigate: (SampleRoute) -> Unit,
) {
  when (route) {
    SampleRoute.Overview,
    SampleRoute.Colors,
    SampleRoute.Typography,
    SampleRoute.Motion,
    -> {
      FoundationsContent(
        route = route,
        carbonTheme = carbonTheme,
        tone = tone,
        onCarbonThemeChange = onCarbonThemeChange,
        onToneChange = onToneChange,
        onNavigate = onNavigate,
      )
    }

    SampleRoute.Button,
    SampleRoute.IconButton,
    SampleRoute.Menu,
    SampleRoute.Link,
    SampleRoute.Breadcrumb,
    SampleRoute.Tabs,
    SampleRoute.ContentSwitcher,
    SampleRoute.Pagination,
    SampleRoute.UiShell,
    -> {
      ActionsAndNavigationContent(route = route)
    }

    SampleRoute.TextInput,
    SampleRoute.NumberInput,
    SampleRoute.Search,
    SampleRoute.Checkbox,
    SampleRoute.RadioButton,
    SampleRoute.Toggle,
    SampleRoute.Slider,
    SampleRoute.Select,
    SampleRoute.Dropdown,
    SampleRoute.ComboBox,
    SampleRoute.Multiselect,
    SampleRoute.DatePicker,
    SampleRoute.FileUploader,
    SampleRoute.Form,
    -> {
      InputsAndControlsContent(route = route)
    }

    SampleRoute.DataTable,
    SampleRoute.List,
    SampleRoute.ContainedList,
    SampleRoute.StructuredList,
    SampleRoute.TreeView,
    SampleRoute.Accordion,
    SampleRoute.Tile,
    SampleRoute.Tag,
    SampleRoute.CodeSnippet,
    SampleRoute.AiLabel,
    -> {
      DataDisplayContent(route = route)
    }

    SampleRoute.Notification,
    SampleRoute.Loading,
    SampleRoute.ProgressBar,
    SampleRoute.ProgressIndicator,
    SampleRoute.Modal,
    SampleRoute.Popover,
    SampleRoute.Tooltip,
    SampleRoute.Toggletip,
    -> {
      FeedbackAndOverlaysContent(route = route)
    }

    SampleRoute.TopAppBar,
    SampleRoute.LargeTopAppBar,
    SampleRoute.ContextualActionBar,
    SampleRoute.BottomActionBar,
    SampleRoute.BottomNavigation,
    SampleRoute.NavigationRail,
    SampleRoute.NavigationDrawer,
    SampleRoute.PageIndicator,
    SampleRoute.Scaffold,
    SampleRoute.AdaptiveScaffold,
    SampleRoute.FloatingActionButton,
    SampleRoute.SpeedDial,
    SampleRoute.PullToRefresh,
    SampleRoute.SwipeToAction,
    SampleRoute.MobileSearchBar,
    SampleRoute.FilterChips,
    SampleRoute.OtpInput,
    SampleRoute.Stepper,
    SampleRoute.Rating,
    SampleRoute.WheelPicker,
    SampleRoute.CalendarStrip,
    SampleRoute.ColorSwatchPicker,
    SampleRoute.Card,
    SampleRoute.MetricTile,
    SampleRoute.Carousel,
    SampleRoute.Avatar,
    SampleRoute.Badge,
    SampleRoute.ListItem,
    SampleRoute.DescriptionList,
    SampleRoute.Timeline,
    SampleRoute.Divider,
    SampleRoute.Snackbar,
    SampleRoute.Banner,
    SampleRoute.CircularProgress,
    SampleRoute.SegmentedProgressBar,
    SampleRoute.StatusIndicator,
    SampleRoute.Skeleton,
    SampleRoute.EmptyState,
    SampleRoute.BottomSheet,
    SampleRoute.ActionSheet,
    SampleRoute.Coachmark,
    -> {
      MobileContent(route = route)
    }

    SampleRoute.CarbonIconsBrowser -> {
      CarbonIconsBrowserScreen()
    }
  }
}

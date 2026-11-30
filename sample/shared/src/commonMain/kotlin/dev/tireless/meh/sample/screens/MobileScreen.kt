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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.ActionSheet
import dev.tireless.meh.component.ActionSheetAction
import dev.tireless.meh.component.ActionSheetSurface
import dev.tireless.meh.component.Avatar
import dev.tireless.meh.component.AvatarColor
import dev.tireless.meh.component.AvatarGroup
import dev.tireless.meh.component.AvatarGroupItem
import dev.tireless.meh.component.AvatarSize
import dev.tireless.meh.component.Badge
import dev.tireless.meh.component.BadgeKind
import dev.tireless.meh.component.BadgedBox
import dev.tireless.meh.component.Banner
import dev.tireless.meh.component.BannerKind
import dev.tireless.meh.component.BottomNavigation
import dev.tireless.meh.component.BottomNavigationItem
import dev.tireless.meh.component.BottomSheet
import dev.tireless.meh.component.BottomSheetSurface
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.Card
import dev.tireless.meh.component.ChipGroup
import dev.tireless.meh.component.ContextualActionBar
import dev.tireless.meh.component.ContextualActionBarAction
import dev.tireless.meh.component.ContextualActionBarSurface
import dev.tireless.meh.component.DividerEmphasis
import dev.tireless.meh.component.EmptyState
import dev.tireless.meh.component.ExtendedFloatingActionButton
import dev.tireless.meh.component.FabKind
import dev.tireless.meh.component.FabPosition
import dev.tireless.meh.component.FabSize
import dev.tireless.meh.component.FilterChip
import dev.tireless.meh.component.FloatingActionButton
import dev.tireless.meh.component.HorizontalDivider
import dev.tireless.meh.component.Icon
import dev.tireless.meh.component.ListItem
import dev.tireless.meh.component.ModalNavigationDrawer
import dev.tireless.meh.component.NavigationDrawerItem
import dev.tireless.meh.component.NavigationDrawerSectionHeader
import dev.tireless.meh.component.NavigationDrawerSurface
import dev.tireless.meh.component.NavigationRail
import dev.tireless.meh.component.NavigationRailItem
import dev.tireless.meh.component.OtpInput
import dev.tireless.meh.component.PageIndicator
import dev.tireless.meh.component.PageIndicatorStyle
import dev.tireless.meh.component.PullToRefreshBox
import dev.tireless.meh.component.Scaffold
import dev.tireless.meh.component.SkeletonAvatar
import dev.tireless.meh.component.SkeletonPlaceholder
import dev.tireless.meh.component.SkeletonText
import dev.tireless.meh.component.Snackbar
import dev.tireless.meh.component.SnackbarHost
import dev.tireless.meh.component.SnackbarHostState
import dev.tireless.meh.component.SwipeAction
import dev.tireless.meh.component.SwipeActionKind
import dev.tireless.meh.component.SwipeToAction
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.TextInput
import dev.tireless.meh.component.Tile
import dev.tireless.meh.component.Timeline
import dev.tireless.meh.component.TimelineEntry
import dev.tireless.meh.component.TimelineStatus
import dev.tireless.meh.component.Toggle
import dev.tireless.meh.component.TopAppBar
import dev.tireless.meh.component.TopAppBarAction
import dev.tireless.meh.component.TopAppBarSurface
import dev.tireless.meh.component.VerticalDivider
import dev.tireless.meh.component.WheelPicker
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.ToggleSize
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun MobileContent(route: SampleRoute) {
  when (route) {
    SampleRoute.MobileNavigation -> MobileNavigationScreen()
    SampleRoute.MobileSheetsAndActions -> MobileSheetsAndActionsScreen()
    SampleRoute.MobileScaffoldAndFeedback -> MobileScaffoldAndFeedbackScreen()
    SampleRoute.MobileActionSheetAndDisplay -> MobileActionSheetAndDisplayScreen()
    SampleRoute.MobileGesturesAndSkeleton -> MobileGesturesAndSkeletonScreen()
    SampleRoute.MobileChipsDrawerAndOtp -> MobileChipsDrawerAndOtpScreen()
    SampleRoute.MobileRailBannerListAndTimeline -> MobileRailBannerListAndTimelineScreen()
    SampleRoute.MobileCardsPickersAndSelection -> MobileCardsPickersAndSelectionScreen()
    else -> Unit
  }
}

@Composable
private fun MobileNavigationScreen() {
  var centerTitle by remember { mutableStateOf(false) }
  var selectedTab by remember { mutableIntStateOf(0) }
  var alwaysShowLabel by remember { mutableStateOf(true) }
  var lastAction by remember { mutableStateOf("Tap any bar action or tab to test") }

  val tabs = listOf("Overview", "Activity", "Files", "Settings")

  ShowcasePage(
    title = SampleRoute.MobileNavigation.title,
    subtitle = SampleRoute.MobileNavigation.subtitle,
  ) {
    ShowcaseSection(
      title = "Top App Bar",
      description = "Mobile 56dp app bar supporting Background, Layer, and Inverse surfaces, subtitles, and badged actions.",
    ) {
      Toggle(
        toggled = centerTitle,
        onToggledChange = { centerTitle = it },
        label = "Center title",
      )

      Column(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        TopAppBar(
          title = "Deployments",
          subtitle = "us-east-1 • production",
          navigationIcon = MehTheme.icons.ChevronLeft,
          navigationContentDescription = "Back",
          onNavigationClick = { lastAction = "Back tapped" },
          centerTitle = centerTitle,
          surface = TopAppBarSurface.Background,
          actions = {
            TopAppBarAction(
              icon = MehTheme.icons.Search,
              contentDescription = "Search",
              onClick = { lastAction = "Search tapped" },
            )
            TopAppBarAction(
              icon = MehTheme.icons.Notification,
              contentDescription = "Notifications",
              onClick = { lastAction = "Notifications tapped" },
              badge = { Badge(count = 4) },
            )
          },
        )

        TopAppBar(
          title = "Settings",
          navigationIcon = MehTheme.icons.Close,
          navigationContentDescription = "Close",
          onNavigationClick = { lastAction = "Close tapped" },
          centerTitle = centerTitle,
          surface = TopAppBarSurface.Layer,
          actions = {
            TopAppBarAction(
              icon = MehTheme.icons.OverflowMenuVertical,
              contentDescription = "More options",
              onClick = { lastAction = "More options tapped" },
            )
          },
        )

        TopAppBar(
          title = "Cluster overview",
          navigationIcon = MehTheme.icons.Menu,
          navigationContentDescription = "Menu",
          onNavigationClick = { lastAction = "Menu tapped" },
          centerTitle = centerTitle,
          surface = TopAppBarSurface.Inverse,
          actions = {
            TopAppBarAction(
              icon = MehTheme.icons.Filter,
              contentDescription = "Filter",
              onClick = { lastAction = "Filter tapped" },
            )
            TopAppBarAction(
              icon = MehTheme.icons.Settings,
              contentDescription = "Settings",
              onClick = { lastAction = "Settings tapped" },
            )
          },
        )
      }

      Text(
        text = lastAction,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "Bottom Navigation",
      description = "56dp bottom tab bar with Carbon's 3dp top active indicator, badges, and optional active-only labels.",
    ) {
      Toggle(
        toggled = alwaysShowLabel,
        onToggledChange = { alwaysShowLabel = it },
        label = "Always show labels",
      )

      Column(
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .fillMaxWidth()
            .border(1.dp, MehTheme.colors.borderSubtle01)
            .background(MehTheme.colors.background),
      ) {
        Box(
          modifier = Modifier.fillMaxWidth().height(120.dp),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "Active destination: ${tabs[selectedTab]}",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textPrimary,
          )
        }

        BottomNavigation {
          BottomNavigationItem(
            label = "Overview",
            icon = MehTheme.icons.Dashboard,
            selected = selectedTab == 0,
            alwaysShowLabel = alwaysShowLabel,
            onClick = {
              selectedTab = 0
              lastAction = "Switched to Overview"
            },
          )
          BottomNavigationItem(
            label = "Activity",
            icon = MehTheme.icons.Activity,
            selected = selectedTab == 1,
            alwaysShowLabel = alwaysShowLabel,
            onClick = {
              selectedTab = 1
              lastAction = "Switched to Activity"
            },
            badge = { Badge(count = 7) },
          )
          BottomNavigationItem(
            label = "Files",
            icon = MehTheme.icons.Folder,
            selectedIcon = MehTheme.icons.FolderOpen,
            selected = selectedTab == 2,
            alwaysShowLabel = alwaysShowLabel,
            onClick = {
              selectedTab = 2
              lastAction = "Switched to Files"
            },
          )
          BottomNavigationItem(
            label = "Settings",
            icon = MehTheme.icons.Settings,
            selected = selectedTab == 3,
            alwaysShowLabel = alwaysShowLabel,
            onClick = {
              selectedTab = 3
              lastAction = "Switched to Settings"
            },
            badge = { Badge(kind = BadgeKind.Primary) },
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MobileSheetsAndActionsScreen() {
  var showFilterSheet by remember { mutableStateOf(false) }
  var showDangerSheet by remember { mutableStateOf(false) }
  var selectedRegion by remember { mutableStateOf("us-east-1") }
  var fabExpanded by remember { mutableStateOf(true) }
  var fabClicks by remember { mutableIntStateOf(0) }
  var badgeCount by remember { mutableIntStateOf(5) }
  var sheetStatus by remember { mutableStateOf("Tap a button to open a modal bottom sheet") }

  ShowcasePage(
    title = SampleRoute.MobileSheetsAndActions.title,
    subtitle = SampleRoute.MobileSheetsAndActions.subtitle,
  ) {
    ShowcaseSection(
      title = "Bottom Sheet",
      description = "Modal bottom sheets with drag-to-dismiss, scrim dismissal, and flush Carbon footer actions.",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(
          text = "Open Filter Sheet",
          onClick = { showFilterSheet = true },
        )
        Button(
          text = "Open Danger Sheet",
          kind = ButtonKind.Danger.Primary,
          onClick = { showDangerSheet = true },
        )
      }

      Text(
        text = sheetStatus,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )

      BottomSheetSurface(
        label = "Inline preview",
        title = "Deployment region",
        onDismissRequest = { sheetStatus = "Inline close tapped" },
        secondaryButtonText = "Reset",
        onSecondaryButtonClick = {
          selectedRegion = "us-east-1"
          sheetStatus = "Region reset to us-east-1"
        },
        primaryButtonText = "Apply",
        onPrimaryButtonClick = { sheetStatus = "Applied region: $selectedRegion" },
        modifier = Modifier.border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        TextInput(
          value = selectedRegion,
          onValueChange = { selectedRegion = it },
          label = "Region",
        )
      }
    }

    ShowcaseSection(
      title = "Floating Action Button",
      description = "Sharp 0dp Carbon FABs across Primary, Secondary, Tertiary, and Danger kinds, plus collapsible extended FAB.",
    ) {
      Toggle(
        toggled = fabExpanded,
        onToggledChange = { fabExpanded = it },
        label = "Extended FAB expanded",
      )

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        FloatingActionButton(
          icon = MehTheme.icons.Add,
          contentDescription = "Primary FAB",
          kind = FabKind.Primary,
          onClick = { fabClicks++ },
        )
        FloatingActionButton(
          icon = MehTheme.icons.Filter,
          contentDescription = "Secondary FAB",
          kind = FabKind.Secondary,
          onClick = { fabClicks++ },
        )
        FloatingActionButton(
          icon = MehTheme.icons.Search,
          contentDescription = "Tertiary FAB",
          kind = FabKind.Tertiary,
          onClick = { fabClicks++ },
        )
        FloatingActionButton(
          icon = MehTheme.icons.TrashCan,
          contentDescription = "Danger FAB",
          kind = FabKind.Danger,
          onClick = { fabClicks++ },
        )
        FloatingActionButton(
          icon = MehTheme.icons.Add,
          contentDescription = "Small FAB",
          size = FabSize.Small,
          onClick = { fabClicks++ },
        )
        FloatingActionButton(
          icon = MehTheme.icons.Add,
          contentDescription = "Large FAB",
          size = FabSize.Large,
          onClick = { fabClicks++ },
        )
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        ExtendedFloatingActionButton(
          text = "New deployment",
          icon = MehTheme.icons.Add,
          expanded = fabExpanded,
          onClick = { fabClicks++ },
        )
        ExtendedFloatingActionButton(
          text = "Export logs",
          icon = MehTheme.icons.Download,
          kind = FabKind.Secondary,
          expanded = fabExpanded,
          onClick = { fabClicks++ },
        )
      }

      Text(
        text = "FAB clicks: $fabClicks",
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "Badge & BadgedBox",
      description = "Pill-rounded notification counters, custom text labels, circular status dots, and icon anchoring.",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(
          text = "+1",
          size = ControlSize.Small,
          onClick = { badgeCount++ },
        )
        Button(
          text = "+25",
          kind = ButtonKind.Secondary,
          size = ControlSize.Small,
          onClick = { badgeCount += 25 },
        )
        Button(
          text = "Clear",
          kind = ButtonKind.Tertiary,
          size = ControlSize.Small,
          onClick = { badgeCount = 0 },
        )
      }

      Row(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(top = MehTheme.spacing.spacing02),
      ) {
        BadgedBox(badge = { Badge(count = badgeCount) }) {
          Icon(
            image = MehTheme.icons.Notification,
            size = IconSize.Medium,
            tint = MehTheme.colors.iconPrimary,
          )
        }
        BadgedBox(badge = { Badge(count = badgeCount, kind = BadgeKind.Primary) }) {
          Icon(
            image = MehTheme.icons.Document,
            size = IconSize.Medium,
            tint = MehTheme.colors.iconPrimary,
          )
        }
        BadgedBox(badge = { Badge(kind = BadgeKind.Success) }) {
          Icon(
            image = MehTheme.icons.UserAvatar,
            size = IconSize.Medium,
            tint = MehTheme.colors.iconPrimary,
          )
        }
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Badge(count = badgeCount, showZero = true, kind = BadgeKind.Danger)
        Badge(count = 12, kind = BadgeKind.Primary)
        Badge(count = 120, kind = BadgeKind.Neutral)
        Badge(text = "NEW", kind = BadgeKind.Success)
        Badge(text = "!", kind = BadgeKind.Warning)
      }
    }
  }

  if (showFilterSheet) {
    BottomSheet(
      label = "Filter results",
      title = "Deployment region",
      onDismissRequest = {
        showFilterSheet = false
        sheetStatus = "Filter sheet dismissed"
      },
      secondaryButtonText = "Cancel",
      onSecondaryButtonClick = {
        showFilterSheet = false
        sheetStatus = "Filter sheet cancelled"
      },
      primaryButtonText = "Apply",
      onPrimaryButtonClick = {
        showFilterSheet = false
        sheetStatus = "Applied region: $selectedRegion"
      },
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04)) {
        Text(
          text = "Swipe down or tap the backdrop to dismiss this sheet.",
          style = MehTheme.typography.body01,
          color = MehTheme.colors.textPrimary,
        )
        TextInput(
          value = selectedRegion,
          onValueChange = { selectedRegion = it },
          label = "Region",
        )
      }
    }
  }

  if (showDangerSheet) {
    BottomSheet(
      label = "Destructive action",
      title = "Delete workspace?",
      danger = true,
      onDismissRequest = {
        showDangerSheet = false
        sheetStatus = "Danger sheet dismissed"
      },
      secondaryButtonText = "Cancel",
      onSecondaryButtonClick = {
        showDangerSheet = false
        sheetStatus = "Deletion cancelled"
      },
      primaryButtonText = "Delete",
      onPrimaryButtonClick = {
        showDangerSheet = false
        sheetStatus = "Workspace deletion confirmed"
      },
    ) {
      Text(
        text = "This permanently removes all clusters and audit logs in this workspace.",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textPrimary,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MobileScaffoldAndFeedbackScreen() {
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  var selectedTab by remember { mutableIntStateOf(0) }
  var centerFab by remember { mutableStateOf(false) }
  var lastEvent by remember { mutableStateOf("Tap the FAB or buttons below to queue snackbars") }

  ShowcasePage(
    title = SampleRoute.MobileScaffoldAndFeedback.title,
    subtitle = SampleRoute.MobileScaffoldAndFeedback.subtitle,
  ) {
    ShowcaseSection(
      title = "Interactive Mobile Scaffold",
      description = "Coordinates TopAppBar, BottomNavigation, FAB, SnackbarHost, and content PaddingValues inside a mobile viewport.",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(
          text = "Show Snackbar",
          size = ControlSize.Small,
          onClick = {
            scope.launch {
              val result =
                snackbarHostState.showSnackbar(
                  message = "Cluster us-east-1 scaled to 4 nodes",
                  actionLabel = "Undo",
                  withDismissAction = true,
                )
              lastEvent = "Snackbar result: $result"
            }
          },
        )
        Toggle(
          toggled = centerFab,
          onToggledChange = { centerFab = it },
          label = "Center FAB",
        )
      }

      Text(
        text = lastEvent,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )

      Box(
        modifier =
          Modifier
            .widthIn(max = 420.dp)
            .fillMaxWidth()
            .height(440.dp)
            .border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        Scaffold(
          topBar = {
            TopAppBar(
              title = "Clusters",
              subtitle = "production",
              navigationIcon = MehTheme.icons.Menu,
              onNavigationClick = { lastEvent = "Scaffold menu tapped" },
            )
          },
          bottomBar = {
            BottomNavigation {
              BottomNavigationItem(
                label = "Overview",
                icon = MehTheme.icons.Dashboard,
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
              )
              BottomNavigationItem(
                label = "Activity",
                icon = MehTheme.icons.Activity,
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
              )
              BottomNavigationItem(
                label = "Settings",
                icon = MehTheme.icons.Settings,
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
              )
            }
          },
          floatingActionButton = {
            FloatingActionButton(
              icon = MehTheme.icons.Add,
              contentDescription = "New cluster",
              onClick = {
                scope.launch {
                  snackbarHostState.showSnackbar(
                    message = "Created new cluster draft",
                    actionLabel = "View",
                  )
                }
              },
            )
          },
          floatingActionButtonPosition = if (centerFab) FabPosition.Center else FabPosition.End,
          snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        ) { innerPadding ->
          Column(
            modifier =
              Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(MehTheme.spacing.spacing05),
            verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
          ) {
            Tile(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = "us-east-1 • 4 nodes healthy",
                style = MehTheme.typography.bodyCompact01,
              )
            }
            Tile(modifier = Modifier.fillMaxWidth()) {
              Text(
                text = "eu-central-1 • 2 nodes healthy",
                style = MehTheme.typography.bodyCompact01,
              )
            }
          }
        }
      }
    }

    ShowcaseSection(
      title = "Standalone Snackbar Variants",
      description = "High-contrast Carbon inverse surface with optional action link and dismiss button.",
    ) {
      Column(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Snackbar(message = "Deployment saved to us-east-1")
        Snackbar(
          message = "3 cluster instances archived",
          actionLabel = "Undo",
          onActionClick = { lastEvent = "Undo tapped" },
        )
        Snackbar(
          message = "Connection lost. Retrying automatically.",
          actionLabel = "Retry",
          onActionClick = { lastEvent = "Retry tapped" },
          onDismiss = { lastEvent = "Dismiss tapped" },
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MobileActionSheetAndDisplayScreen() {
  var showActionSheet by remember { mutableStateOf(false) }
  var lastSelection by remember { mutableStateOf("Tap an action sheet item or empty-state button") }

  val sheetActions =
    listOf(
      ActionSheetAction(
        label = "Copy deployment ID",
        icon = MehTheme.icons.Copy,
        onClick = { lastSelection = "Copied deployment ID" },
      ),
      ActionSheetAction(
        label = "Download logs",
        description = "Export last 24 hours as JSON",
        icon = MehTheme.icons.Download,
        onClick = { lastSelection = "Downloading logs..." },
      ),
      ActionSheetAction(
        label = "Rollback release",
        icon = MehTheme.icons.Undo,
        enabled = false,
        onClick = {},
      ),
      ActionSheetAction(
        label = "Delete deployment",
        icon = MehTheme.icons.TrashCan,
        danger = true,
        onClick = { lastSelection = "Delete deployment selected" },
      ),
    )

  ShowcasePage(
    title = SampleRoute.MobileActionSheetAndDisplay.title,
    subtitle = SampleRoute.MobileActionSheetAndDisplay.subtitle,
  ) {
    ShowcaseSection(
      title = "Action Sheet",
      description = "Touch-friendly contextual menu anchored to the bottom of the screen.",
    ) {
      Button(
        text = "Open Action Sheet",
        onClick = { showActionSheet = true },
      )
      Text(
        text = lastSelection,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
      ActionSheetSurface(
        title = "Deployment actions",
        description = "us-east-1 • release v2.4.1",
        actions = sheetActions,
        onDismissRequest = { lastSelection = "Inline cancel tapped" },
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .border(1.dp, MehTheme.colors.borderSubtle01),
      )
    }

    ShowcaseSection(
      title = "Avatar",
      description = "Circular Carbon avatars across 4 sizes, accessible Carbon tag palettes, icon fallback, and presence badges.",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Avatar(initials = "JS", size = AvatarSize.Small, color = AvatarColor.Blue)
        Avatar(initials = "JS", size = AvatarSize.Medium, color = AvatarColor.Teal)
        Avatar(initials = "JS", size = AvatarSize.Large, color = AvatarColor.Purple)
        Avatar(
          initials = "JS",
          size = AvatarSize.XLarge,
          color = AvatarColor.Green,
          badge = { Badge(kind = BadgeKind.Success) },
        )
        Avatar(
          size = AvatarSize.Large,
          color = AvatarColor.Gray,
          badge = { Badge(kind = BadgeKind.Danger) },
        )
      }
    }

    ShowcaseSection(
      title = "Empty State",
      description = "Structured mobile placeholder for empty lists, zero search results, or recoverable errors.",
    ) {
      Box(
        modifier =
          Modifier
            .fillMaxWidth()
            .background(MehTheme.colors.background)
            .border(1.dp, MehTheme.colors.borderSubtle01),
        contentAlignment = Alignment.Center,
      ) {
        EmptyState(
          icon = MehTheme.icons.Search,
          title = "No matching deployments",
          description = "Try adjusting your region filter or search query to find what you are looking for.",
          secondaryActionLabel = "Reset filters",
          onSecondaryActionClick = { lastSelection = "Filters reset" },
          primaryActionLabel = "New deployment",
          onPrimaryActionClick = { lastSelection = "New deployment started" },
        )
      }
    }
  }

  if (showActionSheet) {
    ActionSheet(
      title = "Deployment actions",
      description = "us-east-1 • release v2.4.1",
      actions = sheetActions,
      onDismissRequest = { showActionSheet = false },
    )
  }
}

@Composable
private fun MobileGesturesAndSkeletonScreen() {
  val scope = rememberCoroutineScope()
  var isRefreshing by remember { mutableStateOf(false) }
  var refreshCount by remember { mutableIntStateOf(0) }
  var swipeMessage by remember { mutableStateOf("Swipe rows horizontally to reveal Carbon actions") }
  var loadingSkeleton by remember { mutableStateOf(true) }

  ShowcasePage(
    title = SampleRoute.MobileGesturesAndSkeleton.title,
    subtitle = SampleRoute.MobileGesturesAndSkeleton.subtitle,
  ) {
    ShowcaseSection(
      title = "Pull to Refresh",
      description = "Nested-scroll pull-to-refresh container with Carbon loading indicator and progress hairline.",
    ) {
      Button(
        text = if (isRefreshing) "Refreshing..." else "Trigger Refresh",
        size = ControlSize.Small,
        enabled = !isRefreshing,
        onClick = {
          scope.launch {
            isRefreshing = true
            delay(1_200L)
            refreshCount++
            isRefreshing = false
          }
        },
      )

      Box(
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .fillMaxWidth()
            .height(160.dp)
            .border(1.dp, MehTheme.colors.borderSubtle01)
            .background(MehTheme.colors.background),
      ) {
        PullToRefreshBox(
          isRefreshing = isRefreshing,
          onRefresh = {
            scope.launch {
              isRefreshing = true
              delay(1_200L)
              refreshCount++
              isRefreshing = false
            }
          },
        ) {
          Column(
            modifier = Modifier.fillMaxWidth().padding(MehTheme.spacing.spacing05),
            verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
          ) {
            Text(
              text = "Completed refreshes: $refreshCount",
              style = MehTheme.typography.headingCompact01,
              color = MehTheme.colors.textPrimary,
            )
            Text(
              text = "Pull down or tap the button above to trigger a refresh cycle.",
              style = MehTheme.typography.body01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
      }
    }

    ShowcaseSection(
      title = "Swipe to Action",
      description = "Drag rows left or right to reveal sharp Carbon action tiles.",
    ) {
      Text(
        text = swipeMessage,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )

      Column(
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .fillMaxWidth()
            .border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        SwipeToAction(
          startActions =
            listOf(
              SwipeAction(
                label = "Export",
                icon = MehTheme.icons.Download,
                kind = SwipeActionKind.Primary,
                onClick = { swipeMessage = "Exported prod-us-east-1" },
              ),
            ),
          endActions =
            listOf(
              SwipeAction(
                label = "Copy",
                icon = MehTheme.icons.Copy,
                kind = SwipeActionKind.Secondary,
                onClick = { swipeMessage = "Copied prod-us-east-1 ID" },
              ),
              SwipeAction(
                label = "Delete",
                icon = MehTheme.icons.TrashCan,
                kind = SwipeActionKind.Danger,
                onClick = { swipeMessage = "Deleted prod-us-east-1" },
              ),
            ),
        ) {
          Column(
            modifier =
              Modifier
                .fillMaxWidth()
                .background(MehTheme.colors.background)
                .padding(MehTheme.spacing.spacing05),
            verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing01),
          ) {
            Text(
              text = "prod-us-east-1",
              style = MehTheme.typography.headingCompact01,
              color = MehTheme.colors.textPrimary,
            )
            Text(
              text = "Swipe left for Copy/Delete or right for Export",
              style = MehTheme.typography.label01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
      }
    }

    ShowcaseSection(
      title = "Skeleton",
      description = "Pulsing Carbon skeleton placeholders backed by skeletonBackground and skeletonElement tokens.",
    ) {
      Toggle(
        toggled = loadingSkeleton,
        onToggledChange = { loadingSkeleton = it },
        label = "Show skeleton loading state",
      )

      if (loadingSkeleton) {
        Column(
          modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
          verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
            verticalAlignment = Alignment.CenterVertically,
          ) {
            SkeletonAvatar(size = AvatarSize.Large)
            SkeletonText(lines = 2, modifier = Modifier.weight(1f))
          }
          SkeletonPlaceholder(modifier = Modifier.fillMaxWidth().height(64.dp))
        }
      } else {
        Row(
          modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Avatar(initials = "JS", size = AvatarSize.Large, color = AvatarColor.Blue)
          Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing01)) {
            Text(text = "Jerry Shang", style = MehTheme.typography.headingCompact01)
            Text(
              text = "Loaded profile content",
              style = MehTheme.typography.label01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
      }
    }

    ShowcaseSection(
      title = "Divider",
      description = "Horizontal and vertical 1dp Carbon hairline dividers across Subtle, Layer, and Strong emphases.",
    ) {
      Column(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Text(text = "Subtle", style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
        HorizontalDivider(emphasis = DividerEmphasis.Subtle)
        Text(text = "Layer", style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
        HorizontalDivider(emphasis = DividerEmphasis.Layer)
        Text(text = "Strong (indented)", style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
        HorizontalDivider(emphasis = DividerEmphasis.Strong, startIndent = 32.dp)
        Row(
          modifier = Modifier.height(28.dp).padding(top = MehTheme.spacing.spacing02),
          horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(text = "Overview", style = MehTheme.typography.label01)
          VerticalDivider(emphasis = DividerEmphasis.Layer)
          Text(text = "Metrics", style = MehTheme.typography.label01)
          VerticalDivider(emphasis = DividerEmphasis.Strong)
          Text(text = "Logs", style = MehTheme.typography.label01)
        }
      }
    }
  }
}

@Composable
private fun MobileChipsDrawerAndOtpScreen() {
  var selectedFilters by remember { mutableStateOf(setOf("All")) }
  var currentPage by remember { mutableIntStateOf(1) }
  var otpCode by remember { mutableStateOf("482") }
  var maskedOtp by remember { mutableStateOf(false) }
  var drawerOpen by remember { mutableStateOf(false) }
  var drawerDestination by remember { mutableStateOf("Overview") }

  val toggleFilter: (String) -> Unit = { filter ->
    selectedFilters =
      if (filter in selectedFilters) {
        selectedFilters - filter
      } else {
        selectedFilters + filter
      }
  }

  ShowcasePage(
    title = SampleRoute.MobileChipsDrawerAndOtp.title,
    subtitle = SampleRoute.MobileChipsDrawerAndOtp.subtitle,
  ) {
    ShowcaseSection(
      title = "Filter Chips",
      description = "Horizontally scrollable Carbon filter chips with inverse selected surface and optional counts.",
    ) {
      ChipGroup {
        FilterChip(
          label = "All",
          selected = "All" in selectedFilters,
          count = 24,
          onClick = { toggleFilter("All") },
        )
        FilterChip(
          label = "Healthy",
          selected = "Healthy" in selectedFilters,
          count = 18,
          onClick = { toggleFilter("Healthy") },
        )
        FilterChip(
          label = "Degraded",
          selected = "Degraded" in selectedFilters,
          count = 4,
          onClick = { toggleFilter("Degraded") },
        )
        FilterChip(
          label = "Alerts",
          selected = "Alerts" in selectedFilters,
          icon = MehTheme.icons.Notification,
          onClick = { toggleFilter("Alerts") },
        )
      }
      Text(
        text = "Selected: ${if (selectedFilters.isEmpty()) "None" else selectedFilters.joinToString()}",
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "OTP Input",
      description = "Discrete Carbon verification code cells supporting numeric input, masking, and error validation.",
    ) {
      Toggle(
        toggled = maskedOtp,
        onToggledChange = { maskedOtp = it },
        label = "Mask digits",
      )
      OtpInput(
        value = otpCode,
        onValueChange = { otpCode = it },
        length = 6,
        masked = maskedOtp,
        label = "Verification code",
        helperText = "Entered: ${otpCode.ifEmpty { "(empty)" }}",
      )
    }

    ShowcaseSection(
      title = "Page Indicator",
      description = "Bars, Dots, and Counter styles for onboarding and carousels.",
    ) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Button(
          text = "Prev",
          kind = ButtonKind.Secondary,
          size = ControlSize.Small,
          enabled = currentPage > 0,
          onClick = { currentPage = (currentPage - 1).coerceAtLeast(0) },
        )
        Button(
          text = "Next",
          size = ControlSize.Small,
          enabled = currentPage < 4,
          onClick = { currentPage = (currentPage + 1).coerceAtMost(4) },
        )
      }
      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04)) {
        PageIndicator(
          pageCount = 5,
          currentPage = currentPage,
          style = PageIndicatorStyle.Bars,
          onPageClick = { currentPage = it },
        )
        PageIndicator(
          pageCount = 5,
          currentPage = currentPage,
          style = PageIndicatorStyle.Dots,
          onPageClick = { currentPage = it },
        )
        PageIndicator(
          pageCount = 5,
          currentPage = currentPage,
          style = PageIndicatorStyle.Counter,
        )
      }
    }

    ShowcaseSection(
      title = "Modal Navigation Drawer",
      description = "Theme-aware Carbon mobile drawer with header, section labels, active indicator, and scrim dismissal.",
    ) {
      Box(
        modifier =
          Modifier
            .widthIn(max = 420.dp)
            .fillMaxWidth()
            .height(360.dp)
            .border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        ModalNavigationDrawer(
          open = drawerOpen,
          onDismissRequest = { drawerOpen = false },
          drawerContent = {
            NavigationDrawerSurface(
              width = 240.dp,
              header = {
                Text(text = "Workspace", style = MehTheme.typography.headingCompact02)
              },
              footer = {
                Text(
                  text = "meh v0.2.0",
                  style = MehTheme.typography.label01,
                  color = MehTheme.colors.textHelper,
                )
              },
            ) {
              NavigationDrawerSectionHeader(title = "MENU")
              NavigationDrawerItem(
                label = "Overview",
                icon = MehTheme.icons.Dashboard,
                selected = drawerDestination == "Overview",
                onClick = {
                  drawerDestination = "Overview"
                  drawerOpen = false
                },
              )
              NavigationDrawerItem(
                label = "Activity",
                icon = MehTheme.icons.Activity,
                selected = drawerDestination == "Activity",
                badge = { Badge(count = 6) },
                onClick = {
                  drawerDestination = "Activity"
                  drawerOpen = false
                },
              )
              NavigationDrawerItem(
                label = "Settings",
                icon = MehTheme.icons.Settings,
                selected = drawerDestination == "Settings",
                onClick = {
                  drawerDestination = "Settings"
                  drawerOpen = false
                },
              )
            }
          },
        ) {
          Column(modifier = Modifier.fillMaxWidth()) {
            TopAppBar(
              title = drawerDestination,
              navigationIcon = MehTheme.icons.Menu,
              navigationContentDescription = "Open drawer",
              onNavigationClick = { drawerOpen = true },
            )
            Column(
              modifier = Modifier.padding(MehTheme.spacing.spacing05),
              verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
            ) {
              Text(
                text = "Tap the menu icon to open the modal drawer.",
                style = MehTheme.typography.body01,
                color = MehTheme.colors.textSecondary,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MobileRailBannerListAndTimelineScreen() {
  var railTab by remember { mutableIntStateOf(0) }
  var showInfoBanner by remember { mutableStateOf(true) }
  var offlineToggle by remember { mutableStateOf(true) }
  var lastEvent by remember { mutableStateOf("Interact with the rail, banner, or list items") }
  val railDestinations = listOf("Overview", "Activity", "Files")

  ShowcasePage(
    title = SampleRoute.MobileRailBannerListAndTimeline.title,
    subtitle = SampleRoute.MobileRailBannerListAndTimeline.subtitle,
  ) {
    ShowcaseSection(
      title = "Navigation Rail",
      description = "Adaptive 72dp vertical rail for tablets, foldables, and landscape mobile screens.",
    ) {
      Row(
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .fillMaxWidth()
            .height(300.dp)
            .border(1.dp, MehTheme.colors.borderSubtle01)
            .background(MehTheme.colors.background),
      ) {
        NavigationRail(
          header = {
            FloatingActionButton(
              icon = MehTheme.icons.Add,
              contentDescription = "New cluster",
              size = FabSize.Small,
              onClick = { lastEvent = "Rail FAB tapped" },
            )
          },
          footer = {
            Avatar(initials = "JS", size = AvatarSize.Medium, color = AvatarColor.Blue)
          },
        ) {
          NavigationRailItem(
            label = "Overview",
            icon = MehTheme.icons.Dashboard,
            selected = railTab == 0,
            onClick = { railTab = 0 },
          )
          NavigationRailItem(
            label = "Activity",
            icon = MehTheme.icons.Activity,
            selected = railTab == 1,
            badge = { Badge(count = 5) },
            onClick = { railTab = 1 },
          )
          NavigationRailItem(
            label = "Files",
            icon = MehTheme.icons.Folder,
            selected = railTab == 2,
            onClick = { railTab = 2 },
          )
        }

        Box(
          modifier = Modifier.weight(1f).padding(MehTheme.spacing.spacing05),
          contentAlignment = Alignment.Center,
        ) {
          Text(
            text = "Active rail destination: ${railDestinations[railTab]}",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textPrimary,
          )
        }
      }
    }

    ShowcaseSection(
      title = "Banner",
      description = "Flush top-of-screen mobile status banners across Info, Success, Warning, Error, and Inverse kinds.",
    ) {
      Column(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        if (showInfoBanner) {
          Banner(
            message = "A new app update is ready to install.",
            kind = BannerKind.Info,
            actionLabel = "Update",
            onActionClick = { lastEvent = "Update tapped" },
            onDismiss = { showInfoBanner = false },
          )
        } else {
          Button(
            text = "Restore Info Banner",
            size = ControlSize.Small,
            onClick = { showInfoBanner = true },
          )
        }
        Banner(
          message = "You are viewing cached data while offline.",
          kind = BannerKind.Warning,
          actionLabel = "Retry",
          onActionClick = { lastEvent = "Retry tapped" },
        )
        Banner(
          message = "Scheduled maintenance tonight at 02:00 UTC.",
          kind = BannerKind.Inverse,
          actionLabel = "Details",
          onActionClick = { lastEvent = "Details tapped" },
        )
      }
      Text(
        text = lastEvent,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "List Item",
      description = "56dp touch-friendly mobile list & settings rows with avatars, icons, badges, and toggles.",
    ) {
      Column(
        modifier =
          Modifier
            .widthIn(max = 460.dp)
            .fillMaxWidth()
            .border(1.dp, MehTheme.colors.borderSubtle01),
      ) {
        ListItem(
          overline = "ACCOUNT",
          headline = "Jerry Shang",
          supportingText = "jerry@tireless.dev • Organization admin",
          leadingContent = {
            Avatar(
              initials = "JS",
              size = AvatarSize.Large,
              color = AvatarColor.Blue,
              badge = { Badge(kind = BadgeKind.Success) },
            )
          },
          trailingContent = {
            Icon(
              image = MehTheme.icons.ChevronRight,
              size = IconSize.Small,
              tint = MehTheme.colors.iconSecondary,
            )
          },
          onClick = { lastEvent = "Account row tapped" },
        )
        ListItem(
          headline = "Offline mode",
          supportingText = "Cache recent cluster metrics locally",
          leadingContent = {
            Icon(
              image = MehTheme.icons.Download,
              size = IconSize.Expressive,
              tint = MehTheme.colors.iconPrimary,
            )
          },
          trailingContent = {
            Toggle(
              toggled = offlineToggle,
              onToggledChange = { offlineToggle = it },
              size = ToggleSize.Small,
            )
          },
          showDivider = false,
        )
      }
    }

    ShowcaseSection(
      title = "Timeline",
      description = "Vertical chronological activity feed with sharp Carbon status nodes and hairline connectors.",
    ) {
      Timeline(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        entries =
          listOf(
            TimelineEntry(
              title = "Build artifact signed",
              timestamp = "14:02",
              description = "Release v2.4.1 verified with SHA-256 checksum.",
              status = TimelineStatus.Completed,
            ),
            TimelineEntry(
              title = "Rolling out to us-east-1",
              timestamp = "14:05",
              description = "3 of 4 nodes updated and passing health probes.",
              status = TimelineStatus.Current,
            ),
            TimelineEntry(
              title = "High latency warning",
              timestamp = "14:07",
              description = "Edge cache warm-up exceeded 250ms p95 threshold.",
              status = TimelineStatus.Warning,
            ),
            TimelineEntry(
              title = "Promote to global traffic",
              timestamp = "Pending",
              description = "Waiting for regional health checks.",
              status = TimelineStatus.Pending,
            ),
          ),
      )
    }
  }
}

@Composable
private fun MobileCardsPickersAndSelectionScreen() {
  val regions = listOf("us-east-1", "us-west-2", "eu-central-1", "ap-northeast-1", "ap-south-1")
  val times = listOf("08:00", "09:00", "10:00", "11:00", "12:00")
  var selectedRegionIndex by remember { mutableIntStateOf(2) }
  var selectedTimeIndex by remember { mutableIntStateOf(1) }
  var selectedCount by remember { mutableIntStateOf(3) }
  var lastEvent by remember { mutableStateOf("Interact with the selection bar, picker, or card") }

  val team =
    listOf(
      AvatarGroupItem(initials = "JS", color = AvatarColor.Blue),
      AvatarGroupItem(initials = "AL", color = AvatarColor.Teal),
      AvatarGroupItem(initials = "MK", color = AvatarColor.Purple),
      AvatarGroupItem(initials = "RN", color = AvatarColor.Green),
      AvatarGroupItem(initials = "TK", color = AvatarColor.Magenta),
    )

  ShowcasePage(
    title = SampleRoute.MobileCardsPickersAndSelection.title,
    subtitle = SampleRoute.MobileCardsPickersAndSelection.subtitle,
  ) {
    ShowcaseSection(
      title = "Contextual Action Bar",
      description = "Multi-select batch action bar replacing TopAppBar when items are selected.",
    ) {
      Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        Button(
          text = "Select +1",
          size = ControlSize.Small,
          onClick = { selectedCount++ },
        )
        Button(
          text = "Reset",
          kind = ButtonKind.Secondary,
          size = ControlSize.Small,
          onClick = { selectedCount = 3 },
        )
      }

      Column(
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        ContextualActionBar(
          selectedCount = selectedCount,
          onClearSelection = {
            selectedCount = 0
            lastEvent = "Selection cleared"
          },
          surface = ContextualActionBarSurface.Brand,
          actions = {
            ContextualActionBarAction(
              icon = MehTheme.icons.Copy,
              contentDescription = "Copy",
              onClick = { lastEvent = "Copied $selectedCount items" },
            )
            ContextualActionBarAction(
              icon = MehTheme.icons.Download,
              contentDescription = "Export",
              onClick = { lastEvent = "Exported $selectedCount items" },
            )
            ContextualActionBarAction(
              icon = MehTheme.icons.TrashCan,
              contentDescription = "Delete",
              onClick = { lastEvent = "Deleted $selectedCount items" },
            )
          },
        )
        ContextualActionBar(
          selectedCount = selectedCount,
          onClearSelection = {
            selectedCount = 0
            lastEvent = "Inverse selection cleared"
          },
          surface = ContextualActionBarSurface.Inverse,
          actions = {
            ContextualActionBarAction(
              icon = MehTheme.icons.Download,
              contentDescription = "Export",
              onClick = { lastEvent = "Exported from inverse bar" },
            )
          },
        )
      }

      Text(
        text = lastEvent,
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "Wheel Picker",
      description = "Vertical snap-to-item drum picker with Carbon center selection band.",
    ) {
      Row(
        modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        WheelPicker(
          items = regions,
          selectedIndex = selectedRegionIndex,
          onSelectedIndexChange = { selectedRegionIndex = it },
          modifier = Modifier.weight(1.4f).border(1.dp, MehTheme.colors.borderSubtle01),
        )
        WheelPicker(
          items = times,
          selectedIndex = selectedTimeIndex,
          onSelectedIndexChange = { selectedTimeIndex = it },
          modifier = Modifier.weight(1f).border(1.dp, MehTheme.colors.borderSubtle01),
        )
      }
      Text(
        text = "Selected: ${regions[selectedRegionIndex]} at ${times[selectedTimeIndex]}",
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }

    ShowcaseSection(
      title = "Card & Avatar Group",
      description = "Structured mobile feed card with media header, tags, overlapping avatar stack, and action footer.",
    ) {
      Card(
        overline = "PRODUCTION CLUSTER",
        title = "us-east-1 primary",
        subtitle = "Kubernetes 1.31 • 4 healthy nodes",
        media = {
          Box(
            modifier =
              Modifier
                .fillMaxWidth()
                .height(72.dp)
                .background(MehTheme.colors.layerAccent01),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = "99.98% uptime • 18ms p95",
              style = MehTheme.typography.code02,
              color = MehTheme.colors.textPrimary,
            )
          }
        },
        headerAction = { Tag(text = "Healthy", type = TagType.Green) },
        footer = {
          Button(
            text = "Logs",
            kind = ButtonKind.Ghost,
            size = ControlSize.Small,
            onClick = { lastEvent = "Card Logs tapped" },
          )
          Button(
            text = "Scale",
            kind = ButtonKind.Primary,
            size = ControlSize.Small,
            onClick = { lastEvent = "Card Scale tapped" },
          )
        },
        modifier = Modifier.widthIn(max = 460.dp),
      ) {
        Text(
          text = "Auto-scaling active across 3 availability zones with zero failed probes in the last 24h.",
          style = MehTheme.typography.body01,
          color = MehTheme.colors.textSecondary,
        )
        AvatarGroup(
          items = team,
          maxVisible = 3,
          size = AvatarSize.Small,
          ringColor = MehTheme.colors.layer01,
        )
      }
    }
  }
}

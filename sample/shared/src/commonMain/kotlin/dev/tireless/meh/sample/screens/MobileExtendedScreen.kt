// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.AdaptiveNavigationItem
import dev.tireless.meh.component.AdaptiveNavigationType
import dev.tireless.meh.component.AdaptiveScaffold
import dev.tireless.meh.component.BottomActionBar
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.CalendarStrip
import dev.tireless.meh.component.CalendarStripDay
import dev.tireless.meh.component.Card
import dev.tireless.meh.component.Carousel
import dev.tireless.meh.component.CircularProgress
import dev.tireless.meh.component.CircularProgressSize
import dev.tireless.meh.component.CircularProgressStatus
import dev.tireless.meh.component.Coachmark
import dev.tireless.meh.component.CoachmarkCard
import dev.tireless.meh.component.ColorSwatchDefaults
import dev.tireless.meh.component.ColorSwatchPicker
import dev.tireless.meh.component.ContentSwitcher
import dev.tireless.meh.component.DescriptionItem
import dev.tireless.meh.component.DescriptionList
import dev.tireless.meh.component.DescriptionListLayout
import dev.tireless.meh.component.LargeTopAppBar
import dev.tireless.meh.component.MetricTile
import dev.tireless.meh.component.MetricTrend
import dev.tireless.meh.component.Rating
import dev.tireless.meh.component.SearchBar
import dev.tireless.meh.component.SectionHeader
import dev.tireless.meh.component.SegmentedProgressBar
import dev.tireless.meh.component.SegmentedProgressStatus
import dev.tireless.meh.component.SpeedDial
import dev.tireless.meh.component.SpeedDialAction
import dev.tireless.meh.component.StatusIndicator
import dev.tireless.meh.component.StatusIndicatorKind
import dev.tireless.meh.component.StatusIndicatorSize
import dev.tireless.meh.component.Stepper
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.Toggle
import dev.tireless.meh.component.TopAppBar
import dev.tireless.meh.component.TopAppBarAction
import dev.tireless.meh.component.TopAppBarSurface
import dev.tireless.meh.component.WindowSizeClass
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Composable
internal fun MobileSearchBarSection() {
  var query by remember { mutableStateOf("") }
  var status by remember { mutableStateOf("Type 'us' or 'eu' to filter suggestions") }

  val allSuggestions = listOf("us-east-1 • production", "us-west-2 • staging", "eu-central-1 • production")
  val filteredSuggestions =
    if (query.isBlank()) {
      emptyList()
    } else {
      allSuggestions.filter { it.contains(query, ignoreCase = true) }
    }

  ShowcaseSection(
    title = "Mobile Search Bar",
    description = "Full-width 56dp mobile search header with back icon, live clear button, and filtered suggestions.",
  ) {
    SearchBar(
      query = query,
      onQueryChange = { query = it },
      placeholder = "Type 'us' or 'eu' to filter...",
      onBackClick = { status = "Search back tapped" },
      suggestions = filteredSuggestions,
      onSuggestionClick = {
        query = it
        status = "Selected suggestion: $it"
      },
      modifier = Modifier.widthIn(max = 460.dp),
    )
    Text(text = status, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
  }
}

@Composable
internal fun SpeedDialSection() {
  var speedDialExpanded by remember { mutableStateOf(false) }
  var status by remember { mutableStateOf("Tap the speed dial FAB to expand secondary actions") }

  ShowcaseSection(
    title = "Speed Dial",
    description = "Expandable Carbon FAB menu revealing labeled secondary actions.",
  ) {
    Box(
      modifier = Modifier.widthIn(max = 320.dp).fillMaxWidth(),
      contentAlignment = Alignment.BottomEnd,
    ) {
      SpeedDial(
        expanded = speedDialExpanded,
        onExpandedChange = { speedDialExpanded = it },
        actions =
          listOf(
            SpeedDialAction(
              label = "New deployment",
              icon = MehTheme.icons.Add,
              onClick = { status = "SpeedDial: New deployment" },
            ),
            SpeedDialAction(
              label = "Export logs",
              icon = MehTheme.icons.Download,
              onClick = { status = "SpeedDial: Export logs" },
            ),
            SpeedDialAction(
              label = "Filter clusters",
              icon = MehTheme.icons.Filter,
              onClick = { status = "SpeedDial: Filter clusters" },
            ),
          ),
      )
    }
    Text(text = status, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
  }
}

@Composable
internal fun StepperSection() {
  var replicas by remember { mutableIntStateOf(3) }

  ShowcaseSection(
    title = "Compact Stepper",
    description = "Inline quantity stepper control with minimum and maximum bounds.",
  ) {
    Row(
      modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(text = "Cluster replicas (1–10)", style = MehTheme.typography.bodyCompact01)
      Stepper(
        value = replicas,
        min = 1,
        max = 10,
        onValueChange = { replicas = it },
      )
    }
  }
}

@Composable
internal fun RatingSection() {
  var rating by remember { mutableIntStateOf(4) }

  ShowcaseSection(
    title = "Star Rating",
    description = "Interactive vector star rating control with optional numeric value label.",
  ) {
    Row(
      modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Text(text = "Release rating", style = MehTheme.typography.bodyCompact01)
      Rating(
        value = rating,
        onValueChange = { rating = it },
        showValueLabel = true,
      )
    }
  }
}

@Composable
internal fun LargeTopAppBarSection() {
  var collapsed by remember { mutableStateOf(false) }
  var status by remember { mutableStateOf("Toggle collapse or tap bar actions") }

  ShowcaseSection(
    title = "Large Collapsing Top App Bar",
    description = "Transitions smoothly between an expanded heading04 header and compact 56dp TopAppBar.",
  ) {
    Toggle(
      toggled = collapsed,
      onToggledChange = { collapsed = it },
      label = "Collapsed state",
    )
    LargeTopAppBar(
      title = "Deployments",
      subtitle = "us-east-1 • 4 active clusters",
      collapsedFraction = if (collapsed) 1f else 0f,
      navigationIcon = MehTheme.icons.ChevronLeft,
      onNavigationClick = { status = "Large bar back tapped" },
      surface = TopAppBarSurface.Layer,
      actions = {
        TopAppBarAction(
          icon = MehTheme.icons.Search,
          contentDescription = "Search",
          onClick = { status = "Large bar search tapped" },
        )
      },
      modifier = Modifier.widthIn(max = 460.dp),
    )
    Text(text = status, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
  }
}

@Composable
internal fun SectionHeaderAndMetricTilesSection() {
  var status by remember { mutableStateOf("Tap section actions to test") }

  ShowcaseSection(
    title = "Section Header & Metric Tiles",
    description = "Mobile dashboard section headers paired with Carbon KPI stat blocks.",
  ) {
    Column(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
    ) {
      SectionHeader(
        title = "Live Telemetry",
        subtitle = "Last 24 hours across production",
        actionLabel = "See all",
        onActionClick = { status = "See all telemetry tapped" },
        showDivider = true,
      )
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        MetricTile(
          label = "Throughput",
          value = "42.8k",
          delta = "+12.4%",
          trend = MetricTrend.Positive,
          caption = "req/s",
          modifier = Modifier.weight(1f),
        )
        MetricTile(
          label = "Error Rate",
          value = "0.42%",
          delta = "+0.18%",
          trend = MetricTrend.Negative,
          caption = "vs. 24h",
          modifier = Modifier.weight(1f),
        )
      }
      Text(text = status, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
    }
  }
}

@Composable
internal fun BottomActionBarSection() {
  var confirmed by remember { mutableStateOf(false) }

  ShowcaseSection(
    title = "Bottom Action Bar",
    description = "Sticky bottom mobile CTA bar pairing a summary metric with a primary action.",
  ) {
    Column(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
    ) {
      BottomActionBar(
        summaryLabel = "Estimated monthly",
        summaryValue = "$148.00",
        primaryActionLabel = if (confirmed) "Reset" else "Deploy cluster",
        onPrimaryActionClick = { confirmed = !confirmed },
      )
      Text(
        text = if (confirmed) "Deployment queued" else "Tap the primary CTA to test",
        style = MehTheme.typography.label01,
        color = MehTheme.colors.textSecondary,
      )
    }
  }
}

@Composable
internal fun SegmentedProgressBarSection() {
  var completedSteps by remember { mutableIntStateOf(2) }

  ShowcaseSection(
    title = "Segmented Progress Bar",
    description = "Multi-segment progress indicator for step-by-step provisioning or onboarding flows.",
  ) {
    Column(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
    ) {
      SegmentedProgressBar(
        segments = 4,
        completedSegments = completedSteps,
        activeSegmentProgress = if (completedSteps < 4) 0.5f else 0f,
        label = "Cluster provisioning",
        status = if (completedSteps == 4) SegmentedProgressStatus.Success else SegmentedProgressStatus.Active,
      )
      Button(
        text = if (completedSteps < 4) "Next step" else "Reset",
        size = ControlSize.Small,
        onClick = {
          completedSteps = if (completedSteps < 4) completedSteps + 1 else 0
        },
      )
    }
  }
}

@Composable
internal fun CoachmarkSection() {
  var showCoachmark by remember { mutableStateOf(false) }
  var status by remember { mutableStateOf("Launch the modal coachmark or interact with the inline card") }

  ShowcaseSection(
    title = "Coachmark",
    description = "High-contrast onboarding callout card and modal overlay.",
  ) {
    Button(
      text = "Open Modal Coachmark",
      size = ControlSize.Small,
      onClick = { showCoachmark = true },
    )
    Text(text = status, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
    CoachmarkCard(
      stepLabel = "STEP 1 OF 3",
      title = "Quick cluster actions",
      description = "Swipe left on any cluster row to copy its ID, export logs, or trigger a rollback.",
      skipActionLabel = "Skip",
      onSkipActionClick = { status = "Inline coachmark skipped" },
      primaryActionLabel = "Next",
      onPrimaryActionClick = { status = "Inline coachmark next tapped" },
    )
  }

  if (showCoachmark) {
    Coachmark(
      stepLabel = "STEP 1 OF 3",
      title = "Quick cluster actions",
      description = "Swipe left on any cluster row to copy its ID, export logs, or trigger a rollback.",
      skipActionLabel = "Skip",
      onSkipActionClick = {
        showCoachmark = false
        status = "Modal coachmark skipped"
      },
      primaryActionLabel = "Got it",
      onPrimaryActionClick = {
        showCoachmark = false
        status = "Modal coachmark completed"
      },
      onDismissRequest = { showCoachmark = false },
    )
  }
}

@Composable
internal fun AdaptiveScaffoldSection() {
  var adaptiveModeIndex by remember { mutableIntStateOf(0) }
  var adaptiveDestination by remember { mutableStateOf("overview") }

  val adaptiveItems =
    listOf(
      AdaptiveNavigationItem(id = "overview", label = "Overview", icon = MehTheme.icons.Dashboard),
      AdaptiveNavigationItem(id = "alerts", label = "Alerts", icon = MehTheme.icons.Notification, badgeCount = 3),
      AdaptiveNavigationItem(id = "settings", label = "Settings", icon = MehTheme.icons.Settings),
    )
  val adaptiveModes =
    listOf(
      AdaptiveNavigationType.BottomBar,
      AdaptiveNavigationType.NavigationRail,
      AdaptiveNavigationType.PermanentDrawer,
    )

  ShowcaseSection(
    title = "Adaptive Scaffold & WindowSizeClass",
    description = "Switches navigation chrome across Compact (BottomBar), Medium (NavigationRail), and Expanded (PermanentDrawer).",
  ) {
    ContentSwitcher(
      selectedIndex = adaptiveModeIndex,
      options = listOf("BottomBar", "NavigationRail", "Drawer"),
      onOptionSelect = { adaptiveModeIndex = it },
      modifier = Modifier.widthIn(max = 380.dp).fillMaxWidth(),
    )
    Box(
      modifier =
        Modifier
          .widthIn(max = 640.dp)
          .fillMaxWidth()
          .height(240.dp)
          .border(1.dp, MehTheme.colors.borderSubtle01),
    ) {
      AdaptiveScaffold(
        items = adaptiveItems,
        selectedItemId = adaptiveDestination,
        onItemSelect = { adaptiveDestination = it.id },
        navigationType = adaptiveModes[adaptiveModeIndex],
        drawerWidth = 180.dp,
        topBar = { TopAppBar(title = "Adaptive (${adaptiveModes[adaptiveModeIndex].name})") },
        drawerHeader = {
          Text(
            text = "Workspace",
            style = MehTheme.typography.headingCompact01,
            color = MehTheme.colors.textPrimary,
          )
        },
      ) { sizeClass: WindowSizeClass, padding ->
        Column(
          modifier = Modifier.padding(padding).padding(MehTheme.spacing.spacing05),
          verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
        ) {
          Text(
            text = "Active destination: $adaptiveDestination",
            style = MehTheme.typography.headingCompact01,
            color = MehTheme.colors.textPrimary,
          )
          Text(
            text = "Detected WindowSizeClass: ${sizeClass.widthSizeClass} × ${sizeClass.heightSizeClass}",
            style = MehTheme.typography.label01,
            color = MehTheme.colors.textSecondary,
          )
        }
      }
    }
  }
}

@Composable
internal fun CalendarStripSection() {
  val days =
    listOf(
      CalendarStripDay(id = "mon", dayOfWeek = "Mon", dayOfMonth = "24", hasEvent = true),
      CalendarStripDay(id = "tue", dayOfWeek = "Tue", dayOfMonth = "25", isToday = true, hasEvent = true),
      CalendarStripDay(id = "wed", dayOfWeek = "Wed", dayOfMonth = "26"),
      CalendarStripDay(id = "thu", dayOfWeek = "Thu", dayOfMonth = "27", hasEvent = true),
      CalendarStripDay(id = "fri", dayOfWeek = "Fri", dayOfMonth = "28"),
      CalendarStripDay(id = "sat", dayOfWeek = "Sat", dayOfMonth = "29", enabled = false),
      CalendarStripDay(id = "sun", dayOfWeek = "Sun", dayOfMonth = "30", enabled = false),
    )
  var selectedDayId by remember { mutableStateOf("thu") }
  var weekStatus by remember { mutableStateOf("Selected day: thu") }

  ShowcaseSection(
    title = "Calendar Strip",
    description = "Lightweight horizontal 7-day strip with today border, event indicators, and disabled weekends.",
  ) {
    CalendarStrip(
      days = days,
      selectedDayId = selectedDayId,
      onDaySelect = {
        selectedDayId = it.id
        weekStatus = "Selected day: ${it.id}"
      },
      monthLabel = "November 2026",
      onPreviousClick = { weekStatus = "Previous week tapped" },
      onNextClick = { weekStatus = "Next week tapped" },
      modifier = Modifier.widthIn(max = 460.dp),
    )
    Text(
      text = weekStatus,
      style = MehTheme.typography.label01,
      color = MehTheme.colors.textSecondary,
    )
  }
}

@Composable
internal fun CircularProgressSection() {
  var progress by remember { mutableFloatStateOf(0.76f) }

  ShowcaseSection(
    title = "Circular Progress",
    description = "Determinate Carbon ring gauges across Small, Medium, and Large sizes and semantic statuses.",
  ) {
    Row(
      horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing05),
      verticalAlignment = Alignment.Bottom,
    ) {
      CircularProgress(
        progress = progress,
        size = CircularProgressSize.Small,
        label = "CPU",
      )
      CircularProgress(
        progress = progress,
        size = CircularProgressSize.Medium,
        status =
          when {
            progress >= 0.9f -> CircularProgressStatus.Error
            progress >= 0.8f -> CircularProgressStatus.Warning
            else -> CircularProgressStatus.Active
          },
        label = "Storage",
        caption = "Live gauge",
      )
      CircularProgress(
        progress = 0.99f,
        size = CircularProgressSize.Large,
        status = CircularProgressStatus.Success,
        label = "Uptime",
        valueText = "99.9%",
      )
    }
    Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
      Button(
        text = "-10%",
        size = ControlSize.Small,
        onClick = { progress = (progress - 0.1f).coerceAtLeast(0f) },
      )
      Button(
        text = "+10%",
        size = ControlSize.Small,
        onClick = { progress = (progress + 0.1f).coerceAtMost(1f) },
      )
    }
  }
}

@Composable
internal fun StatusIndicatorSection() {
  ShowcaseSection(
    title = "Status Indicator",
    description = "Standardized Carbon status dots and filled icons across health and connectivity states.",
  ) {
    Row(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing07),
    ) {
      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        StatusIndicator(label = "Operational", kind = StatusIndicatorKind.Active, subtext = "us-east-1")
        StatusIndicator(label = "Syncing", kind = StatusIndicatorKind.Info)
        StatusIndicator(label = "Degraded", kind = StatusIndicatorKind.Warning)
        StatusIndicator(label = "Outage", kind = StatusIndicatorKind.Error)
      }
      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        StatusIndicator(label = "Healthy", kind = StatusIndicatorKind.Active, showIcon = true)
        StatusIndicator(label = "High latency", kind = StatusIndicatorKind.Warning, showIcon = true)
        StatusIndicator(label = "Paused", kind = StatusIndicatorKind.Paused, showIcon = true)
        StatusIndicator(label = "Offline", kind = StatusIndicatorKind.Offline, showIcon = true)
      }
    }
  }
}

@Composable
internal fun DescriptionListSection() {
  var copiedText by remember { mutableStateOf("Tap copy on any description row") }

  ShowcaseSection(
    title = "Description List",
    description = "Read-only key-value rows in Horizontal and Stacked layouts with optional copy actions.",
  ) {
    Column(
      modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
    ) {
      DescriptionList(
        title = "Deployment Summary",
        items =
          listOf(
            DescriptionItem(
              term = "Cluster ID",
              description = "prod-us-east-04",
              onCopyClick = { copiedText = "Copied prod-us-east-04" },
            ),
            DescriptionItem(
              term = "Status",
              description = "",
              trailing = {
                StatusIndicator(
                  label = "Active",
                  kind = StatusIndicatorKind.Active,
                  size = StatusIndicatorSize.Small,
                )
              },
            ),
            DescriptionItem(
              term = "Monthly Estimate",
              description = "$248.00",
              supportingText = "Billed on the 1st",
            ),
          ),
      )
      DescriptionList(
        title = "Webhook Endpoint",
        layout = DescriptionListLayout.Stacked,
        items =
          listOf(
            DescriptionItem(
              term = "Destination URL",
              description = "https://api.tireless.dev/v2/hooks/deployments",
              supportingText = "TLS 1.3 verified",
              onCopyClick = { copiedText = "Copied webhook URL" },
            ),
          ),
      )
    }
    Text(text = copiedText, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
  }
}

@Composable
internal fun ColorSwatchPickerSection() {
  var selectedSwatchId by remember { mutableStateOf("teal-50") }

  ShowcaseSection(
    title = "Color Swatch Picker",
    description = "Sharp Carbon color grid with double-ring focus selection and auto-contrast checkmarks.",
  ) {
    ColorSwatchPicker(
      swatches = ColorSwatchDefaults.CarbonPalette,
      selectedId = selectedSwatchId,
      onSelect = { selectedSwatchId = it.id },
      label = "Workspace accent",
      modifier = Modifier.widthIn(max = 320.dp),
    )
  }
}

@Composable
internal fun CarouselSection() {
  val slides =
    listOf(
      Triple("OBSERVABILITY", "Real-time Traces", "Inspect p99 latency spikes across all regions."),
      Triple("AUTOMATION", "Zero-downtime Rollouts", "Canary deployments with automatic rollback."),
      Triple("SECURITY", "Policy Guardrails", "Enforce signed artifacts before production."),
    )

  ShowcaseSection(
    title = "Carousel",
    description = "Snap-scrolling HorizontalPager carousel with peek spacing and synchronized PageIndicator.",
  ) {
    Carousel(
      itemCount = slides.size,
      modifier = Modifier.widthIn(max = 460.dp),
    ) { index ->
      val (overline, title, body) = slides[index]
      Card(
        overline = overline,
        title = title,
        subtitle = "Slide ${index + 1} of ${slides.size}",
      ) {
        Text(
          text = body,
          style = MehTheme.typography.body01,
          color = MehTheme.colors.textSecondary,
        )
      }
    }
  }
}

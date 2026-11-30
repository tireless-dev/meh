// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.BottomActionBar
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.Coachmark
import dev.tireless.meh.component.CoachmarkCard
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
import dev.tireless.meh.component.Stepper
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.Toggle
import dev.tireless.meh.component.TopAppBarAction
import dev.tireless.meh.component.TopAppBarSurface
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Composable
fun MobileExtendedContent(route: SampleRoute) {
  when (route) {
    SampleRoute.MobileControlsAndSearch -> MobileControlsAndSearchScreen()
    SampleRoute.MobileDashboardAndOnboarding -> MobileDashboardAndOnboardingScreen()
    else -> Unit
  }
}

@Composable
private fun MobileControlsAndSearchScreen() {
  var query by remember { mutableStateOf("") }
  var speedDialExpanded by remember { mutableStateOf(false) }
  var replicas by remember { mutableIntStateOf(3) }
  var rating by remember { mutableIntStateOf(4) }
  var status by remember { mutableStateOf("Interact with the search bar, speed dial, stepper, or rating") }

  val allSuggestions = listOf("us-east-1 • production", "us-west-2 • staging", "eu-central-1 • production")
  val filteredSuggestions =
    if (query.isBlank()) {
      emptyList()
    } else {
      allSuggestions.filter { it.contains(query, ignoreCase = true) }
    }

  ShowcasePage(
    title = SampleRoute.MobileControlsAndSearch.title,
    subtitle = SampleRoute.MobileControlsAndSearch.subtitle,
  ) {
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
    }

    ShowcaseSection(
      title = "Compact Stepper & Star Rating",
      description = "Inline quantity stepper and vector star rating control.",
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
}

@Composable
private fun MobileDashboardAndOnboardingScreen() {
  var collapsed by remember { mutableStateOf(false) }
  var completedSteps by remember { mutableIntStateOf(2) }
  var showCoachmark by remember { mutableStateOf(false) }
  var status by remember { mutableStateOf("Toggle header collapse or launch the modal coachmark") }

  ShowcasePage(
    title = SampleRoute.MobileDashboardAndOnboarding.title,
    subtitle = SampleRoute.MobileDashboardAndOnboarding.subtitle,
  ) {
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
    }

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
      }
    }

    ShowcaseSection(
      title = "Segmented Progress Bar & Bottom Action Bar",
      description = "Multi-segment progress indicator and sticky bottom mobile CTA bar.",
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
        BottomActionBar(
          summaryLabel = "Estimated monthly",
          summaryValue = "$148.00",
          primaryActionLabel = if (completedSteps < 4) "Next step" else "Reset",
          onPrimaryActionClick = {
            completedSteps = if (completedSteps < 4) completedSteps + 1 else 0
          },
        )
      }
    }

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

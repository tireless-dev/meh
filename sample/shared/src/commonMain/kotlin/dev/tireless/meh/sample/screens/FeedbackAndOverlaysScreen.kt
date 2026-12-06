// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.ActionableNotification
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.CalloutNotification
import dev.tireless.meh.component.DefinitionTooltip
import dev.tireless.meh.component.IconButton
import dev.tireless.meh.component.InlineLoading
import dev.tireless.meh.component.InlineNotification
import dev.tireless.meh.component.Link
import dev.tireless.meh.component.Loading
import dev.tireless.meh.component.LoadingStatus
import dev.tireless.meh.component.Modal
import dev.tireless.meh.component.NotificationType
import dev.tireless.meh.component.Popover
import dev.tireless.meh.component.PopoverAlign
import dev.tireless.meh.component.ProgressBar
import dev.tireless.meh.component.ProgressBarStatus
import dev.tireless.meh.component.ProgressIndicator
import dev.tireless.meh.component.Slider
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.ToastNotification
import dev.tireless.meh.component.Toggletip
import dev.tireless.meh.component.Tooltip
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.LoadingSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.ModalSize
import dev.tireless.meh.theme.ProgressBarSize

@Composable
fun FeedbackAndOverlaysContent(route: SampleRoute) {
  when (route) {
    SampleRoute.Notification -> NotificationsShowcase()
    SampleRoute.Loading -> LoadingShowcase()
    SampleRoute.ProgressBar -> ProgressBarShowcase()
    SampleRoute.ProgressIndicator -> ProgressIndicatorShowcase()
    SampleRoute.Modal -> ModalsShowcase()
    SampleRoute.Popover -> PopoverShowcase()
    SampleRoute.Tooltip -> TooltipShowcase()
    SampleRoute.Toggletip -> ToggletipShowcase()
    else -> Unit
  }
}

@Composable
private fun NotificationsShowcase() {
  var showToast by remember { mutableStateOf(true) }
  var actionMessage by remember { mutableStateOf("Interact with notifications below") }

  ShowcasePage(
    title = SampleRoute.Notification.title,
    subtitle = SampleRoute.Notification.subtitle,
  ) {
    ShowcaseSection(
      title = "Inline Notifications",
      description = actionMessage,
    ) {
      InlineNotification(
        title = "Deployment complete",
        subtitle = "Version 0.2.0 is live across all regions.",
        type = NotificationType.Success,
      )
      InlineNotification(
        title = "Scheduled maintenance",
        subtitle = "Database replicas will upgrade at 02:00 UTC.",
        type = NotificationType.Info,
      )
      InlineNotification(
        title = "High memory utilization",
        subtitle = "Cluster node eu-central-1b is at 88% capacity.",
        type = NotificationType.Warning,
      )
      InlineNotification(
        title = "Build failed",
        subtitle = "Check compiler logs for details.",
        type = NotificationType.Error,
      )
    }

    ShowcaseSection(title = "Toast, Actionable & Callout") {
      if (showToast) {
        ToastNotification(
          title = "Artifact published",
          subtitle = "dev.tireless:meh:0.2.0 pushed to Maven Local.",
          caption = "Just now",
          type = NotificationType.Success,
          onClose = { showToast = false },
        )
      } else {
        Button(
          text = "Show toast again",
          size = ControlSize.Small,
          kind = ButtonKind.Secondary,
          onClick = { showToast = true },
        )
      }

      ActionableNotification(
        title = "Session expiring soon",
        subtitle = "Your authentication token expires in 5 minutes.",
        actionButtonLabel = "Refresh",
        onActionButtonClick = { actionMessage = "Session token refreshed!" },
        type = NotificationType.Warning,
      )

      CalloutNotification(
        title = "Standalone Icon Pack",
        subtitle = "carbon-icons can be used independently without depending on meh.",
        type = NotificationType.Info,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LoadingShowcase() {
  var inlineStatus by remember { mutableStateOf(LoadingStatus.Active) }

  ShowcasePage(
    title = SampleRoute.Loading.title,
    subtitle = SampleRoute.Loading.subtitle,
  ) {
    ShowcaseSection(title = "Loading & Inline Loading") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing07),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        Loading(size = LoadingSize.Small)
        Loading(size = LoadingSize.Large)
        Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
          InlineLoading(
            status = inlineStatus,
            description =
              when (inlineStatus) {
                LoadingStatus.Active -> "Submitting request..."
                LoadingStatus.Finished -> "Submitted successfully"
                LoadingStatus.Error -> "Submission failed"
                LoadingStatus.Inactive -> "Idle"
              },
          )
          FlowRow(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
            LoadingStatus.entries.forEach { status ->
              Button(
                text = status.name,
                size = ControlSize.Small,
                kind = if (inlineStatus == status) ButtonKind.Primary else ButtonKind.Tertiary,
                onClick = { inlineStatus = status },
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ProgressBarShowcase() {
  var progress by remember { mutableFloatStateOf(64f) }

  ShowcasePage(
    title = SampleRoute.ProgressBar.title,
    subtitle = SampleRoute.ProgressBar.subtitle,
  ) {
    ShowcaseSection(title = "Progress Bar") {
      ProgressBar(
        label = "Uploading bundle",
        value = progress,
        max = 100f,
        helperText = "${progress.toInt()}% complete",
        size = ProgressBarSize.Big,
      )
      Slider(
        value = progress,
        onValueChange = { progress = it },
        label = "Adjust progress",
        min = 0f,
        max = 100f,
        hideTextInput = true,
      )
      ProgressBar(
        label = "Indeterminate sync",
        value = null,
        helperText = "Waiting for remote worker...",
        size = ProgressBarSize.Small,
      )
      ProgressBar(
        label = "Verification complete",
        value = 100f,
        status = ProgressBarStatus.Finished,
        helperText = "All checks passed",
      )
    }
  }
}

@Composable
private fun ProgressIndicatorShowcase() {
  var currentStep by remember { mutableIntStateOf(1) }

  ShowcasePage(
    title = SampleRoute.ProgressIndicator.title,
    subtitle = SampleRoute.ProgressIndicator.subtitle,
  ) {
    ShowcaseSection(title = "Progress Indicator") {
      val steps = listOf("Configure", "Validate", "Deploy", "Verify")
      ProgressIndicator(
        currentIndex = currentStep,
        steps = steps,
        onStepClick = { currentStep = it },
        spaceEqually = true,
      )
      Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        Button(
          text = "Previous",
          size = ControlSize.Small,
          kind = ButtonKind.Secondary,
          enabled = currentStep > 0,
          onClick = { currentStep = (currentStep - 1).coerceAtLeast(0) },
        )
        Button(
          text = "Next",
          size = ControlSize.Small,
          enabled = currentStep < steps.lastIndex,
          onClick = { currentStep = (currentStep + 1).coerceAtMost(steps.lastIndex) },
        )
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ModalsShowcase() {
  var showStandard by remember { mutableStateOf(false) }
  var showDanger by remember { mutableStateOf(false) }
  var showPassive by remember { mutableStateOf(false) }
  var lastResult by remember { mutableStateOf("Open a modal to test interactions") }

  ShowcasePage(
    title = SampleRoute.Modal.title,
    subtitle = SampleRoute.Modal.subtitle,
  ) {
    ShowcaseSection(
      title = "Modal Variants",
      description = lastResult,
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(text = "Transactional Modal", onClick = { showStandard = true })
        Button(text = "Danger Modal", kind = ButtonKind.Danger.Primary, onClick = { showDanger = true })
        Button(text = "Passive Modal", kind = ButtonKind.Secondary, onClick = { showPassive = true })
      }
    }
  }

  if (showStandard) {
    Modal(
      label = "Account settings",
      title = "Confirm workspace update",
      primaryButtonText = "Save changes",
      onPrimaryButtonClick = {
        lastResult = "Saved changes from transactional modal"
        showStandard = false
      },
      secondaryButtonText = "Cancel",
      onSecondaryButtonClick = {
        lastResult = "Cancelled transactional modal"
        showStandard = false
      },
      onDismissRequest = { showStandard = false },
    ) {
      Text(
        text = "Updating workspace settings will apply immediately to all team members.",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textPrimary,
      )
    }
  }

  if (showDanger) {
    Modal(
      label = "Destructive action",
      title = "Delete deployment environment?",
      danger = true,
      size = ModalSize.Small,
      primaryButtonText = "Delete",
      onPrimaryButtonClick = {
        lastResult = "Confirmed danger action"
        showDanger = false
      },
      secondaryButtonText = "Cancel",
      onSecondaryButtonClick = { showDanger = false },
      onDismissRequest = { showDanger = false },
    ) {
      Text(
        text = "This action permanently removes the staging environment and cannot be undone.",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textPrimary,
      )
    }
  }

  if (showPassive) {
    Modal(
      label = "About",
      title = "meh Compose Multiplatform",
      passive = true,
      onDismissRequest = { showPassive = false },
    ) {
      Text(
        text = "Passive modals present information without requiring a primary action button.",
        style = MehTheme.typography.body01,
        color = MehTheme.colors.textPrimary,
      )
    }
  }
}

@Composable
private fun PopoverShowcase() {
  var popoverExpanded by remember { mutableStateOf(false) }

  ShowcasePage(
    title = SampleRoute.Popover.title,
    subtitle = SampleRoute.Popover.subtitle,
  ) {
    ShowcaseSection(title = "Popover") {
      Popover(
        expanded = popoverExpanded,
        onDismissRequest = { popoverExpanded = false },
        align = PopoverAlign.BottomStart,
        trigger = {
          Button(
            text = if (popoverExpanded) "Hide Popover" else "Show Popover",
            kind = ButtonKind.Secondary,
            onClick = { popoverExpanded = !popoverExpanded },
          )
        },
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(
            text = "Anchored Popover",
            style = MehTheme.typography.headingCompact01,
            color = MehTheme.colors.textPrimary,
          )
          Text(
            text = "Popovers display rich contextual content anchored to a trigger element.",
            style = MehTheme.typography.bodyCompact01,
            color = MehTheme.colors.textSecondary,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TooltipShowcase() {
  ShowcasePage(
    title = SampleRoute.Tooltip.title,
    subtitle = SampleRoute.Tooltip.subtitle,
  ) {
    ShowcaseSection(title = "Tooltip & Definition Tooltip") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        Tooltip(
          text = "Hover or focus for tooltip",
          trigger = {
            IconButton(
              icon = CarbonIcons.Information,
              kind = ButtonKind.Ghost,
              onClick = {},
            )
          },
        )

        DefinitionTooltip(
          term = "Carbon Design System",
          definition = "IBM's open source design system for digital products and experiences.",
        )
      }
    }
  }
}

@Composable
private fun ToggletipShowcase() {
  ShowcasePage(
    title = SampleRoute.Toggletip.title,
    subtitle = SampleRoute.Toggletip.subtitle,
  ) {
    ShowcaseSection(title = "Toggletip") {
      Toggletip(
        label = "Cluster quorum",
        actions = {
          Link(text = "Learn more", onClick = {})
        },
      ) {
        Text(
          text = "Quorum requires a strict majority of voting nodes to commit state changes.",
          style = MehTheme.typography.bodyCompact01,
          color = MehTheme.colors.textOnColor,
        )
      }
    }
  }
}

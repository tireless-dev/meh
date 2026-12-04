// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.dp
import kotlin.math.roundToInt

private val BottomSheetMaxWidth = 600.dp
private val DragHandleWidth = 32.dp
private val DragHandleHeight = 4.dp
private val DismissDragThreshold = 72.dp
private const val DISMISS_FLING_VELOCITY = 800f

/**
 * Carbon-styled mobile Bottom Sheet surface with sharp `0.dp` geometry, `$layer-01` background,
 * `$border-subtle-01` top hairline, optional Carbon drag handle, optional header, and optional
 * flush action footer.
 *
 * Use directly for inline previews or embedded sheets, or wrap in [BottomSheet] for a modal
 * overlay with scrim and drag-to-dismiss support.
 */
@Composable
fun BottomSheetSurface(
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  title: String? = null,
  label: String? = null,
  showDragHandle: Boolean = true,
  showCloseButton: Boolean = true,
  danger: Boolean = false,
  primaryButtonText: String? = null,
  onPrimaryButtonClick: (() -> Unit)? = null,
  primaryButtonEnabled: Boolean = true,
  secondaryButtonText: String? = null,
  onSecondaryButtonClick: (() -> Unit)? = null,
  content: @Composable ColumnScope.() -> Unit,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography
  val hasHeader = title != null || label != null || showCloseButton
  val hasFooter = primaryButtonText != null || secondaryButtonText != null

  Column(
    modifier = modifier
      .widthIn(max = BottomSheetMaxWidth)
      .fillMaxWidth()
      .background(colors.layer01)
      .drawBehind {
        val stroke = 1.dp.toPx()
        drawLine(
          color = colors.borderSubtle01,
          start = Offset(0f, stroke / 2f),
          end = Offset(size.width, stroke / 2f),
          strokeWidth = stroke,
        )
      },
  ) {
    if (showDragHandle) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = spacing.spacing03, bottom = spacing.spacing02),
        contentAlignment = Alignment.Center,
      ) {
        Box(
          modifier = Modifier
            .size(width = DragHandleWidth, height = DragHandleHeight)
            .background(colors.borderStrong01),
        )
      }
    }

    if (hasHeader) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
      ) {
        Column(
          modifier = Modifier
            .weight(1f)
            .padding(
              start = spacing.spacing05,
              top = if (showDragHandle) spacing.spacing03 else spacing.spacing05,
              end = spacing.spacing05,
              bottom = spacing.spacing03,
            ),
        ) {
          if (label != null) {
            BasicText(
              text = label,
              style = typography.label01.copy(color = colors.textSecondary),
              modifier = Modifier.padding(bottom = spacing.spacing02),
            )
          }
          if (title != null) {
            BasicText(
              text = title,
              style = typography.heading03.copy(color = colors.textPrimary),
              modifier = Modifier.semantics { heading() },
            )
          }
        }

        if (showCloseButton) {
          BottomSheetCloseButton(onClick = onDismissRequest)
        }
      }
    }

    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(
          start = spacing.spacing05,
          end = spacing.spacing05,
          top = if (hasHeader) spacing.spacing03 else spacing.spacing05,
          bottom = if (hasFooter) spacing.spacing06 else spacing.spacing07,
        ),
      content = content,
    )

    if (hasFooter) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .height(ControlSize.Large.dp),
      ) {
        if (secondaryButtonText != null) {
          BottomSheetFooterButton(
            text = secondaryButtonText,
            onClick = onSecondaryButtonClick ?: onDismissRequest,
            kind = ButtonKind.Secondary,
            modifier = Modifier.weight(1f),
          )
        }

        if (primaryButtonText != null) {
          BottomSheetFooterButton(
            text = primaryButtonText,
            onClick = onPrimaryButtonClick ?: {},
            enabled = primaryButtonEnabled,
            kind = if (danger) ButtonKind.Danger.Primary else ButtonKind.Primary,
            modifier = Modifier.weight(1f),
          )
        }
      }
    }
  }
}

/**
 * Carbon-styled modal Bottom Sheet anchored to the bottom of the screen over a dimmed `$overlay`
 * backdrop with optional scrim-tap and drag-down dismissal.
 */
@Composable
fun BottomSheet(
  onDismissRequest: () -> Unit,
  modifier: Modifier = Modifier,
  title: String? = null,
  label: String? = null,
  showDragHandle: Boolean = true,
  showCloseButton: Boolean = true,
  dismissOnScrimClick: Boolean = true,
  dragToDismiss: Boolean = true,
  danger: Boolean = false,
  primaryButtonText: String? = null,
  onPrimaryButtonClick: (() -> Unit)? = null,
  primaryButtonEnabled: Boolean = true,
  secondaryButtonText: String? = null,
  onSecondaryButtonClick: (() -> Unit)? = null,
  properties: DialogProperties = DialogProperties(usePlatformDefaultWidth = false),
  content: @Composable ColumnScope.() -> Unit,
) {
  val density = LocalDensity.current
  val dismissThresholdPx = with(density) { DismissDragThreshold.toPx() }
  var dragOffsetPx by remember { mutableFloatStateOf(0f) }

  Dialog(
    onDismissRequest = onDismissRequest,
    properties = properties,
  ) {
    Box(
      modifier = modifier
        .fillMaxSize()
        .background(MehTheme.colors.overlay),
      contentAlignment = Alignment.BottomCenter,
    ) {
      if (dismissOnScrimClick) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .semantics { contentDescription = "Dismiss bottom sheet" }
            .clickable(
              interactionSource = remember { MutableInteractionSource() },
              indication = null,
              role = Role.Button,
              onClick = onDismissRequest,
            ),
        )
      }

      val dragModifier = if (dragToDismiss) {
        Modifier
          .offset { IntOffset(0, dragOffsetPx.roundToInt()) }
          .draggable(
            orientation = Orientation.Vertical,
            state = rememberDraggableState { delta ->
              dragOffsetPx = (dragOffsetPx + delta).coerceAtLeast(0f)
            },
            onDragStopped = { velocity ->
              if (dragOffsetPx >= dismissThresholdPx || velocity >= DISMISS_FLING_VELOCITY) {
                dragOffsetPx = 0f
                onDismissRequest()
              } else {
                dragOffsetPx = 0f
              }
            },
          )
      } else {
        Modifier
      }

      BottomSheetSurface(
        onDismissRequest = onDismissRequest,
        modifier = dragModifier,
        title = title,
        label = label,
        showDragHandle = showDragHandle,
        showCloseButton = showCloseButton,
        danger = danger,
        primaryButtonText = primaryButtonText,
        onPrimaryButtonClick = onPrimaryButtonClick,
        primaryButtonEnabled = primaryButtonEnabled,
        secondaryButtonText = secondaryButtonText,
        onSecondaryButtonClick = onSecondaryButtonClick,
        content = content,
      )
    }
  }
}

@Composable
private fun BottomSheetCloseButton(onClick: () -> Unit) {
  val colors = MehTheme.colors
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    pressed -> colors.layerActive01
    hovered -> colors.layerHover01
    else -> Color.Transparent
  }

  Box(
    modifier = Modifier
      .size(48.dp)
      .background(backgroundColor)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .semantics { contentDescription = "Close bottom sheet" }
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      ),
    contentAlignment = Alignment.Center,
  ) {
    Icon(
      image = Icons.Close,
      size = IconSize.Small,
      tint = colors.iconPrimary,
    )
  }
}

@Composable
private fun BottomSheetFooterButton(
  text: String,
  onClick: () -> Unit,
  kind: ButtonKind,
  modifier: Modifier = Modifier,
  enabled: Boolean = true,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    !enabled -> colors.buttonDisabled

    kind == ButtonKind.Danger.Primary -> when {
      pressed -> colors.buttonDangerActive
      hovered -> colors.buttonDangerHover
      else -> colors.buttonDangerPrimary
    }

    kind == ButtonKind.Secondary -> when {
      pressed -> colors.buttonSecondaryActive
      hovered -> colors.buttonSecondaryHover
      else -> colors.buttonSecondary
    }

    else -> when {
      pressed -> colors.buttonPrimaryActive
      hovered -> colors.buttonPrimaryHover
      else -> colors.buttonPrimary
    }
  }
  val textColor = if (enabled) colors.textOnColor else colors.textOnColorDisabled

  Box(
    modifier = modifier
      .height(ControlSize.Large.dp)
      .background(backgroundColor)
      .then(
        if (focused && enabled) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        enabled = enabled,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing05),
    contentAlignment = Alignment.CenterStart,
  ) {
    BasicText(
      text = text,
      style = MehTheme.typography.bodyCompact01.copy(color = textColor),
      maxLines = 1,
    )
  }
}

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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.Colors
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.MehTheme
import kotlin.math.roundToInt

/**
 * Semantic color kind for a [SwipeAction] button.
 */
enum class SwipeActionKind {
  Primary,
  Secondary,
  Danger,
}

/**
 * Reveal state for [SwipeToAction].
 */
enum class SwipeRevealState {
  Closed,
  StartRevealed,
  EndRevealed,
}

/**
 * Action revealed when horizontally swiping a [SwipeToAction] row.
 */
@Immutable
data class SwipeAction(
  val label: String,
  val onClick: () -> Unit,
  val icon: ImageVector? = null,
  val kind: SwipeActionKind = SwipeActionKind.Primary,
  val contentDescription: String = label,
)

private val DefaultSwipeActionWidth = 72.dp
private const val SWIPE_SNAP_VELOCITY = 600f

/**
 * Carbon-styled swipeable row wrapper that reveals sharp `0.dp` Carbon action buttons on horizontal
 * swipe from the start (left-to-right) and/or end (right-to-left).
 */
@Composable
fun SwipeToAction(
  modifier: Modifier = Modifier,
  startActions: List<SwipeAction> = emptyList(),
  endActions: List<SwipeAction> = emptyList(),
  actionWidth: Dp = DefaultSwipeActionWidth,
  enabled: Boolean = true,
  closeOnActionClick: Boolean = true,
  initialReveal: SwipeRevealState = SwipeRevealState.Closed,
  content: @Composable () -> Unit,
) {
  val density = LocalDensity.current
  val startTotalWidthPx = with(density) { (actionWidth * startActions.size).toPx() }
  val endTotalWidthPx = with(density) { (actionWidth * endActions.size).toPx() }

  val initialOffsetPx = when (initialReveal) {
    SwipeRevealState.Closed -> 0f
    SwipeRevealState.StartRevealed -> startTotalWidthPx
    SwipeRevealState.EndRevealed -> -endTotalWidthPx
  }
  var offsetPx by remember(initialReveal, startTotalWidthPx, endTotalWidthPx) {
    mutableFloatStateOf(initialOffsetPx)
  }

  val draggableState = rememberDraggableState { delta ->
    offsetPx = (offsetPx + delta).coerceIn(-endTotalWidthPx, startTotalWidthPx)
  }

  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(IntrinsicSize.Min)
      .clipToBounds(),
  ) {
    if (startActions.isNotEmpty() && offsetPx > 0f) {
      Row(
        modifier = Modifier
          .align(Alignment.CenterStart)
          .fillMaxHeight(),
      ) {
        startActions.forEach { action ->
          SwipeActionTile(
            action = action,
            width = actionWidth,
            onClick = {
              action.onClick()
              if (closeOnActionClick) {
                offsetPx = 0f
              }
            },
          )
        }
      }
    }

    if (endActions.isNotEmpty() && offsetPx < 0f) {
      Row(
        modifier = Modifier
          .align(Alignment.CenterEnd)
          .fillMaxHeight(),
      ) {
        endActions.forEach { action ->
          SwipeActionTile(
            action = action,
            width = actionWidth,
            onClick = {
              action.onClick()
              if (closeOnActionClick) {
                offsetPx = 0f
              }
            },
          )
        }
      }
    }

    Box(
      modifier = Modifier
        .fillMaxWidth()
        .offset { IntOffset(offsetPx.roundToInt(), 0) }
        .draggable(
          state = draggableState,
          orientation = Orientation.Horizontal,
          enabled = enabled && (startActions.isNotEmpty() || endActions.isNotEmpty()),
          onDragStopped = { velocity ->
            offsetPx = when {
              startTotalWidthPx > 0f && (offsetPx >= startTotalWidthPx * 0.45f || (offsetPx > 0f && velocity >= SWIPE_SNAP_VELOCITY)) -> {
                startTotalWidthPx
              }

              endTotalWidthPx > 0f && (offsetPx <= -endTotalWidthPx * 0.45f || (offsetPx < 0f && velocity <= -SWIPE_SNAP_VELOCITY)) -> {
                -endTotalWidthPx
              }

              else -> 0f
            }
          },
        ),
    ) {
      content()
    }
  }
}

@Composable
private fun SwipeActionTile(
  action: SwipeAction,
  width: Dp,
  onClick: () -> Unit,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val containerColor = resolveSwipeActionColor(
    kind = action.kind,
    colors = colors,
    hovered = hovered,
    pressed = pressed,
  )

  Column(
    modifier = Modifier
      .width(width)
      .fillMaxHeight()
      .background(containerColor)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = colors.focus,
            focusInsetColor = colors.focusInset,
          )
        } else {
          Modifier
        },
      )
      .semantics { contentDescription = action.contentDescription }
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing02),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(spacing.spacing01, Alignment.CenterVertically),
  ) {
    if (action.icon != null) {
      Icon(
        image = action.icon,
        size = IconSize.Small,
        tint = colors.iconOnColor,
      )
    }
    BasicText(
      text = action.label,
      style = MehTheme.typography.label01.copy(color = colors.textOnColor),
      maxLines = 1,
      overflow = TextOverflow.Ellipsis,
    )
  }
}

private fun resolveSwipeActionColor(
  kind: SwipeActionKind,
  colors: Colors,
  hovered: Boolean,
  pressed: Boolean,
): Color = when (kind) {
  SwipeActionKind.Primary -> when {
    pressed -> colors.buttonPrimaryActive
    hovered -> colors.buttonPrimaryHover
    else -> colors.buttonPrimary
  }

  SwipeActionKind.Secondary -> when {
    pressed -> colors.buttonSecondaryActive
    hovered -> colors.buttonSecondaryHover
    else -> colors.buttonSecondary
  }

  SwipeActionKind.Danger -> when {
    pressed -> colors.buttonDangerActive
    hovered -> colors.buttonDangerHover
    else -> colors.buttonDangerPrimary
  }
}

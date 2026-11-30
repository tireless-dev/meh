// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.IconSize
import dev.tireless.meh.theme.Icons
import dev.tireless.meh.theme.MehTheme
import kotlinx.coroutines.CancellableContinuation
import kotlinx.coroutines.delay
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlin.coroutines.resume

/**
 * Display duration for a [Snackbar] managed by [SnackbarHostState].
 */
enum class SnackbarDuration(
  val durationMillis: kotlin.Long,
) {
  Short(4_000L),
  Long(10_000L),
  Indefinite(kotlin.Long.MAX_VALUE),
}

/**
 * Outcome returned from [SnackbarHostState.showSnackbar].
 */
enum class SnackbarResult {
  Dismissed,
  ActionPerformed,
}

/**
 * Data representing a single queued snackbar message.
 */
@Immutable
interface SnackbarData {
  val message: String
  val actionLabel: String?
  val withDismissAction: Boolean
  val duration: SnackbarDuration

  fun performAction()

  fun dismiss()
}

/**
 * State holder managing queued snackbar messages for [SnackbarHost].
 */
@Stable
class SnackbarHostState {
  private val mutex = Mutex()

  var currentSnackbarData: SnackbarData? by mutableStateOf(null)
    private set

  suspend fun showSnackbar(
    message: String,
    actionLabel: String? = null,
    withDismissAction: Boolean = false,
    duration: SnackbarDuration = if (actionLabel == null) SnackbarDuration.Short else SnackbarDuration.Long,
  ): SnackbarResult = mutex.withLock {
    try {
      suspendCancellableCoroutine { continuation ->
        currentSnackbarData = SnackbarDataImpl(
          message = message,
          actionLabel = actionLabel,
          withDismissAction = withDismissAction,
          duration = duration,
          continuation = continuation,
        )
      }
    } finally {
      currentSnackbarData = null
    }
  }

  private class SnackbarDataImpl(
    override val message: String,
    override val actionLabel: String?,
    override val withDismissAction: Boolean,
    override val duration: SnackbarDuration,
    private val continuation: CancellableContinuation<SnackbarResult>,
  ) : SnackbarData {
    override fun performAction() {
      if (continuation.isActive) {
        continuation.resume(SnackbarResult.ActionPerformed)
      }
    }

    override fun dismiss() {
      if (continuation.isActive) {
        continuation.resume(SnackbarResult.Dismissed)
      }
    }
  }
}

private val SnackbarMaxWidth = 600.dp
private val SnackbarMinHeight = 48.dp
private val SnackbarElevation = 4.dp

/**
 * Host that displays the active [Snackbar] from [hostState] and auto-dismisses it according to
 * [SnackbarData.duration].
 */
@Composable
fun SnackbarHost(
  hostState: SnackbarHostState,
  modifier: Modifier = Modifier,
  snackbar: @Composable (SnackbarData) -> Unit = { data ->
    Snackbar(
      message = data.message,
      actionLabel = data.actionLabel,
      onActionClick = data.actionLabel?.let { { data.performAction() } },
      onDismiss = if (data.withDismissAction) ({ data.dismiss() }) else null,
    )
  },
) {
  val current = hostState.currentSnackbarData
  LaunchedEffect(current) {
    if (current != null && current.duration != SnackbarDuration.Indefinite) {
      delay(current.duration.durationMillis)
      current.dismiss()
    }
  }

  if (current != null) {
    Box(
      modifier = modifier,
      contentAlignment = Alignment.BottomCenter,
    ) {
      snackbar(current)
    }
  }
}

/**
 * Carbon-styled mobile Snackbar using high-contrast inverse tokens (`backgroundInverse`,
 * `textInverse`, `linkInverse`) and sharp `0.dp` geometry.
 */
@Composable
fun Snackbar(
  message: String,
  modifier: Modifier = Modifier,
  actionLabel: String? = null,
  onActionClick: (() -> Unit)? = null,
  onDismiss: (() -> Unit)? = null,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing

  Row(
    modifier = modifier
      .widthIn(max = SnackbarMaxWidth)
      .fillMaxWidth()
      .shadow(
        elevation = SnackbarElevation,
        shape = RectangleShape,
        ambientColor = colors.shadow,
        spotColor = colors.shadow,
      )
      .defaultMinSize(minHeight = SnackbarMinHeight)
      .background(colors.backgroundInverse)
      .semantics { liveRegion = LiveRegionMode.Polite }
      .padding(
        start = spacing.spacing05,
        end = if (onDismiss != null) spacing.spacing02 else spacing.spacing03,
        top = spacing.spacing02,
        bottom = spacing.spacing02,
      ),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(spacing.spacing03),
  ) {
    BasicText(
      text = message,
      style = MehTheme.typography.bodyCompact01.copy(color = colors.textInverse),
      maxLines = 2,
      overflow = TextOverflow.Ellipsis,
      modifier = Modifier
        .weight(1f)
        .padding(vertical = spacing.spacing02),
    )

    if (!actionLabel.isNullOrBlank() && onActionClick != null) {
      SnackbarActionButton(
        label = actionLabel,
        onClick = onActionClick,
      )
    }

    if (onDismiss != null) {
      SnackbarDismissButton(onClick = onDismiss)
    }
  }
}

@Composable
private fun SnackbarActionButton(
  label: String,
  onClick: () -> Unit,
) {
  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val pressed by interactionSource.collectIsPressedAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  val backgroundColor = when {
    pressed -> colors.backgroundInverseHover
    hovered -> colors.backgroundInverseHover
    else -> Color.Transparent
  }
  val textColor = when {
    pressed -> colors.linkInverseActive
    hovered -> colors.linkInverseHover
    else -> colors.linkInverse
  }

  Box(
    modifier = Modifier
      .defaultMinSize(minHeight = 36.dp)
      .background(backgroundColor)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = colors.focusInverse,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .clickable(
        interactionSource = interactionSource,
        indication = null,
        role = Role.Button,
        onClick = onClick,
      )
      .padding(horizontal = spacing.spacing03, vertical = spacing.spacing02),
    contentAlignment = Alignment.Center,
  ) {
    BasicText(
      text = label,
      style = MehTheme.typography.bodyCompact01.copy(
        color = textColor,
        fontWeight = FontWeight.SemiBold,
      ),
      maxLines = 1,
    )
  }
}

@Composable
private fun SnackbarDismissButton(onClick: () -> Unit) {
  val colors = MehTheme.colors
  val interactionSource = remember { MutableInteractionSource() }
  val hovered by interactionSource.collectIsHoveredAsState()
  val focused by interactionSource.collectIsFocusedAsState()

  Box(
    modifier = Modifier
      .size(36.dp)
      .background(if (hovered) colors.backgroundInverseHover else Color.Transparent)
      .then(
        if (focused) {
          Modifier.focusBorder(
            focusColor = colors.focusInverse,
            focusInsetColor = null,
          )
        } else {
          Modifier
        },
      )
      .semantics { contentDescription = "Dismiss snackbar" }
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
      tint = colors.iconInverse,
    )
  }
}

// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.gray100
import dev.tireless.meh.theme.gray30
import dev.tireless.meh.theme.gray80Hover
import dev.tireless.meh.theme.white

/**
 * Carbon-styled mobile Large Top App Bar that smoothly collapses from an expanded `heading04`
 * header (`collapsedFraction = 0f`) into a compact `56.dp` [TopAppBar] (`collapsedFraction = 1f`).
 */
@Composable
fun LargeTopAppBar(
  title: String,
  modifier: Modifier = Modifier,
  subtitle: String? = null,
  collapsedFraction: Float = 0f,
  navigationIcon: ImageVector? = null,
  navigationContentDescription: String? = null,
  onNavigationClick: (() -> Unit)? = null,
  surface: TopAppBarSurface = TopAppBarSurface.Background,
  actions: @Composable TopAppBarScope.() -> Unit = {},
) {
  val fraction = collapsedFraction.coerceIn(0f, 1f)
  val isCollapsed = fraction >= 0.75f

  val colors = MehTheme.colors
  val spacing = MehTheme.spacing
  val typography = MehTheme.typography

  val containerColor = when (surface) {
    TopAppBarSurface.Background -> colors.background
    TopAppBarSurface.Layer -> colors.layer01
    TopAppBarSurface.Inverse -> gray100
  }
  val borderColor = when (surface) {
    TopAppBarSurface.Background -> colors.borderSubtle00
    TopAppBarSurface.Layer -> colors.borderSubtle01
    TopAppBarSurface.Inverse -> gray80Hover
  }
  val titleColor = if (surface == TopAppBarSurface.Inverse) white else colors.textPrimary
  val subtitleColor = if (surface == TopAppBarSurface.Inverse) gray30 else colors.textSecondary

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(containerColor)
      .then(
        if (!isCollapsed) {
          Modifier.drawBehind {
            val stroke = 1.dp.toPx()
            drawLine(
              color = borderColor,
              start = Offset(0f, size.height - stroke / 2f),
              end = Offset(size.width, size.height - stroke / 2f),
              strokeWidth = stroke,
            )
          }
        } else {
          Modifier
        },
      ),
  ) {
    TopAppBar(
      title = if (isCollapsed) title else "",
      subtitle = if (isCollapsed) subtitle else null,
      navigationIcon = navigationIcon,
      navigationContentDescription = navigationContentDescription,
      onNavigationClick = onNavigationClick,
      surface = surface,
      actions = actions,
    )

    if (!isCollapsed) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(
            start = spacing.spacing05,
            end = spacing.spacing05,
            top = spacing.spacing03,
            bottom = spacing.spacing05,
          ),
        verticalArrangement = Arrangement.spacedBy(spacing.spacing01),
      ) {
        BasicText(
          text = title,
          style = typography.heading04.copy(color = titleColor),
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
          modifier = Modifier.semantics { heading() },
        )
        if (!subtitle.isNullOrBlank()) {
          BasicText(
            text = subtitle,
            style = typography.bodyCompact01.copy(color = subtitleColor),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }
      }
    }
  }
}

// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.animation.core.animateFloatAsState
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.ClickableTile
import dev.tireless.meh.component.CodeSnippet
import dev.tireless.meh.component.CodeSnippetVariant
import dev.tireless.meh.component.ContentSwitcher
import dev.tireless.meh.component.Icon
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.component.Text
import dev.tireless.meh.sample.SampleGroup
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.CarbonTheme
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehMotion
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.Tone

@Composable
fun FoundationsContent(
  route: SampleRoute,
  carbonTheme: CarbonTheme,
  tone: Tone,
  onCarbonThemeChange: (CarbonTheme) -> Unit,
  onToneChange: (Tone) -> Unit,
  onNavigate: (SampleRoute) -> Unit,
) {
  when (route) {
    SampleRoute.Overview -> {
      OverviewScreen(
        carbonTheme = carbonTheme,
        tone = tone,
        onCarbonThemeChange = onCarbonThemeChange,
        onToneChange = onToneChange,
        onNavigate = onNavigate,
      )
    }

    SampleRoute.Colors -> {
      ColorsScreen()
    }

    SampleRoute.Typography -> {
      TypographyScreen()
    }

    SampleRoute.Motion -> {
      MotionScreen()
    }

    else -> {}
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OverviewScreen(
  carbonTheme: CarbonTheme,
  tone: Tone,
  onCarbonThemeChange: (CarbonTheme) -> Unit,
  onToneChange: (Tone) -> Unit,
  onNavigate: (SampleRoute) -> Unit,
) {
  ShowcasePage(
    title = "meh & Carbon Icons",
    subtitle = "Compose Multiplatform UI library & standalone Carbon v11 vector icon pack for Android, iOS, Desktop, and Web.",
  ) {
    ShowcaseSection(
      title = "Live Theme & Tone",
      description = "Switch across all four Carbon Design System v11 themes and typography tones.",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing06),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(
            text = "Theme",
            style = MehTheme.typography.label01,
            color = MehTheme.colors.textSecondary,
          )
          ContentSwitcher(
            selectedIndex = CarbonTheme.entries.indexOf(carbonTheme),
            options = listOf("White", "Gray 10", "Gray 90", "Gray 100"),
            onOptionSelect = { onCarbonThemeChange(CarbonTheme.entries[it]) },
            modifier = Modifier.width(360.dp),
          )
        }
        Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(
            text = "Tone",
            style = MehTheme.typography.label01,
            color = MehTheme.colors.textSecondary,
          )
          ContentSwitcher(
            selectedIndex = if (tone == Tone.Expressive) 1 else 0,
            options = listOf("Productive", "Expressive"),
            onOptionSelect = { onToneChange(if (it == 1) Tone.Expressive else Tone.Productive) },
            modifier = Modifier.width(260.dp),
          )
        }
      }
    }

    ShowcaseSection(
      title = "Explore Components & Icons",
      description =
        "Browse all 5 component categories (Carbon v11 core + mobile extensions marked with the mobile icon) " +
          "or search the standalone Carbon icon pack.",
    ) {
      val categoryCount: (SampleGroup) -> String = { group ->
        val routes = SampleRoute.entries.filter { it.group == group }
        "${routes.size} items"
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        QuickLinkCard(
          title = "Actions & Navigation",
          description = "Buttons, menus, tabs, UI shell, plus mobile app bars, nav rail, drawer, scaffolds, FABs, and gestures.",
          badge = categoryCount(SampleGroup.ActionsAndNavigation),
          icon = SampleGroup.ActionsAndNavigation.icon,
          onClick = { onNavigate(SampleRoute.Button) },
        )
        QuickLinkCard(
          title = "Inputs & Controls",
          description = "Text, number, search, checkboxes, sliders, selects, date pickers, plus mobile chips, OTP, and pickers.",
          badge = categoryCount(SampleGroup.InputsAndControls),
          icon = SampleGroup.InputsAndControls.icon,
          onClick = { onNavigate(SampleRoute.TextInput) },
        )
        QuickLinkCard(
          title = "Data Display",
          description = "Data tables, lists, tree views, accordions, tiles, tags, plus mobile cards, metrics, carousels, and timelines.",
          badge = categoryCount(SampleGroup.DataDisplay),
          icon = SampleGroup.DataDisplay.icon,
          onClick = { onNavigate(SampleRoute.DataTable) },
        )
        QuickLinkCard(
          title = "Feedback & Status",
          description = "Notifications, loading, progress bars, plus mobile snackbars, banners, gauges, status, and skeletons.",
          badge = categoryCount(SampleGroup.FeedbackAndStatus),
          icon = SampleGroup.FeedbackAndStatus.icon,
          onClick = { onNavigate(SampleRoute.Notification) },
        )
        QuickLinkCard(
          title = "Overlays",
          description = "Modals, popovers, tooltips, toggletips, plus mobile bottom sheets, action sheets, and coachmarks.",
          badge = categoryCount(SampleGroup.Overlays),
          icon = SampleGroup.Overlays.icon,
          onClick = { onNavigate(SampleRoute.Modal) },
        )
        QuickLinkCard(
          title = "Carbon Icons Browser",
          description = "Search, filter by category, and inspect all 2,372 standalone vector icons in dev.tireless:carbon-icons.",
          badge = "2,372 icons",
          icon = CarbonIcons.Grid,
          onClick = { onNavigate(SampleRoute.CarbonIconsBrowser) },
        )
      }
    }

    ShowcaseSection(
      title = "Quick Start",
      description = "Add meh and carbon-icons to your Compose Multiplatform commonMain dependencies.",
    ) {
      CodeSnippet(
        code =
          """
          commonMain.dependencies {
            implementation("dev.tireless:meh:0.2.0")
            implementation("dev.tireless:carbon-icons:0.1.0")
          }
          """.trimIndent(),
        variant = CodeSnippetVariant.Multiline,
      )
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Button(
          text = "Browse Components",
          icon = CarbonIcons.ArrowRight,
          onClick = { onNavigate(SampleRoute.Button) },
        )
        Button(
          text = "Browse 2,372 Icons",
          kind = ButtonKind.Secondary,
          icon = CarbonIcons.Search,
          onClick = { onNavigate(SampleRoute.CarbonIconsBrowser) },
        )
      }
    }
  }
}

@Composable
private fun QuickLinkCard(
  title: String,
  description: String,
  badge: String,
  icon: androidx.compose.ui.graphics.vector.ImageVector,
  onClick: () -> Unit,
) {
  ClickableTile(
    onClick = onClick,
    modifier = Modifier.width(280.dp),
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Icon(
          image = icon,
          tint = MehTheme.colors.iconPrimary,
          modifier = Modifier.size(24.dp),
        )
        Tag(text = badge, type = TagType.Blue)
      }
      Text(
        text = title,
        style = MehTheme.typography.headingCompact02,
        color = MehTheme.colors.textPrimary,
      )
      Text(
        text = description,
        style = MehTheme.typography.bodyCompact01,
        color = MehTheme.colors.textSecondary,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ColorsScreen() {
  val colors = MehTheme.colors
  ShowcasePage(
    title = SampleRoute.Colors.title,
    subtitle = SampleRoute.Colors.subtitle,
  ) {
    val groups =
      listOf(
        "Background & Layers" to
          listOf(
            "background" to colors.background,
            "backgroundHover" to colors.backgroundHover,
            "backgroundSelected" to colors.backgroundSelected,
            "backgroundInverse" to colors.backgroundInverse,
            "layer01" to colors.layer01,
            "layer02" to colors.layer02,
            "layerHover01" to colors.layerHover01,
            "layerSelected01" to colors.layerSelected01,
          ),
        "Text & Icons" to
          listOf(
            "textPrimary" to colors.textPrimary,
            "textSecondary" to colors.textSecondary,
            "textPlaceholder" to colors.textPlaceholder,
            "textOnColor" to colors.textOnColor,
            "textError" to colors.textError,
            "linkPrimary" to colors.linkPrimary,
            "iconPrimary" to colors.iconPrimary,
            "iconSecondary" to colors.iconSecondary,
          ),
        "Buttons & Borders" to
          listOf(
            "buttonPrimary" to colors.buttonPrimary,
            "buttonSecondary" to colors.buttonSecondary,
            "buttonTertiary" to colors.buttonTertiary,
            "buttonDangerPrimary" to colors.buttonDangerPrimary,
            "borderSubtle01" to colors.borderSubtle01,
            "borderStrong01" to colors.borderStrong01,
            "borderInteractive" to colors.borderInteractive,
            "focus" to colors.focus,
          ),
        "Support & Status" to
          listOf(
            "supportError" to colors.supportError,
            "supportSuccess" to colors.supportSuccess,
            "supportWarning" to colors.supportWarning,
            "supportInfo" to colors.supportInfo,
          ),
      )

    groups.forEach { (groupTitle, tokens) ->
      ShowcaseSection(title = groupTitle) {
        FlowRow(
          horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
          verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        ) {
          tokens.forEach { (name, color) ->
            ColorSwatch(name = name, color = color)
          }
        }
      }
    }
  }
}

@Composable
private fun ColorSwatch(
  name: String,
  color: Color,
) {
  Column(
    modifier =
      Modifier
        .width(156.dp)
        .border(1.dp, MehTheme.colors.borderSubtle01)
        .background(MehTheme.colors.background),
  ) {
    Box(
      modifier =
        Modifier
          .fillMaxWidth()
          .height(48.dp)
          .background(color),
    )
    Column(
      modifier = Modifier.padding(MehTheme.spacing.spacing03),
      verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
      Text(
        text = name,
        style = MehTheme.typography.headingCompact01,
        color = MehTheme.colors.textPrimary,
      )
      Text(
        text = color.toHexString(),
        style = MehTheme.typography.code01,
        color = MehTheme.colors.textSecondary,
      )
    }
  }
}

private fun Color.toHexString(): String {
  val r = (red * 255).toInt().coerceIn(0, 255)
  val g = (green * 255).toInt().coerceIn(0, 255)
  val b = (blue * 255).toInt().coerceIn(0, 255)
  val a = (alpha * 255).toInt().coerceIn(0, 255)

  fun Int.hex2(): String = toString(16).uppercase().padStart(2, '0')
  return if (a == 255) "#${r.hex2()}${g.hex2()}${b.hex2()}" else "#${a.hex2()}${r.hex2()}${g.hex2()}${b.hex2()}"
}

@Composable
private fun TypographyScreen() {
  ShowcasePage(
    title = SampleRoute.Typography.title,
    subtitle = SampleRoute.Typography.subtitle,
  ) {
    val styles =
      listOf(
        Triple("heading04", "28sp / 36sp · Regular", MehTheme.typography.heading04),
        Triple("heading03", "20sp / 28sp · Regular", MehTheme.typography.heading03),
        Triple("heading02", "16sp / 24sp · Regular", MehTheme.typography.heading02),
        Triple("heading01", "14sp / 20sp · Regular", MehTheme.typography.heading01),
        Triple("headingCompact02", "16sp / 22sp · SemiBold", MehTheme.typography.headingCompact02),
        Triple("headingCompact01", "14sp / 18sp · SemiBold", MehTheme.typography.headingCompact01),
        Triple("bodyCompact02", "16sp / 22sp · Regular", MehTheme.typography.bodyCompact02),
        Triple("body01", "14sp / 20sp · Regular", MehTheme.typography.body01),
        Triple("bodyCompact01", "14sp / 18sp · Regular", MehTheme.typography.bodyCompact01),
        Triple("label02", "14sp / 18sp · Regular", MehTheme.typography.label02),
        Triple("label01", "12sp / 16sp · Regular", MehTheme.typography.label01),
        Triple("code02", "14sp / 20sp · Monospace", MehTheme.typography.code02),
        Triple("code01", "12sp / 16sp · Monospace", MehTheme.typography.code01),
      )

    ShowcaseSection(title = "Type Scale") {
      styles.forEach { (name, spec, style) ->
        Column(
          modifier =
            Modifier
              .fillMaxWidth()
              .border(1.dp, MehTheme.colors.borderSubtle01)
              .padding(MehTheme.spacing.spacing04),
          verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(text = name, style = MehTheme.typography.code01, color = MehTheme.colors.linkPrimary)
            Text(text = spec, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
          }
          Text(
            text = "Carbon Design System for Compose Multiplatform",
            style = style,
            color = MehTheme.colors.textPrimary,
          )
        }
      }
    }
  }
}

@Composable
private fun MotionScreen() {
  var expanded by remember { mutableStateOf(false) }

  val durations =
    listOf(
      Triple("Fast01", "70ms — Button state, toggle", MehMotion.Fast01),
      Triple("Fast02", "110ms — Hover, focus, fade", MehMotion.Fast02),
      Triple("Moderate01", "150ms — Small expansions, short moves", MehMotion.Moderate01),
      Triple("Moderate02", "240ms — Sheets, snackbars, system communication", MehMotion.Moderate02),
      Triple("Slow01", "400ms — Drawers, large expansions", MehMotion.Slow01),
      Triple("Slow02", "700ms — Background dimming, full-screen transitions", MehMotion.Slow02),
    )

  ShowcasePage(
    title = SampleRoute.Motion.title,
    subtitle = SampleRoute.Motion.subtitle,
  ) {
    ShowcaseSection(
      title = "Duration Scale",
      description = "Tap Animate to compare all six Carbon v11 duration tokens using the active theme tone (${MehTheme.tone.name}).",
    ) {
      Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        Button(
          text = if (expanded) "Reset" else "Animate",
          size = ControlSize.Small,
          onClick = { expanded = !expanded },
        )
      }

      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        durations.forEach { (name, description, durationMs) ->
          val progress by animateFloatAsState(
            targetValue = if (expanded) 1f else 0.12f,
            animationSpec = MehTheme.motion.standardTween(durationMillis = durationMs, tone = MehTheme.tone),
            label = "motion-$name",
          )
          Column(
            modifier =
              Modifier
                .fillMaxWidth()
                .border(1.dp, MehTheme.colors.borderSubtle01)
                .background(MehTheme.colors.layer01)
                .padding(MehTheme.spacing.spacing04),
            verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(text = name, style = MehTheme.typography.code01, color = MehTheme.colors.linkPrimary)
              Text(text = description, style = MehTheme.typography.label01, color = MehTheme.colors.textSecondary)
            }
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(8.dp)
                  .background(MehTheme.colors.layerAccent01),
            ) {
              Box(
                modifier =
                  Modifier
                    .fillMaxWidth(progress)
                    .height(8.dp)
                    .background(MehTheme.colors.interactive),
              )
            }
          }
        }
      }
    }

    ShowcaseSection(
      title = "Productive vs. Expressive Easing",
      description = "Side-by-side comparison of Carbon Productive and Expressive curves at Slow01 (400ms).",
    ) {
      val curves =
        listOf(
          Triple("Productive Standard", "cubic-bezier(0.2, 0, 0.38, 0.9)", Tone.Productive to "standard"),
          Triple("Expressive Standard", "cubic-bezier(0.4, 0.14, 0.3, 1)", Tone.Expressive to "standard"),
          Triple("Productive Entrance", "cubic-bezier(0, 0, 0.38, 0.9)", Tone.Productive to "entrance"),
          Triple("Expressive Entrance", "cubic-bezier(0, 0, 0.3, 1)", Tone.Expressive to "entrance"),
          Triple("Productive Exit", "cubic-bezier(0.2, 0, 1, 0.9)", Tone.Productive to "exit"),
          Triple("Expressive Exit", "cubic-bezier(0.4, 0.14, 1, 1)", Tone.Expressive to "exit"),
        )

      Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03)) {
        curves.forEach { (name, bezier, specKey) ->
          val (curveTone, kind) = specKey
          val animSpec =
            when (kind) {
              "entrance" -> MehMotion.entranceTween<Float>(durationMillis = MehMotion.Slow01, tone = curveTone)
              "exit" -> MehMotion.exitTween<Float>(durationMillis = MehMotion.Slow01, tone = curveTone)
              else -> MehMotion.standardTween<Float>(durationMillis = MehMotion.Slow01, tone = curveTone)
            }
          val progress by animateFloatAsState(
            targetValue = if (expanded) 1f else 0.12f,
            animationSpec = animSpec,
            label = "curve-$name",
          )
          Column(
            modifier =
              Modifier
                .fillMaxWidth()
                .border(1.dp, MehTheme.colors.borderSubtle01)
                .background(MehTheme.colors.layer01)
                .padding(MehTheme.spacing.spacing04),
            verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
          ) {
            Row(
              modifier = Modifier.fillMaxWidth(),
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Text(text = name, style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
              Text(text = bezier, style = MehTheme.typography.code01, color = MehTheme.colors.textSecondary)
            }
            Box(
              modifier =
                Modifier
                  .fillMaxWidth()
                  .height(8.dp)
                  .background(MehTheme.colors.layerAccent01),
            ) {
              Box(
                modifier =
                  Modifier
                    .fillMaxWidth(progress)
                    .height(8.dp)
                    .background(
                      if (curveTone == Tone.Expressive) MehTheme.colors.supportInfo else MehTheme.colors.interactive,
                    ),
              )
            }
          }
        }
      }
    }
  }
}

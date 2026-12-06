// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Accordion
import dev.tireless.meh.component.AiLabel
import dev.tireless.meh.component.AiLabelKind
import dev.tireless.meh.component.AiLabelSize
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.ClickableTile
import dev.tireless.meh.component.CodeSnippet
import dev.tireless.meh.component.CodeSnippetVariant
import dev.tireless.meh.component.ContainedList
import dev.tireless.meh.component.ContainedListKind
import dev.tireless.meh.component.DataTable
import dev.tireless.meh.component.DataTableSortDirection
import dev.tireless.meh.component.DismissibleTag
import dev.tireless.meh.component.ExpandableTile
import dev.tireless.meh.component.OperationalTag
import dev.tireless.meh.component.OrderedList
import dev.tireless.meh.component.RadioTile
import dev.tireless.meh.component.SelectableTag
import dev.tireless.meh.component.SelectableTile
import dev.tireless.meh.component.StructuredList
import dev.tireless.meh.component.Tag
import dev.tireless.meh.component.TagType
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.Tile
import dev.tireless.meh.component.TreeNode
import dev.tireless.meh.component.TreeView
import dev.tireless.meh.component.UnorderedList
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme

@Composable
fun DataDisplayContent(route: SampleRoute) {
  when (route) {
    SampleRoute.DataTable -> DataTableShowcase()
    SampleRoute.List -> ListShowcase()
    SampleRoute.ContainedList -> ContainedListShowcase()
    SampleRoute.StructuredList -> StructuredListShowcase()
    SampleRoute.TreeView -> TreeViewShowcase()
    SampleRoute.Accordion -> AccordionShowcase()
    SampleRoute.Tile -> TileShowcase()
    SampleRoute.Tag -> TagShowcase()
    SampleRoute.CodeSnippet -> CodeSnippetShowcase()
    SampleRoute.AiLabel -> AiLabelShowcase()
    else -> Unit
  }
}

@Composable
private fun DataTableShowcase() {
  val baseRows =
    remember {
      listOf(
        listOf("api-gateway", "HTTPS", "443", "Active"),
        listOf("auth-service", "gRPC", "8443", "Active"),
        listOf("billing-worker", "TCP", "9090", "Degraded"),
        listOf("search-indexer", "HTTPS", "9200", "Active"),
        listOf("telemetry-sink", "UDP", "5140", "Stopped"),
      )
    }
  var sortColumn by remember { mutableStateOf<Int?>(null) }
  var sortDirection by remember { mutableStateOf(DataTableSortDirection.None) }
  var selectedRows by remember { mutableStateOf(setOf(0)) }

  val sortedRows =
    remember(baseRows, sortColumn, sortDirection) {
      val col = sortColumn
      when {
        col == null || sortDirection == DataTableSortDirection.None -> baseRows
        sortDirection == DataTableSortDirection.Ascending -> baseRows.sortedBy { it[col] }
        else -> baseRows.sortedByDescending { it[col] }
      }
    }

  ShowcasePage(
    title = SampleRoute.DataTable.title,
    subtitle = SampleRoute.DataTable.subtitle,
  ) {
    ShowcaseSection(title = "Sortable & Selectable Data Table") {
      DataTable(
        title = "Cluster services",
        description = "Click column headers to sort or select rows to trigger batch actions.",
        headers = listOf("Service", "Protocol", "Port", "Status"),
        rows = sortedRows,
        useZebraStyles = true,
        sortColumnIndex = sortColumn,
        sortDirection = sortDirection,
        onSort = { col ->
          if (sortColumn != col) {
            sortColumn = col
            sortDirection = DataTableSortDirection.Ascending
          } else {
            sortDirection =
              when (sortDirection) {
                DataTableSortDirection.None -> DataTableSortDirection.Ascending
                DataTableSortDirection.Ascending -> DataTableSortDirection.Descending
                DataTableSortDirection.Descending -> DataTableSortDirection.None
              }
            if (sortDirection == DataTableSortDirection.None) sortColumn = null
          }
        },
        selectedRows = selectedRows,
        onRowSelectionChange = { selectedRows = it },
        batchActions = {
          Button(
            text = "Restart (${selectedRows.size})",
            size = ControlSize.Small,
            onClick = { selectedRows = emptySet() },
          )
        },
      )
    }
  }
}

@Composable
private fun ListShowcase() {
  ShowcasePage(
    title = SampleRoute.List.title,
    subtitle = SampleRoute.List.subtitle,
  ) {
    ShowcaseSection(title = "Unordered & Ordered Lists") {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing07),
      ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(text = "Unordered", style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
          UnorderedList(items = listOf("Android (AAR)", "Desktop (JVM)", "iOS (arm64 + simulator)"))
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
          Text(text = "Ordered", style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
          OrderedList(items = listOf("Add dependency", "Wrap in MehTheme", "Compose your UI"))
        }
      }
    }
  }
}

@Composable
private fun ContainedListShowcase() {
  var clickedItem by remember { mutableStateOf("Click a contained list item") }

  ShowcasePage(
    title = SampleRoute.ContainedList.title,
    subtitle = SampleRoute.ContainedList.subtitle,
  ) {
    ShowcaseSection(
      title = "Contained List",
      description = clickedItem,
    ) {
      ContainedList(
        title = "Recent deployments",
        items = listOf("v0.2.0-rc1 · Production", "v0.1.9 · Staging", "v0.1.8 · Production"),
        kind = ContainedListKind.OnPage,
        onItemClick = { idx -> clickedItem = "Clicked contained list item #$idx" },
      )
    }
  }
}

@Composable
private fun StructuredListShowcase() {
  var selectedRow by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.StructuredList.title,
    subtitle = SampleRoute.StructuredList.subtitle,
  ) {
    ShowcaseSection(title = "Structured List") {
      StructuredList(
        headers = listOf("Module", "Coordinates", "Description"),
        rows =
          listOf(
            listOf(":meh", "dev.tireless:meh", "Carbon Design System v11 UI components"),
            listOf(":carbon-icons", "dev.tireless:carbon-icons", "2,372 standalone Carbon vector icons"),
            listOf(":sample", "sample app", "Interactive multiplatform showcase"),
          ),
        selectedIndex = selectedRow,
        onRowSelect = { selectedRow = it },
      )
    }
  }
}

@Composable
private fun TreeViewShowcase() {
  var selectedNodeId by remember { mutableStateOf<String?>("buttons") }
  val treeNodes =
    remember {
      listOf(
        TreeNode(
          id = "meh",
          label = "meh",
          icon = CarbonIcons.Folder,
          initiallyExpanded = true,
          children =
            listOf(
              TreeNode(
                id = "component",
                label = "component",
                icon = CarbonIcons.Folder,
                initiallyExpanded = true,
                children =
                  listOf(
                    TreeNode(id = "buttons", label = "Button.kt", icon = CarbonIcons.Document),
                    TreeNode(id = "datatable", label = "DataTable.kt", icon = CarbonIcons.Document),
                    TreeNode(id = "uishell", label = "UiShell.kt", icon = CarbonIcons.Document),
                  ),
              ),
              TreeNode(
                id = "theme",
                label = "theme",
                icon = CarbonIcons.Folder,
                children =
                  listOf(
                    TreeNode(id = "color", label = "Color.kt", icon = CarbonIcons.Document),
                    TreeNode(id = "typography", label = "Typography.kt", icon = CarbonIcons.Document),
                  ),
              ),
            ),
        ),
        TreeNode(
          id = "icons",
          label = "carbon-icons",
          icon = CarbonIcons.Folder,
          children =
            listOf(
              TreeNode(id = "carbonicons", label = "CarbonIcons.kt", icon = CarbonIcons.Document),
              TreeNode(id = "catalog", label = "IconCatalog.kt", icon = CarbonIcons.Document),
            ),
        ),
      )
    }

  ShowcasePage(
    title = SampleRoute.TreeView.title,
    subtitle = SampleRoute.TreeView.subtitle,
  ) {
    ShowcaseSection(
      title = "Tree View",
      description = "Selected node: ${selectedNodeId ?: "None"}",
    ) {
      TreeView(
        nodes = treeNodes,
        label = "Repository explorer",
        selectedId = selectedNodeId,
        onSelect = { selectedNodeId = it.id },
        modifier = Modifier.width(340.dp),
      )
    }
  }
}

@Composable
private fun AccordionShowcase() {
  ShowcasePage(
    title = SampleRoute.Accordion.title,
    subtitle = SampleRoute.Accordion.subtitle,
  ) {
    ShowcaseSection(title = "Accordion") {
      Accordion {
        item(title = "What is meh?", initiallyExpanded = true) {
          Text(
            text =
              "meh is a Compose Multiplatform UI library implementing IBM Carbon Design System v11 " +
                "using Compose Foundation primitives.",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textSecondary,
          )
        }
        item(title = "Which platforms are supported?") {
          Text(
            text = "Android (minSdk 24), iOS (arm64 & simulator), and Desktop (JVM 17).",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textSecondary,
          )
        }
        item(title = "Can I use carbon-icons standalone?") {
          Text(
            text = "Yes! dev.tireless:carbon-icons has zero dependency on meh and works in any Compose project.",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textSecondary,
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TileShowcase() {
  var tileClicks by remember { mutableIntStateOf(0) }
  var tileSelected by remember { mutableStateOf(true) }
  var radioTileIdx by remember { mutableIntStateOf(0) }

  ShowcasePage(
    title = SampleRoute.Tile.title,
    subtitle = SampleRoute.Tile.subtitle,
  ) {
    ShowcaseSection(
      title = "Tiles",
      description = "Clickable tile clicked $tileClicks times",
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        Tile(modifier = Modifier.width(220.dp)) {
          Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
            Text(text = "Base Tile", style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
            Text(
              text = "Read-only container for grouped content.",
              style = MehTheme.typography.bodyCompact01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
        ClickableTile(onClick = { tileClicks++ }, modifier = Modifier.width(220.dp)) {
          Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
            Text(text = "Clickable Tile", style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
            Text(
              text = "Navigates or triggers an action.",
              style = MehTheme.typography.bodyCompact01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
        SelectableTile(
          selected = tileSelected,
          onSelectedChange = { tileSelected = it },
          modifier = Modifier.width(220.dp),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02)) {
            Text(text = "Selectable Tile", style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
            Text(
              text = if (tileSelected) "Selected" else "Click to select",
              style = MehTheme.typography.bodyCompact01,
              color = MehTheme.colors.textSecondary,
            )
          }
        }
      }

      Row(horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04)) {
        listOf("Standard", "High-Availability").forEachIndexed { idx, label ->
          RadioTile(
            selected = radioTileIdx == idx,
            onClick = { radioTileIdx = idx },
            modifier = Modifier.width(200.dp),
          ) {
            Text(text = label, style = MehTheme.typography.headingCompact01, color = MehTheme.colors.textPrimary)
          }
        }
      }

      ExpandableTile(
        aboveTheFoldContent = {
          Text(
            text = "Expandable Tile — click chevron for details",
            style = MehTheme.typography.headingCompact01,
            color = MehTheme.colors.textPrimary,
          )
        },
        belowTheFoldContent = {
          Text(
            text = "Additional details revealed below the fold using Carbon's ExpandableTile.",
            style = MehTheme.typography.body01,
            color = MehTheme.colors.textSecondary,
          )
        },
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TagShowcase() {
  val dismissibleTags = remember { mutableStateListOf("Android", "iOS", "Desktop", "Carbon v11") }
  var selectableA by remember { mutableStateOf(true) }
  var selectableB by remember { mutableStateOf(false) }
  var opTagMessage by remember { mutableStateOf("Click an operational tag") }

  ShowcasePage(
    title = SampleRoute.Tag.title,
    subtitle = SampleRoute.Tag.subtitle,
  ) {
    ShowcaseSection(
      title = "Tags",
      description = opTagMessage,
    ) {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        Tag(text = "Gray", type = TagType.Gray)
        Tag(text = "Blue", type = TagType.Blue)
        Tag(text = "Cyan", type = TagType.Cyan)
        Tag(text = "Teal", type = TagType.Teal)
        Tag(text = "Green", type = TagType.Green)
        Tag(text = "Purple", type = TagType.Purple)
        Tag(text = "Magenta", type = TagType.Magenta)
        Tag(text = "Red", type = TagType.Red)
        Tag(text = "High Contrast", type = TagType.HighContrast)
        Tag(text = "Outline", type = TagType.Outline)
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        dismissibleTags.forEach { tag ->
          DismissibleTag(
            text = tag,
            type = TagType.Blue,
            onClose = { dismissibleTags.remove(tag) },
          )
        }
        if (dismissibleTags.isEmpty()) {
          Button(
            text = "Restore tags",
            size = ControlSize.Small,
            kind = ButtonKind.Ghost,
            onClick = { dismissibleTags.addAll(listOf("Android", "iOS", "Desktop", "Carbon v11")) },
          )
        }
      }

      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
      ) {
        SelectableTag(text = "Filter: Active", selected = selectableA, onSelectedChange = { selectableA = it })
        SelectableTag(text = "Filter: Beta", selected = selectableB, onSelectedChange = { selectableB = it })
        OperationalTag(
          text = "Inspect cluster",
          type = TagType.Purple,
          icon = CarbonIcons.Cube,
          onClick = { opTagMessage = "Operational tag clicked!" },
        )
      }
    }
  }
}

@Composable
private fun CodeSnippetShowcase() {
  var copiedStatus by remember { mutableStateOf("Click a copy button to test callback") }

  ShowcasePage(
    title = SampleRoute.CodeSnippet.title,
    subtitle = SampleRoute.CodeSnippet.subtitle,
  ) {
    ShowcaseSection(
      title = "Code Snippet",
      description = copiedStatus,
    ) {
      CodeSnippet(
        code = "./gradlew :sample:shared:run",
        variant = CodeSnippetVariant.Single,
        onCopyClick = { copiedStatus = "Copied single-line snippet!" },
      )
      CodeSnippet(
        code =
          """
          @Composable
          fun Greeting() {
            MehTheme {
              Button(
                text = "Hello Carbon",
                icon = CarbonIcons.ArrowRight,
                onClick = {},
              )
            }
          }
          """.trimIndent(),
        variant = CodeSnippetVariant.Multiline,
        onCopyClick = { copiedStatus = "Copied multi-line snippet!" },
      )
      CodeSnippet(
        code = "MehTheme.colors.interactive",
        variant = CodeSnippetVariant.Inline,
        onCopyClick = { copiedStatus = "Copied inline snippet!" },
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AiLabelShowcase() {
  ShowcasePage(
    title = SampleRoute.AiLabel.title,
    subtitle = SampleRoute.AiLabel.subtitle,
  ) {
    ShowcaseSection(title = "AI Label") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing05),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing03),
        itemVerticalAlignment = Alignment.CenterVertically,
      ) {
        AiLabel(
          size = AiLabelSize.Small,
          calloutContent = {
            Text(
              text = "AI Explained",
              style = MehTheme.typography.headingCompact01,
              color = MehTheme.colors.textPrimary,
            )
            Text(
              text = "This recommendation was generated using a language model with 94% confidence.",
              style = MehTheme.typography.bodyCompact01,
              color = MehTheme.colors.textSecondary,
            )
          },
        )
        AiLabel(
          kind = AiLabelKind.Inline,
          textLabel = "with explanation",
          calloutContent = {
            Text(
              text = "Inline AI Label",
              style = MehTheme.typography.headingCompact01,
              color = MehTheme.colors.textPrimary,
            )
            Text(
              text = "Click the AI badge to inspect model provenance and confidence.",
              style = MehTheme.typography.bodyCompact01,
              color = MehTheme.colors.textSecondary,
            )
          },
        )
      }
    }
  }
}

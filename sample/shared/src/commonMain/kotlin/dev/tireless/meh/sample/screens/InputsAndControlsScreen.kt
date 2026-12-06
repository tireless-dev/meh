// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.component.Checkbox
import dev.tireless.meh.component.CheckboxGroup
import dev.tireless.meh.component.ComboBox
import dev.tireless.meh.component.DatePicker
import dev.tireless.meh.component.DatePickerCalendar
import dev.tireless.meh.component.DateRangePicker
import dev.tireless.meh.component.Dropdown
import dev.tireless.meh.component.ExpandableSearch
import dev.tireless.meh.component.FileUploader
import dev.tireless.meh.component.FileUploaderDropContainer
import dev.tireless.meh.component.FileUploaderItem
import dev.tireless.meh.component.Form
import dev.tireless.meh.component.FormButtonGroup
import dev.tireless.meh.component.FormGroup
import dev.tireless.meh.component.FormItem
import dev.tireless.meh.component.GroupLayout
import dev.tireless.meh.component.LoadingStatus
import dev.tireless.meh.component.Multiselect
import dev.tireless.meh.component.NumberInput
import dev.tireless.meh.component.PasswordInput
import dev.tireless.meh.component.RadioButton
import dev.tireless.meh.component.RadioButtonGroup
import dev.tireless.meh.component.RangeSlider
import dev.tireless.meh.component.Search
import dev.tireless.meh.component.Select
import dev.tireless.meh.component.Slider
import dev.tireless.meh.component.Text
import dev.tireless.meh.component.TextArea
import dev.tireless.meh.component.TextInput
import dev.tireless.meh.component.TimePicker
import dev.tireless.meh.component.Toggle
import dev.tireless.meh.sample.SampleRoute
import dev.tireless.meh.sample.ShowcasePage
import dev.tireless.meh.sample.ShowcaseSection
import dev.tireless.meh.theme.ControlSize
import dev.tireless.meh.theme.MehTheme
import dev.tireless.meh.theme.ToggleSize

@Composable
fun InputsAndControlsContent(route: SampleRoute) {
  when (route) {
    SampleRoute.TextInput -> TextInputsShowcase()
    SampleRoute.NumberInput -> NumberInputShowcase()
    SampleRoute.Search -> SearchShowcase()
    SampleRoute.Checkbox -> CheckboxShowcase()
    SampleRoute.RadioButton -> RadioButtonShowcase()
    SampleRoute.Toggle -> ToggleShowcase()
    SampleRoute.Slider -> SlidersShowcase()
    SampleRoute.Select -> SelectShowcase()
    SampleRoute.Dropdown -> DropdownShowcase()
    SampleRoute.ComboBox -> ComboBoxShowcase()
    SampleRoute.Multiselect -> MultiselectShowcase()
    SampleRoute.DatePicker -> DatePickerShowcase()
    SampleRoute.FileUploader -> FileUploaderShowcase()
    SampleRoute.Form -> FormsShowcase()
    else -> Unit
  }
}

@Composable
private fun TextInputsShowcase() {
  var name by remember { mutableStateOf("Ada Lovelace") }
  var email by remember { mutableStateOf("invalid-email") }
  var password by remember { mutableStateOf("s3cr3t-pass") }
  var notes by remember { mutableStateOf("Built with Compose Multiplatform and Carbon tokens.") }

  ShowcasePage(
    title = SampleRoute.TextInput.title,
    subtitle = SampleRoute.TextInput.subtitle,
  ) {
    ShowcaseSection(title = "Text Input States") {
      TextInput(
        value = name,
        onValueChange = { name = it },
        label = "Full name",
        placeholder = "Enter your name",
        helper = "Shown on your profile and commits",
        maxCount = 40,
      )
      TextInput(
        value = email,
        onValueChange = { email = it },
        label = "Email address",
        error = if (!email.contains("@")) "Enter a valid email address" else null,
      )
      TextInput(
        value = "Read-only value",
        onValueChange = {},
        label = "Workspace ID",
        readOnly = true,
        warning = "Workspace ID cannot be changed after creation",
      )
    }

    ShowcaseSection(title = "Password Input") {
      PasswordInput(
        value = password,
        onValueChange = { password = it },
        label = "API Secret",
        helper = "Click the eye icon to toggle visibility",
      )
    }

    ShowcaseSection(title = "Text Area") {
      TextArea(
        value = notes,
        onValueChange = { notes = it },
        label = "Release notes",
        placeholder = "Describe what changed...",
        helper = "Supports multi-line input with character count",
        maxCount = 240,
      )
    }
  }
}

@Composable
private fun NumberInputShowcase() {
  var replicas by remember { mutableDoubleStateOf(3.0) }
  var budget by remember { mutableDoubleStateOf(150.0) }

  ShowcasePage(
    title = SampleRoute.NumberInput.title,
    subtitle = SampleRoute.NumberInput.subtitle,
  ) {
    ShowcaseSection(title = "Number Input") {
      NumberInput(
        value = replicas,
        onValueChange = { replicas = it },
        label = "Replica count",
        helper = "Between 1 and 16 instances",
        min = 1.0,
        max = 16.0,
        step = 1.0,
        modifier = Modifier.width(260.dp),
      )
      NumberInput(
        value = budget,
        onValueChange = { budget = it },
        label = "Monthly limit (USD)",
        step = 25.0,
        min = 0.0,
        size = ControlSize.Large,
        modifier = Modifier.width(260.dp),
      )
    }
  }
}

@Composable
private fun SearchShowcase() {
  var query by remember { mutableStateOf("") }
  var expandableQuery by remember { mutableStateOf("") }
  var searchExpanded by remember { mutableStateOf(false) }

  ShowcasePage(
    title = SampleRoute.Search.title,
    subtitle = SampleRoute.Search.subtitle,
  ) {
    ShowcaseSection(title = "Search & Expandable Search") {
      Search(
        value = query,
        onValueChange = { query = it },
        onClear = { query = "" },
        placeholder = "Search components, tokens, or docs...",
      )
      ExpandableSearch(
        value = expandableQuery,
        onValueChange = { expandableQuery = it },
        onClear = { expandableQuery = "" },
        expanded = searchExpanded,
        onExpandedChange = { searchExpanded = it },
        placeholder = "Click icon to expand...",
      )
    }
  }
}

@Composable
private fun CheckboxShowcase() {
  var checkA by remember { mutableStateOf(true) }
  var checkB by remember { mutableStateOf(false) }
  var checkC by remember { mutableStateOf(true) }

  ShowcasePage(
    title = SampleRoute.Checkbox.title,
    subtitle = SampleRoute.Checkbox.subtitle,
  ) {
    ShowcaseSection(title = "Checkbox & Checkbox Group") {
      CheckboxGroup(
        label = "Build targets",
        helper = "Select which platforms to package",
      ) {
        Checkbox(checked = checkA, label = "Android (AAR)", onCheckedChange = { checkA = it })
        Checkbox(checked = checkB, label = "iOS (XCFramework)", onCheckedChange = { checkB = it })
        Checkbox(
          checked = checkC,
          indeterminate = checkA != checkB,
          label = "Desktop (JVM)",
          onCheckedChange = { checkC = it },
        )
      }
    }
  }
}

@Composable
private fun RadioButtonShowcase() {
  var selectedPlan by remember { mutableStateOf("Pro") }

  ShowcasePage(
    title = SampleRoute.RadioButton.title,
    subtitle = SampleRoute.RadioButton.subtitle,
  ) {
    ShowcaseSection(title = "Radio Button Group") {
      RadioButtonGroup(
        label = "Billing tier",
        helper = "Selected: $selectedPlan",
        layout = GroupLayout.Horizontal,
      ) {
        listOf("Free", "Pro", "Enterprise").forEach { plan ->
          RadioButton(
            selected = selectedPlan == plan,
            label = plan,
            onClick = { selectedPlan = plan },
          )
        }
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ToggleShowcase() {
  var notificationsOn by remember { mutableStateOf(true) }
  var compactMode by remember { mutableStateOf(false) }

  ShowcasePage(
    title = SampleRoute.Toggle.title,
    subtitle = SampleRoute.Toggle.subtitle,
  ) {
    ShowcaseSection(title = "Toggle") {
      FlowRow(
        horizontalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing07),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing04),
      ) {
        Toggle(
          toggled = notificationsOn,
          onToggledChange = { notificationsOn = it },
          label = "Push notifications",
          size = ToggleSize.Default,
        )
        Toggle(
          toggled = compactMode,
          onToggledChange = { compactMode = it },
          label = "Compact density",
          size = ToggleSize.Small,
        )
        Toggle(
          toggled = true,
          onToggledChange = {},
          label = "Disabled toggle",
          enabled = false,
        )
      }
    }
  }
}

@Composable
private fun SlidersShowcase() {
  var volume by remember { mutableFloatStateOf(42f) }
  var range by remember { mutableStateOf(20f..75f) }

  ShowcasePage(
    title = SampleRoute.Slider.title,
    subtitle = SampleRoute.Slider.subtitle,
  ) {
    ShowcaseSection(title = "Single Value Slider") {
      Slider(
        value = volume,
        onValueChange = { volume = it },
        label = "Concurrency limit",
        helper = "Current value: ${volume.toInt()}",
        min = 0f,
        max = 100f,
        step = 1f,
      )
    }

    ShowcaseSection(title = "Range Slider") {
      RangeSlider(
        value = range,
        onValueChange = { range = it },
        label = "Latency window (ms)",
        helper = "Selected range: ${range.start.toInt()} – ${range.endInclusive.toInt()} ms",
        min = 0f,
        max = 100f,
        step = 5f,
      )
    }
  }
}

@Composable
private fun SelectShowcase() {
  val regions = listOf("us-east-1", "us-west-2", "eu-central-1", "ap-northeast-1")
  var selectExpanded by remember { mutableStateOf(false) }
  var selectedRegion by remember { mutableStateOf(regions.first()) }

  ShowcasePage(
    title = SampleRoute.Select.title,
    subtitle = SampleRoute.Select.subtitle,
  ) {
    ShowcaseSection(title = "Select") {
      Select(
        selectedOption = selectedRegion,
        expanded = selectExpanded,
        onExpandedChange = { selectExpanded = it },
        options = regions,
        onOptionSelect = {
          selectedRegion = it
          selectExpanded = false
        },
        label = "Deployment region",
        helper = "Primary compute region",
      )
    }
  }
}

@Composable
private fun DropdownShowcase() {
  val frameworks = listOf("Compose Multiplatform", "Android Jetpack", "Desktop JVM", "iOS UIKit", "SwiftUI")
  var dropdownValue by remember { mutableStateOf<String?>(frameworks.first()) }

  ShowcasePage(
    title = SampleRoute.Dropdown.title,
    subtitle = SampleRoute.Dropdown.subtitle,
  ) {
    ShowcaseSection(title = "Dropdown") {
      Dropdown(
        selectedOption = dropdownValue,
        options = frameworks,
        onOptionSelect = { dropdownValue = it },
        label = "Target framework",
        placeholder = "Choose a framework",
      )
    }
  }
}

@Composable
private fun ComboBoxShowcase() {
  val frameworks = listOf("Compose Multiplatform", "Android Jetpack", "Desktop JVM", "iOS UIKit", "SwiftUI")
  var comboQuery by remember { mutableStateOf("") }

  ShowcasePage(
    title = SampleRoute.ComboBox.title,
    subtitle = SampleRoute.ComboBox.subtitle,
  ) {
    ShowcaseSection(title = "ComboBox (Filterable)") {
      ComboBox(
        value = comboQuery,
        onValueChange = { comboQuery = it },
        options = frameworks,
        onOptionSelect = { comboQuery = it },
        label = "Searchable combo box",
        placeholder = "Type to filter...",
      )
    }
  }
}

@Composable
private fun MultiselectShowcase() {
  val frameworks = listOf("Compose Multiplatform", "Android Jetpack", "Desktop JVM", "iOS UIKit", "SwiftUI")
  var multiExpanded by remember { mutableStateOf(false) }
  var multiSelected by remember { mutableStateOf(listOf("Android Jetpack", "Desktop JVM")) }

  ShowcasePage(
    title = SampleRoute.Multiselect.title,
    subtitle = SampleRoute.Multiselect.subtitle,
  ) {
    ShowcaseSection(title = "Multiselect") {
      Multiselect(
        selectedOptions = multiSelected,
        onClick = { multiExpanded = !multiExpanded },
        options = frameworks,
        onSelectionChange = { multiSelected = it },
        expanded = multiExpanded,
        onExpandedChange = { multiExpanded = it },
        label = "Supported targets",
        helper = "Selected: ${multiSelected.joinToString().ifEmpty { "None" }}",
      )
    }
  }
}

@Composable
private fun DatePickerShowcase() {
  var date by remember { mutableStateOf("11/29/2026") }
  var startDate by remember { mutableStateOf("11/01/2026") }
  var endDate by remember { mutableStateOf("11/29/2026") }
  var selectedDay by remember { mutableIntStateOf(15) }
  var time by remember { mutableStateOf("09:30") }
  var period by remember { mutableStateOf("AM") }

  ShowcasePage(
    title = SampleRoute.DatePicker.title,
    subtitle = SampleRoute.DatePicker.subtitle,
  ) {
    ShowcaseSection(title = "Date Picker, Range Picker & Time Picker") {
      DatePicker(
        value = date,
        onValueChange = { date = it },
        label = "Release date",
        helper = "Format: mm/dd/yyyy",
        modifier = Modifier.width(280.dp),
      )
      DateRangePicker(
        startDate = startDate,
        endDate = endDate,
        onStartDateChange = { startDate = it },
        onEndDateChange = { endDate = it },
      )
      TimePicker(
        value = time,
        onValueChange = { time = it },
        period = period,
        onPeriodChange = { period = it },
        label = "Scheduled maintenance time",
      )
    }

    ShowcaseSection(title = "Calendar Surface") {
      DatePickerCalendar(
        monthLabel = "November 2026",
        daysInMonth = 30,
        firstDayOfWeekOffset = 0,
        selectedDay = selectedDay,
        todayDay = 29,
        onDaySelect = { selectedDay = it },
      )
    }
  }
}

@Composable
private fun FileUploaderShowcase() {
  val uploadedFiles =
    remember {
      mutableStateListOf(
        "architecture-spec.pdf" to LoadingStatus.Finished,
        "design-tokens.json" to LoadingStatus.Active,
        "corrupted-archive.zip" to LoadingStatus.Error,
      )
    }

  ShowcasePage(
    title = SampleRoute.FileUploader.title,
    subtitle = SampleRoute.FileUploader.subtitle,
  ) {
    ShowcaseSection(title = "File Uploader") {
      FileUploader(
        label = "Upload assets",
        description = "Max file size is 5 MB. Supported: .pdf, .json, .png",
        buttonText = "Add demo file",
        onUploadClick = {
          uploadedFiles.add("sample-${uploadedFiles.size + 1}.png" to LoadingStatus.Finished)
        },
      )
      FileUploaderDropContainer(
        labelText = "Drag and drop files here or click to add a demo file",
        onClick = {
          uploadedFiles.add("dropped-${uploadedFiles.size + 1}.svg" to LoadingStatus.Finished)
        },
      )
      Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MehTheme.spacing.spacing02),
      ) {
        uploadedFiles.forEachIndexed { idx, (fileName, status) ->
          FileUploaderItem(
            fileName = fileName,
            status = status,
            errorSubject = if (status == LoadingStatus.Error) "Upload failed" else null,
            errorBody = if (status == LoadingStatus.Error) "Archive exceeds 5 MB limit." else null,
            onDeleteClick = { uploadedFiles.removeAt(idx) },
          )
        }
      }
    }
  }
}

@Composable
private fun FormsShowcase() {
  var projectName by remember { mutableStateOf("meh-showcase") }
  var description by remember { mutableStateOf("Carbon Design System showcase app.") }
  var enableTelemetry by remember { mutableStateOf(false) }
  var submittedMessage by remember { mutableStateOf<String?>(null) }

  ShowcasePage(
    title = SampleRoute.Form.title,
    subtitle = SampleRoute.Form.subtitle,
  ) {
    ShowcaseSection(title = "Complete Form Layout") {
      Form(
        title = "Create workspace",
        description = "Configure a new multiplatform workspace with Carbon form primitives.",
      ) {
        FormGroup(legend = "General") {
          FormItem {
            TextInput(
              value = projectName,
              onValueChange = { projectName = it },
              label = "Project name",
              helper = "Lowercase letters, numbers, and hyphens",
            )
          }
          FormItem {
            TextArea(
              value = description,
              onValueChange = { description = it },
              label = "Description",
              minLines = 3,
            )
          }
        }
        FormGroup(legend = "Preferences") {
          Toggle(
            toggled = enableTelemetry,
            onToggledChange = { enableTelemetry = it },
            label = "Enable anonymous usage metrics",
          )
        }
        FormButtonGroup {
          Button(
            text = "Reset",
            kind = ButtonKind.Secondary,
            onClick = {
              projectName = "meh-showcase"
              description = ""
              enableTelemetry = false
              submittedMessage = "Form reset."
            },
          )
          Button(
            text = "Create workspace",
            onClick = { submittedMessage = "Created '$projectName' (telemetry=$enableTelemetry)" },
          )
        }
      }
      submittedMessage?.let { msg ->
        Text(
          text = msg,
          style = MehTheme.typography.bodyCompact01,
          color = MehTheme.colors.supportSuccess,
        )
      }
    }
  }
}

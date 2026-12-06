// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 tireless.dev
package dev.tireless.meh.sample

import androidx.compose.ui.graphics.vector.ImageVector
import dev.tireless.icons.carbon.CarbonIcons

enum class SampleGroup(
  val title: String,
  val icon: ImageVector,
) {
  Foundations("Foundations", CarbonIcons.ColorPalette),
  ActionsAndNavigation("Actions & Navigation", CarbonIcons.Compass),
  InputsAndControls("Inputs & Controls", CarbonIcons.TextSelection),
  DataDisplay("Data Display", CarbonIcons.TableSplit),
  FeedbackAndStatus("Feedback & Status", CarbonIcons.Notification),
  Overlays("Overlays", CarbonIcons.Popup),
}

enum class SampleRoute(
  val title: String,
  val subtitle: String,
  val group: SampleGroup?,
  val isMobileExtension: Boolean = false,
) {
  // Foundations
  Overview(
    title = "Overview",
    subtitle = "Compose Multiplatform UI library & Carbon icon pack",
    group = SampleGroup.Foundations,
  ),
  Colors(
    title = "Colors & Tokens",
    subtitle = "Carbon Design System v11 semantic color tokens",
    group = SampleGroup.Foundations,
  ),
  Typography(
    title = "Typography",
    subtitle = "Type scale tokens across productive and expressive tones",
    group = SampleGroup.Foundations,
  ),
  Motion(
    title = "Motion",
    subtitle = "Carbon Design System v11 durations and productive/expressive easing curves",
    group = SampleGroup.Foundations,
  ),

  // Actions & Navigation
  Button(
    title = "Button",
    subtitle = "Primary, secondary, tertiary, ghost, and danger buttons across sizes",
    group = SampleGroup.ActionsAndNavigation,
  ),
  IconButton(
    title = "Icon Button",
    subtitle = "Compact icon-only Carbon buttons across kinds and toggle states",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Menu(
    title = "Menu",
    subtitle = "Menus, menu buttons, combo buttons, and overflow menus",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Link(
    title = "Link",
    subtitle = "Inline, standalone, visited, and icon-trailing links",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Breadcrumb(
    title = "Breadcrumb",
    subtitle = "Hierarchical path navigation with current page indicator",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Tabs(
    title = "Tabs",
    subtitle = "Line and contained tabs for switching views",
    group = SampleGroup.ActionsAndNavigation,
  ),
  ContentSwitcher(
    title = "Content Switcher",
    subtitle = "Text and icon segmented content switchers",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Pagination(
    title = "Pagination",
    subtitle = "Table pagination bar and compact pagination navigation",
    group = SampleGroup.ActionsAndNavigation,
  ),
  UiShell(
    title = "UI Shell",
    subtitle = "Header, side navigation, rail, and right-side header panel",
    group = SampleGroup.ActionsAndNavigation,
  ),
  TopAppBar(
    title = "Top App Bar",
    subtitle = "Mobile 56dp app bar supporting Background, Layer, and Inverse surfaces",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  LargeTopAppBar(
    title = "Large Top App Bar",
    subtitle = "Collapsing mobile top app bar transitioning between expanded and compact headers",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  ContextualActionBar(
    title = "Contextual Action Bar",
    subtitle = "Multi-select batch action bar replacing TopAppBar when items are selected",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  BottomActionBar(
    title = "Bottom Action Bar",
    subtitle = "Sticky bottom mobile CTA bar pairing a summary metric with a primary action",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  BottomNavigation(
    title = "Bottom Navigation",
    subtitle = "56dp bottom tab bar with Carbon's 3dp top active indicator and badges",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  NavigationRail(
    title = "Navigation Rail",
    subtitle = "Adaptive 72dp vertical rail for tablets, foldables, and landscape screens",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  NavigationDrawer(
    title = "Navigation Drawer",
    subtitle = "Theme-aware Carbon mobile drawer with header, section labels, and scrim dismissal",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  PageIndicator(
    title = "Page Indicator",
    subtitle = "Bars, Dots, and Counter styles for onboarding and carousels",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  Scaffold(
    title = "Scaffold",
    subtitle = "Mobile layout scaffold coordinating bars, FAB, and queued snackbar messages",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  AdaptiveScaffold(
    title = "Adaptive Scaffold",
    subtitle = "WindowSizeClass-aware scaffold switching between BottomBar, NavigationRail, and Drawer",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  FloatingActionButton(
    title = "Floating Action Button",
    subtitle = "Sharp 0dp Carbon FABs across kinds, sizes, and collapsible extended FABs",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  SpeedDial(
    title = "Speed Dial",
    subtitle = "Expandable Carbon FAB menu revealing labeled secondary actions",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  PullToRefresh(
    title = "Pull to Refresh",
    subtitle = "Nested-scroll pull-to-refresh container with Carbon loading indicator",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),
  SwipeToAction(
    title = "Swipe to Action",
    subtitle = "Drag rows left or right to reveal sharp Carbon action tiles",
    group = SampleGroup.ActionsAndNavigation,
    isMobileExtension = true,
  ),

  // Inputs & Controls
  TextInput(
    title = "Text Input",
    subtitle = "Text input, password input, and multi-line text area",
    group = SampleGroup.InputsAndControls,
  ),
  NumberInput(
    title = "Number Input",
    subtitle = "Numeric input with increment and decrement steppers",
    group = SampleGroup.InputsAndControls,
  ),
  Search(
    title = "Search",
    subtitle = "Standard search bar and expandable search input",
    group = SampleGroup.InputsAndControls,
  ),
  Checkbox(
    title = "Checkbox",
    subtitle = "Individual checkboxes and grouped checkbox lists",
    group = SampleGroup.InputsAndControls,
  ),
  RadioButton(
    title = "Radio Button",
    subtitle = "Mutually exclusive radio button groups",
    group = SampleGroup.InputsAndControls,
  ),
  Toggle(
    title = "Toggle",
    subtitle = "Binary toggle switches across sizes and states",
    group = SampleGroup.InputsAndControls,
  ),
  Slider(
    title = "Slider",
    subtitle = "Single-value and dual-thumb range sliders",
    group = SampleGroup.InputsAndControls,
  ),
  Select(
    title = "Select",
    subtitle = "Single-choice select input with helper text",
    group = SampleGroup.InputsAndControls,
  ),
  Dropdown(
    title = "Dropdown",
    subtitle = "Carbon dropdown selector with placeholder support",
    group = SampleGroup.InputsAndControls,
  ),
  ComboBox(
    title = "ComboBox",
    subtitle = "Filterable combo box with type-ahead search",
    group = SampleGroup.InputsAndControls,
  ),
  Multiselect(
    title = "Multiselect",
    subtitle = "Multi-option dropdown selector with selected summary",
    group = SampleGroup.InputsAndControls,
  ),
  DatePicker(
    title = "Date Picker",
    subtitle = "Date picker, date range, calendar surface, and time picker",
    group = SampleGroup.InputsAndControls,
  ),
  FileUploader(
    title = "File Uploader",
    subtitle = "File drop zone and upload status list",
    group = SampleGroup.InputsAndControls,
  ),
  Form(
    title = "Form",
    subtitle = "Structured form layout, form groups, and button groups",
    group = SampleGroup.InputsAndControls,
  ),
  MobileSearchBar(
    title = "Search Bar",
    subtitle = "Full-width 56dp mobile search header with back icon and filtered suggestions",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  FilterChips(
    title = "Filter Chips",
    subtitle = "Horizontally scrollable Carbon filter chips with inverse selected surface",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  OtpInput(
    title = "OTP Input",
    subtitle = "Discrete Carbon verification code cells with masking and validation",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  Stepper(
    title = "Stepper",
    subtitle = "Compact inline quantity stepper control",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  Rating(
    title = "Rating",
    subtitle = "Interactive vector star rating control",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  WheelPicker(
    title = "Wheel Picker",
    subtitle = "Vertical snap-to-item drum picker with Carbon center selection band",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  CalendarStrip(
    title = "Calendar Strip",
    subtitle = "Lightweight horizontal 7-day strip with today border and event indicators",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),
  ColorSwatchPicker(
    title = "Color Swatch Picker",
    subtitle = "Sharp Carbon color grid with double-ring focus selection",
    group = SampleGroup.InputsAndControls,
    isMobileExtension = true,
  ),

  // Data Display
  DataTable(
    title = "Data Table",
    subtitle = "Sortable, selectable data table with toolbar and density options",
    group = SampleGroup.DataDisplay,
  ),
  List(
    title = "List",
    subtitle = "Ordered and unordered Carbon lists",
    group = SampleGroup.DataDisplay,
  ),
  ContainedList(
    title = "Contained List",
    subtitle = "Bordered list container with interactive rows",
    group = SampleGroup.DataDisplay,
  ),
  StructuredList(
    title = "Structured List",
    subtitle = "Multi-column structured list with selectable rows",
    group = SampleGroup.DataDisplay,
  ),
  TreeView(
    title = "Tree View",
    subtitle = "Hierarchical expandable tree navigation",
    group = SampleGroup.DataDisplay,
  ),
  Accordion(
    title = "Accordion",
    subtitle = "Expandable and collapsible content sections",
    group = SampleGroup.DataDisplay,
  ),
  Tile(
    title = "Tile",
    subtitle = "Base, clickable, selectable, radio, and expandable tiles",
    group = SampleGroup.DataDisplay,
  ),
  Tag(
    title = "Tag",
    subtitle = "Read-only, dismissible, selectable, and operational tags",
    group = SampleGroup.DataDisplay,
  ),
  CodeSnippet(
    title = "Code Snippet",
    subtitle = "Single-line, multi-line, and inline code snippets with copy feedback",
    group = SampleGroup.DataDisplay,
  ),
  AiLabel(
    title = "AI Label",
    subtitle = "Carbon AI explainability indicators and callouts",
    group = SampleGroup.DataDisplay,
  ),
  Card(
    title = "Card",
    subtitle = "Structured mobile feed card with media header, tags, avatar stack, and footer actions",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  MetricTile(
    title = "Metric Tile",
    subtitle = "Mobile dashboard section headers paired with Carbon KPI stat blocks",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  Carousel(
    title = "Carousel",
    subtitle = "Snap-scrolling HorizontalPager carousel with synchronized PageIndicator",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  Avatar(
    title = "Avatar",
    subtitle = "Circular Carbon avatars across sizes, palettes, and presence badges",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  Badge(
    title = "Badge",
    subtitle = "Pill-rounded notification counters, labels, dots, and BadgedBox anchoring",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  ListItem(
    title = "List Item",
    subtitle = "56dp touch-friendly mobile list & settings rows with avatars, icons, and toggles",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  DescriptionList(
    title = "Description List",
    subtitle = "Read-only key-value rows in Horizontal and Stacked layouts with copy actions",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  Timeline(
    title = "Timeline",
    subtitle = "Vertical chronological activity feed with sharp Carbon status nodes",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),
  Divider(
    title = "Divider",
    subtitle = "Horizontal and vertical 1dp Carbon hairline dividers across emphases",
    group = SampleGroup.DataDisplay,
    isMobileExtension = true,
  ),

  // Feedback & Status
  Notification(
    title = "Notification",
    subtitle = "Inline, toast, actionable, and callout notifications",
    group = SampleGroup.FeedbackAndStatus,
  ),
  Loading(
    title = "Loading",
    subtitle = "Indeterminate loading spinners and inline loading states",
    group = SampleGroup.FeedbackAndStatus,
  ),
  ProgressBar(
    title = "Progress Bar",
    subtitle = "Determinate and indeterminate linear progress bars",
    group = SampleGroup.FeedbackAndStatus,
  ),
  ProgressIndicator(
    title = "Progress Indicator",
    subtitle = "Multi-step workflow progress indicator",
    group = SampleGroup.FeedbackAndStatus,
  ),
  Snackbar(
    title = "Snackbar",
    subtitle = "High-contrast Carbon inverse surface with optional action link and dismiss button",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  Banner(
    title = "Banner",
    subtitle = "Flush top-of-screen mobile status banners across Info, Warning, Error, and Inverse kinds",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  CircularProgress(
    title = "Circular Progress",
    subtitle = "Determinate Carbon ring gauges across sizes and semantic statuses",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  SegmentedProgressBar(
    title = "Segmented Progress Bar",
    subtitle = "Multi-segment progress indicator for step-by-step flows",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  StatusIndicator(
    title = "Status Indicator",
    subtitle = "Standardized Carbon status dots and filled icons across health states",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  Skeleton(
    title = "Skeleton",
    subtitle = "Pulsing Carbon skeleton placeholders for avatars, text, and blocks",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),
  EmptyState(
    title = "Empty State",
    subtitle = "Structured mobile placeholder for empty lists, zero search results, or errors",
    group = SampleGroup.FeedbackAndStatus,
    isMobileExtension = true,
  ),

  // Overlays
  Modal(
    title = "Modal",
    subtitle = "Transactional, passive, and danger confirmation modals",
    group = SampleGroup.Overlays,
  ),
  Popover(
    title = "Popover",
    subtitle = "Anchored popovers displaying rich contextual content",
    group = SampleGroup.Overlays,
  ),
  Tooltip(
    title = "Tooltip",
    subtitle = "Hover tooltips and inline definition tooltips",
    group = SampleGroup.Overlays,
  ),
  Toggletip(
    title = "Toggletip",
    subtitle = "Click-toggled interactive info callouts with links and actions",
    group = SampleGroup.Overlays,
  ),
  BottomSheet(
    title = "Bottom Sheet",
    subtitle = "Modal bottom sheets with drag-to-dismiss and flush Carbon footer actions",
    group = SampleGroup.Overlays,
    isMobileExtension = true,
  ),
  ActionSheet(
    title = "Action Sheet",
    subtitle = "Touch-friendly contextual menu anchored to the bottom of the screen",
    group = SampleGroup.Overlays,
    isMobileExtension = true,
  ),
  Coachmark(
    title = "Coachmark",
    subtitle = "High-contrast onboarding callout cards and modal coachmark overlays",
    group = SampleGroup.Overlays,
    isMobileExtension = true,
  ),

  // Carbon Icons
  CarbonIconsBrowser(
    title = "Carbon Icons",
    subtitle = "Browse and search all 2,372 vector icons in dev.tireless:carbon-icons",
    group = null,
  ),
}

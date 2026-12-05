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
  Mobile("Mobile", CarbonIcons.ApplicationMobile),
}

enum class SampleRoute(
  val title: String,
  val subtitle: String,
  val group: SampleGroup?,
) {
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
  Buttons(
    title = "Button & Icon Button",
    subtitle = "Primary, secondary, tertiary, ghost, danger, and icon-only buttons",
    group = SampleGroup.ActionsAndNavigation,
  ),
  Menus(
    title = "Menu & Menu Buttons",
    subtitle = "Menus, menu buttons, combo buttons, and overflow menus",
    group = SampleGroup.ActionsAndNavigation,
  ),
  LinksAndBreadcrumbs(
    title = "Link & Breadcrumb",
    subtitle = "Inline/standalone links and hierarchical breadcrumbs",
    group = SampleGroup.ActionsAndNavigation,
  ),
  TabsAndSwitchers(
    title = "Tabs & Content Switcher",
    subtitle = "Line/contained tabs and segmented content switchers",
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

  // Inputs & Controls
  TextInputs(
    title = "Text Input",
    subtitle = "Text input, password input, and multi-line text area",
    group = SampleGroup.InputsAndControls,
  ),
  NumberAndSearch(
    title = "Number Input & Search",
    subtitle = "Numeric steppers, standard search, and expandable search",
    group = SampleGroup.InputsAndControls,
  ),
  SelectionControls(
    title = "Checkbox, Radio & Toggle",
    subtitle = "Checkboxes, radio button groups, and toggle switches",
    group = SampleGroup.InputsAndControls,
  ),
  Sliders(
    title = "Slider",
    subtitle = "Single-value and dual-thumb range sliders",
    group = SampleGroup.InputsAndControls,
  ),
  SelectAndDropdown(
    title = "Select, Dropdown & Multiselect",
    subtitle = "Select, dropdown, filterable combo box, and multiselect",
    group = SampleGroup.InputsAndControls,
  ),
  DateAndFile(
    title = "Date Picker & File Uploader",
    subtitle = "Date picker, date range, calendar, time picker, and file uploader",
    group = SampleGroup.InputsAndControls,
  ),
  Forms(
    title = "Form",
    subtitle = "Structured form layout, form groups, and button groups",
    group = SampleGroup.InputsAndControls,
  ),

  // Data Display
  DataTable(
    title = "Data Table",
    subtitle = "Sortable, selectable data table with toolbar and density options",
    group = SampleGroup.DataDisplay,
  ),
  Lists(
    title = "List, Contained & Structured",
    subtitle = "Ordered, unordered, contained lists, and structured lists",
    group = SampleGroup.DataDisplay,
  ),
  TreeAndAccordion(
    title = "Tree View & Accordion",
    subtitle = "Hierarchical tree views and expandable accordion sections",
    group = SampleGroup.DataDisplay,
  ),
  TilesAndTags(
    title = "Tile & Tag",
    subtitle = "Base, clickable, selectable, radio, expandable tiles and all tag kinds",
    group = SampleGroup.DataDisplay,
  ),
  CodeAndAiLabel(
    title = "Code Snippet & AI Label",
    subtitle = "Single/multi-line/inline code snippets and AI explainability labels",
    group = SampleGroup.DataDisplay,
  ),

  // Feedback & Status
  Notifications(
    title = "Notification",
    subtitle = "Inline, toast, actionable, and callout notifications",
    group = SampleGroup.FeedbackAndStatus,
  ),
  LoadingAndProgress(
    title = "Loading & Progress",
    subtitle = "Spinners, inline loading, progress bars, and step progress indicators",
    group = SampleGroup.FeedbackAndStatus,
  ),

  // Overlays
  Modals(
    title = "Modal",
    subtitle = "Transactional, passive, and danger confirmation modals",
    group = SampleGroup.Overlays,
  ),
  PopoversAndTooltips(
    title = "Popover, Tooltip & Toggletip",
    subtitle = "Anchored popovers, hover tooltips, definition tooltips, and toggletips",
    group = SampleGroup.Overlays,
  ),

  // Mobile
  MobileNavigation(
    title = "Top App Bar & Bottom Nav",
    subtitle = "Mobile top app bars across surfaces and bottom navigation bars with badges",
    group = SampleGroup.Mobile,
  ),
  MobileSheetsAndActions(
    title = "Bottom Sheet, FAB & Badge",
    subtitle = "Modal bottom sheets, floating action buttons, and pill-shaped badges",
    group = SampleGroup.Mobile,
  ),
  MobileScaffoldAndFeedback(
    title = "Scaffold & Snackbar",
    subtitle = "Mobile layout scaffold coordinating bars, FAB, and queued snackbar messages",
    group = SampleGroup.Mobile,
  ),
  MobileActionSheetAndDisplay(
    title = "Action Sheet, Avatar & Empty State",
    subtitle = "Contextual action sheets, user avatars with presence dots, and empty states",
    group = SampleGroup.Mobile,
  ),
  MobileGesturesAndSkeleton(
    title = "Gestures, Skeleton & Divider",
    subtitle = "Pull-to-refresh, swipe-to-action rows, skeleton loaders, and hairline dividers",
    group = SampleGroup.Mobile,
  ),
  MobileChipsDrawerAndOtp(
    title = "Chips, Drawer, OTP & Pager",
    subtitle = "Filter chips, modal navigation drawer, OTP verification input, and page indicators",
    group = SampleGroup.Mobile,
  ),
  MobileRailBannerListAndTimeline(
    title = "Rail, Banner, List & Timeline",
    subtitle = "Adaptive navigation rail, top status banners, mobile list rows, and activity timeline",
    group = SampleGroup.Mobile,
  ),
  MobileCardsPickersAndSelection(
    title = "Cards, Pickers & Selection",
    subtitle = "Structured feed cards, wheel pickers, contextual action bars, and avatar groups",
    group = SampleGroup.Mobile,
  ),
  MobileControlsAndSearch(
    title = "Search, Speed Dial, Stepper & Rating",
    subtitle = "Full-width mobile search bar, expandable speed dial, inline stepper, and star rating",
    group = SampleGroup.Mobile,
  ),
  MobileDashboardAndOnboarding(
    title = "Dashboard, Bars & Onboarding",
    subtitle = "Large top bar, bottom action bar, section headers, metric tiles, segmented progress, and coachmark",
    group = SampleGroup.Mobile,
  ),
  MobileCalendarGaugesAndCarousel(
    title = "Adaptive, Calendar, Gauges & Carousel",
    subtitle = "Adaptive scaffold, calendar strip, circular progress, status, description list, swatches, and carousel",
    group = SampleGroup.Mobile,
  ),

  // Carbon Icons
  CarbonIconsBrowser(
    title = "Carbon Icons",
    subtitle = "Browse and search all 2,372 vector icons in dev.tireless:carbon-icons",
    group = null,
  ),
}

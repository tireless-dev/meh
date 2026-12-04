# Carbon Components Checklist

Done criteria for each component:
- **Spec**: Implementation matches the official [Carbon Design System](https://carbondesignsystem.com/building-blocks/core/components/overview) specification (guidelines, specifications, variants, states, sizing, and tokens).
- **Snapshots**: Roborazzi snapshot tests cover the component and pass (`./gradlew testAndroidHostTest`).

| Component | Spec | Snapshots | Done | Remark |
| :--- | :---: | :---: | :---: | :--- |
| [Accordion](https://carbondesignsystem.com/building-blocks/core/components/accordion) | [x] | [x] | [x] | |
| [AI label](https://carbondesignsystem.com/building-blocks/core/components/ai-label) | [x] | [x] | [x] | |
| [Breadcrumb](https://carbondesignsystem.com/building-blocks/core/components/breadcrumb) | [x] | [x] | [x] | |
| [Button](https://carbondesignsystem.com/building-blocks/core/components/button) | [x] | [x] | [x] | |
| [Checkbox](https://carbondesignsystem.com/building-blocks/core/components/checkbox) | [x] | [x] | [x] | Includes `CheckboxGroup` |
| [Code snippet](https://carbondesignsystem.com/building-blocks/core/components/code-snippet) | [x] | [x] | [x] | |
| [Contained list](https://carbondesignsystem.com/building-blocks/core/components/contained-list) | [x] | [x] | [x] | Currently in `List.kt` / `ListSnapshotTest.kt` |
| [Content switcher](https://carbondesignsystem.com/building-blocks/core/components/content-switcher) | [x] | [x] | [x] | |
| [Data table](https://carbondesignsystem.com/building-blocks/core/components/data-table) | [x] | [x] | [x] | |
| [Date picker](https://carbondesignsystem.com/building-blocks/core/components/date-picker) | [x] | [x] | [x] | Includes time picker |
| [Dropdown](https://carbondesignsystem.com/building-blocks/core/components/dropdown) | [x] | [x] | [x] | Implemented in `Select.kt`; includes `ComboBox` |
| [File uploader](https://carbondesignsystem.com/building-blocks/core/components/file-uploader) | [x] | [x] | [x] | |
| [Form](https://carbondesignsystem.com/building-blocks/core/components/form) | [x] | [x] | [x] | |
| [Icon button](https://carbondesignsystem.com/building-blocks/core/components/button/guidelines#icon-only-buttons) | [x] | [x] | [x] | Variant under Button spec |
| [Inline loading](https://carbondesignsystem.com/building-blocks/core/components/inline-loading) | [x] | [x] | [x] | Currently in `Loading.kt` / `LoadingSnapshotTest.kt` |
| [Link](https://carbondesignsystem.com/building-blocks/core/components/link) | [x] | [x] | [x] | |
| [List](https://carbondesignsystem.com/building-blocks/core/components/list) | [x] | [x] | [x] | Includes ordered & unordered lists |
| [Loading](https://carbondesignsystem.com/building-blocks/core/components/loading) | [x] | [x] | [x] | |
| [Menu](https://carbondesignsystem.com/building-blocks/core/components/menu) | [x] | [x] | [x] | |
| [Menu buttons](https://carbondesignsystem.com/building-blocks/core/components/menu-buttons) | [x] | [x] | [x] | Includes menu button, combo button, overflow menu |
| [Modal](https://carbondesignsystem.com/building-blocks/core/components/modal) | [x] | [x] | [x] | |
| [Multiselect](https://carbondesignsystem.com/building-blocks/core/components/dropdown/guidelines#multiselect) | [x] | [x] | [x] | Variant under Dropdown spec |
| [Notification](https://carbondesignsystem.com/building-blocks/core/components/notification) | [x] | [x] | [x] | Includes toast, inline, actionable, callout |
| [Number input](https://carbondesignsystem.com/building-blocks/core/components/number-input) | [x] | [x] | [x] | |
| [Pagination](https://carbondesignsystem.com/building-blocks/core/components/pagination) | [x] | [x] | [x] | Includes pagination nav |
| [Popover](https://carbondesignsystem.com/building-blocks/core/components/popover) | [x] | [x] | [x] | |
| [Progress bar](https://carbondesignsystem.com/building-blocks/core/components/progress-bar) | [x] | [x] | [x] | |
| [Progress indicator](https://carbondesignsystem.com/building-blocks/core/components/progress-indicator) | [x] | [x] | [x] | |
| [Radio button](https://carbondesignsystem.com/building-blocks/core/components/radio-button) | [x] | [x] | [x] | Includes `RadioButtonGroup` |
| [Search](https://carbondesignsystem.com/building-blocks/core/components/search) | [x] | [x] | [x] | |
| [Select](https://carbondesignsystem.com/building-blocks/core/components/select) | [x] | [x] | [x] | |
| [Slider](https://carbondesignsystem.com/building-blocks/core/components/slider) | [x] | [x] | [x] | |
| [Structured list](https://carbondesignsystem.com/building-blocks/core/components/structured-list) | [x] | [x] | [x] | |
| [Tabs](https://carbondesignsystem.com/building-blocks/core/components/tabs) | [x] | [x] | [x] | |
| [Tag](https://carbondesignsystem.com/building-blocks/core/components/tag) | [x] | [x] | [x] | Includes read-only, dismissible, selectable, operational |
| [Text input](https://carbondesignsystem.com/building-blocks/core/components/text-input) | [x] | [x] | [x] | Includes text area & password input |
| [Tile](https://carbondesignsystem.com/building-blocks/core/components/tile) | [x] | [x] | [x] | Includes base, clickable, selectable, expandable |
| [Toggle](https://carbondesignsystem.com/building-blocks/core/components/toggle) | [x] | [x] | [x] | |
| [Toggletip](https://carbondesignsystem.com/building-blocks/core/components/toggletip) | [x] | [x] | [x] | |
| [Tooltip](https://carbondesignsystem.com/building-blocks/core/components/tooltip) | [x] | [x] | [x] | Includes definition tooltip |
| [Tree view](https://carbondesignsystem.com/building-blocks/core/components/tree-view) | [x] | [x] | [x] | |
| [UI shell header](https://carbondesignsystem.com/building-blocks/core/components/ui-shell-header) | [x] | [x] | [x] | Includes `Header`, `HeaderNavItem`, `HeaderGlobalAction` |
| [UI shell left panel](https://carbondesignsystem.com/building-blocks/core/components/ui-shell-left-panel) | [x] | [x] | [x] | Includes `SideNav`, `SideNavItem`, `SideNavMenu`, `SideNavMenuItem`, `SideNavDivider` |
| [UI shell right panel](https://carbondesignsystem.com/building-blocks/core/components/ui-shell-right-panel) | [x] | [x] | [x] | Includes `HeaderPanel`, `SwitcherItem`, `SwitcherDivider` |

## Mobile Extensions

Mobile-first components extending Carbon Design System v11 tokens, typography, and sharp `0.dp` geometry for Android and iOS scenarios.

| Component | Carbon Tokens | Snapshots | Done | Remark |
| :--- | :---: | :---: | :---: | :--- |
| Action sheet | [x] | [x] | [x] | Includes `ActionSheetSurface`, modal `ActionSheet`, and `ActionSheetAction` |
| Adaptive scaffold | [x] | [x] | [x] | Includes `WindowSizeClass`, `AdaptiveNavigationItem`, and responsive `AdaptiveScaffold` switching `BottomNavigation` / `NavigationRail` / `NavigationDrawerSurface` |
| Avatar | [x] | [x] | [x] | Includes `Avatar` (initials, icon, custom content, status badge), `AvatarSize`, `AvatarColor` |
| Avatar group | [x] | [x] | [x] | Includes overlapping `AvatarGroup` with cutout rings and `"+N"` overflow indicator |
| Badge | [x] | [x] | [x] | Includes pill `Badge` (dot, count, text) and `BadgedBox` |
| Banner | [x] | [x] | [x] | Includes flush top-of-screen `Banner` across `Info`, `Success`, `Warning`, `Error`, and `Inverse` kinds |
| Bottom action bar | [x] | [x] | [x] | Includes sticky `BottomActionBar` for summary + CTA or split form actions |
| Bottom navigation | [x] | [x] | [x] | Includes `BottomNavigation` and `BottomNavigationItem` |
| Bottom sheet | [x] | [x] | [x] | Includes `BottomSheetSurface` and modal `BottomSheet` |
| Calendar strip | [x] | [x] | [x] | Includes horizontal 7-day `CalendarStrip` and `CalendarStripDay` with event dots and today outline |
| Card | [x] | [x] | [x] | Includes structured `Card` with media, overline, title, subtitle, header action, body, and flush `CardFooterAction` footer |
| Carousel | [x] | [x] | [x] | Includes `HorizontalPager`-backed `Carousel` with peek padding and synchronized `PageIndicator` |
| Chip | [x] | [x] | [x] | Includes `FilterChip` and scrollable `ChipGroup` |
| Circular progress | [x] | [x] | [x] | Includes determinate ring gauge `CircularProgress` across `Small`, `Medium`, `Large` sizes and semantic statuses |
| Coachmark | [x] | [x] | [x] | Includes `CoachmarkCard` and modal `Coachmark` onboarding callout over `$overlay` |
| Color swatch picker | [x] | [x] | [x] | Includes sharp grid `ColorSwatchPicker`, `ColorSwatch`, and `ColorSwatchDefaults.CarbonPalette` |
| Contextual action bar | [x] | [x] | [x] | Includes `ContextualActionBar` (`Brand`, `Inverse`) and `ContextualActionBarAction` |
| Description list | [x] | [x] | [x] | Includes read-only key-value `DescriptionList` (`Horizontal`, `Stacked`) with optional copy action |
| Divider | [x] | [x] | [x] | Includes `HorizontalDivider`, `VerticalDivider`, and `DividerEmphasis` |
| Empty state | [x] | [x] | [x] | Includes `EmptyState` with icon, title, description, primary & secondary actions |
| Floating action button | [x] | [x] | [x] | Includes `FloatingActionButton` and `ExtendedFloatingActionButton` |
| Large top app bar | [x] | [x] | [x] | Includes collapsible `LargeTopAppBar` transitioning from `heading04` to `TopAppBar` |
| List item | [x] | [x] | [x] | Includes touch-friendly `ListItem` with overline, headline, supporting text, leading & trailing slots |
| Metric tile | [x] | [x] | [x] | Includes KPI `MetricTile` with `MetricTrend` (`Positive`, `Negative`, `Neutral`) |
| Navigation drawer | [x] | [x] | [x] | Includes `NavigationDrawerSurface`, `ModalNavigationDrawer`, `NavigationDrawerItem`, `NavigationDrawerSectionHeader` |
| Navigation rail | [x] | [x] | [x] | Includes adaptive vertical `NavigationRail` and `NavigationRailItem` |
| OTP input | [x] | [x] | [x] | Includes `OtpInput` with discrete Carbon cells, masking, validation, and `onComplete` |
| Page indicator | [x] | [x] | [x] | Includes `PageIndicator` across `Bars`, `Dots`, and `Counter` styles |
| Pull to refresh | [x] | [x] | [x] | Includes `PullToRefreshBox` and `PullToRefreshIndicator` |
| Rating | [x] | [x] | [x] | Includes interactive and read-only vector star `Rating` |
| Scaffold | [x] | [x] | [x] | Coordinates `topBar`, `bottomBar`, `floatingActionButton`, `snackbarHost`, and content insets |
| Search bar | [x] | [x] | [x] | Includes full-width mobile `SearchBar` with back button, clear button, and suggestions |
| Section header | [x] | [x] | [x] | Includes `SectionHeader` with title, subtitle, trailing action link, and optional divider |
| Segmented progress bar | [x] | [x] | [x] | Includes multi-segment `SegmentedProgressBar` with `Active`, `Success`, and `Error` statuses |
| Skeleton | [x] | [x] | [x] | Includes `SkeletonPlaceholder`, `SkeletonText`, and `SkeletonAvatar` |
| Snackbar | [x] | [x] | [x] | Includes `Snackbar`, `SnackbarHost`, and `SnackbarHostState` |
| Speed dial | [x] | [x] | [x] | Includes expandable `SpeedDial` FAB menu and `SpeedDialAction` |
| Status indicator | [x] | [x] | [x] | Includes semantic `StatusIndicator` dots and filled icons across `Active`, `Info`, `Warning`, `Error`, `Paused`, and `Offline` |
| Stepper | [x] | [x] | [x] | Includes compact inline `Stepper` (`− N +`) |
| Swipe to action | [x] | [x] | [x] | Includes `SwipeToAction`, `SwipeAction`, and `SwipeActionKind` |
| Timeline | [x] | [x] | [x] | Includes vertical `Timeline`, `TimelineItem`, `TimelineEntry`, and `TimelineStatus` |
| Top app bar | [x] | [x] | [x] | Includes `TopAppBar` and `TopAppBarAction` |
| Wheel picker | [x] | [x] | [x] | Includes snap-to-item vertical `WheelPicker` with Carbon center selection band |

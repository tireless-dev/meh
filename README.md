# meh

A Compose Multiplatform UI library implementing [Carbon Design System v11](https://carbondesignsystem.com/) components using Compose Foundation APIs (no Material dependency required).

See [components.md](components.md) for the full checklist of all 44 Carbon v11 core components and 43 Mobile Extensions.

- **Live Showcase (WebAssembly):** https://tireless-dev.github.io/meh/
- **API Reference (Dokka):** https://tireless-dev.github.io/meh/api/

| Light Theme (White) | Dark Theme (Gray 100) |
| :---: | :---: |
| ![meh Live Showcase — Light Theme](docs/images/showcase-light.png) | ![meh Live Showcase — Dark Theme](docs/images/showcase-dark.png) |

## Component Snapshots

| Carbon Themes (White, Gray 10, Gray 90, Gray 100) | Data Table |
| :---: | :---: |
| ![All Four Carbon Themes](meh/src/androidHostTest/snapshots/dev.tireless.meh.theme.CarbonThemeSnapshotTest.allFourCarbonThemes.png) | ![Data Table](meh/src/androidHostTest/snapshots/dev.tireless.meh.component.DataTableSnapshotTest.dataTableLight.png) |

| Card & Avatars (Dark) | Adaptive Scaffold (Mobile / Tablet) |
| :---: | :---: |
| ![Card in Dark Theme](meh/src/androidHostTest/snapshots/dev.tireless.meh.component.CardSnapshotTest.cardDark.png) | ![Adaptive Scaffold](meh/src/androidHostTest/snapshots/dev.tireless.meh.component.AdaptiveScaffoldSnapshotTest.adaptiveScaffoldDark.png) |

## Platforms

- Android (minSdk 24)
- iOS (`iosArm64`, `iosSimulatorArm64`)
- Desktop (JVM 17)
- Web (`wasmJs`)

## Installation

Add the dependency from Maven Central:

```kotlin
// settings.gradle.kts
repositories {
    mavenCentral()
}

// build.gradle.kts (Kotlin Multiplatform)
commonMain.dependencies {
    implementation("dev.tireless:meh:0.2.0")
    // Optional: standalone Carbon Design System icon pack (2,200+ icons)
    implementation("dev.tireless:carbon-icons:0.1.0")
}

// build.gradle.kts (Android only)
dependencies {
    implementation("dev.tireless:meh:0.2.0")
    // Optional: standalone Carbon Design System icon pack (2,200+ icons)
    implementation("dev.tireless:carbon-icons:0.1.0")
}
```

> `dev.tireless:meh` includes a compact set of core UI icons (`Icons.*` / `MehTheme.icons.*`) used by components. Add `dev.tireless:carbon-icons` if you need the full Carbon Design System icon catalog (`CarbonIcons.*` or `dev.tireless.icons.carbon.*`); it has no dependency on `meh` and can also be used standalone in any Compose project. See [carbon-icons/README.md](carbon-icons/README.md) and [carbon-icons/EXCLUDED_ICONS.md](carbon-icons/EXCLUDED_ICONS.md) for details.

## Usage

Wrap your UI in `MehTheme` and use any component from `dev.tireless.meh.component`:

```kotlin
import androidx.compose.runtime.Composable
import dev.tireless.meh.component.Button
import dev.tireless.meh.component.ButtonKind
import dev.tireless.meh.theme.MehTheme

@Composable
fun App() {
    MehTheme {
        Button(
            text = "Get started",
            onClick = { /* handle click */ },
            kind = ButtonKind.Primary,
        )
    }
}
```

## Build & Test

```bash
./gradlew bundleAndroidMainAar             # Build Android AAR
./gradlew compileKotlinDesktop             # Build Desktop JVM
./gradlew compileKotlinWasmJs              # Build Web (WasmJS)
./gradlew compileKotlinIosArm64            # Build iOS ARM64
./gradlew compileKotlinIosSimulatorArm64   # Build iOS Simulator
./gradlew :sample:shared:wasmJsBrowserDevelopmentRun # Run live web showcase locally
./gradlew testAndroidHostTest              # Run unit & Roborazzi snapshot tests
./gradlew koverVerify                      # Verify test coverage threshold
./gradlew :meh:checkKotlinAbi              # Verify public binary API compatibility
./gradlew :meh:updateKotlinAbi             # Update public API dump files (meh/api/)
./gradlew :meh:dokkaGenerateHtml           # Generate Dokka HTML API documentation
./gradlew spotlessCheck                    # Check code formatting & license headers
./gradlew spotlessApply                    # Auto-fix code formatting
./gradlew publishToMavenLocal              # Publish all variants to ~/.m2
```

## Fonts

`meh` does **not** bundle any `.ttf` font files in published artifacts (preview fonts are stripped automatically by `PreviewResourceStripPlugin`). By default, `MehTheme` uses the platform sans-serif font family, or you can pass your own `fontFamily` to `MehTheme(fontFamily = ...)`.

For local `@Preview` rendering and Roborazzi snapshot tests, the `downloadPreviewFonts` Gradle task automatically downloads the required **IBM Plex Sans SC/TC** `.ttf` files (licensed under the [SIL Open Font License 1.1](https://github.com/IBM/plex/blob/master/LICENSE.txt)) into `meh/src/commonMain/composeResources/font/` if they are not already present locally.

## License

```
Copyright 2025-2026 tireless.dev

Licensed under the Apache License, Version 2.0
```

See [LICENSE](LICENSE), [NOTICE](NOTICE), and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for details.

## Acknowledgment & Copyright Notice (Carbon Design System)

This project bundles vector icons derived from the Carbon Design System.
The Carbon icons and design assets are licensed under the Apache License 2.0.
All copyrights for Carbon assets are owned by IBM.

- Carbon Icons Copyright © IBM Corp.
- Licensed under: Apache License, Version 2.0 (see [third-party-licenses/carbon-icons-ibm-Apache-2.0.txt](third-party-licenses/carbon-icons-ibm-Apache-2.0.txt))
- Official website: https://carbondesignsystem.com/

Please make sure to comply with the terms of the Apache 2.0 License and retain this attribution in
any distribution of this project.

## Unofficial Implementation Disclaimer

This project is an **independent**, **unofficial implementation** that provides Compose Multiplatform
components following the Carbon Design System guidelines.
It is **not affiliated with, endorsed by, or associated with IBM or the official Carbon Design
System team**.

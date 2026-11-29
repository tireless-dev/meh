# carbon-icons

An unofficial Compose Multiplatform vector icon pack derived from [IBM Carbon Design System v11 icons](https://carbondesignsystem.com/elements/icons/library/) (`@carbon/icons` `11.92.0`).

- **Standalone:** Zero dependency on `meh` — works in any Compose Multiplatform or Jetpack Compose project.
- **Platforms:** Android (`minSdk 24`), iOS (`iosArm64`, `iosSimulatorArm64`), Desktop (JVM 17).
- **Coverage:** **2,372** icons aligned with `@carbon/icons` `11.92.0`. See [EXCLUDED_ICONS.md](EXCLUDED_ICONS.md) for the complete list of upstream icons intentionally omitted (IBM-internal/product/Qiskit icons, legacy `watson-health` namespace icons, and deprecated icons).

## Installation

```kotlin
// build.gradle.kts (Kotlin Multiplatform)
commonMain.dependencies {
    implementation("dev.tireless:carbon-icons:0.1.0")
}

// build.gradle.kts (Android only)
dependencies {
    implementation("dev.tireless:carbon-icons:0.1.0")
}
```

## Usage

Access icons via `CarbonIcons` or top-level imports from `dev.tireless.icons.carbon`:

```kotlin
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import dev.tireless.icons.carbon.CarbonIcons

Image(
    painter = rememberVectorPainter(CarbonIcons.AiAgent),
    contentDescription = "AI Agent",
)
```

Or with `meh`:

```kotlin
import dev.tireless.icons.carbon.CarbonIcons
import dev.tireless.meh.component.Icon

Icon(image = CarbonIcons.ChartDonut)
```

## License & Attribution

- Library code: Apache License 2.0 (see [LICENSE](../LICENSE), [NOTICE](../NOTICE), [THIRD_PARTY_NOTICES.md](../THIRD_PARTY_NOTICES.md)).
- Carbon Icons Copyright © IBM Corp., licensed under Apache License 2.0 (see [third-party-licenses/carbon-icons-ibm-Apache-2.0.txt](../third-party-licenses/carbon-icons-ibm-Apache-2.0.txt)).
- This is an **independent, unofficial** implementation and is not affiliated with or endorsed by IBM.

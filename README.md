# Features

- [x] Todo List with reminders
- [x] Daily Habit Tracking
- [x] Analytics with Habit Maps
- [x] Notification Reminders
- [x] Widgets


# Motivation 

There are plenty of todo list and habit tracker apps for android. Some have the features I love while some have good UI design.
While learning android I made this app for myself that brings together all the features that I like keeping everything simple. 
I eventually want to turn this app into a productivity hub with many social features like progress sharing in the form of beautiful cards.



Multi-module KMP project (4 modules):
- **androidApp** — Android app with `play` / `foss` product flavors + `release` / `beta` / `debug` build types; Rooms + Glance widgets + RevenueCat (play flavor only)
- **shared:ui** — Shared Compose Multiplatform UI (`commonMain` / `jvmMain` / `wasmJsMain`); Navigation 3, Koin DI, Reorderable, MaterialKolor, Calendar compose-multiplatform
- **shared:core** — Shared domain layer: models, repos (`TaskRepo`, `HabitRepo`), `expect/actual` interfaces (BiometricUtils, SettingsDatastore, AlarmScheduler, BillingHandler), theming, serialization
- **webDemo** — WasmJs + Jvm Desktop app; shares `shared:ui` + `shared:core`; Kotlin Browser Preloader plugin

## Features

- Todo lists with categories, reminders, reorderable drag-and-drop
- Habit tracking: daily/weekly schedules, streaks, calendar heatmaps, analytics (weekly breakdown, consistency stats, Boolean heatmaps)
- Notifications via `AlarmScheduler` expect/actual
- AppWidgets via Glance 1.2.0-rc01 (Material 3): habit overview, streak widget, weekly chart, all tasks
- Biometric auth, backup/export/import (FileKit), dynamic theming (Material 3 + MaterialKolor), dynamic colors, locale config

## Tech Stack

- **Kotlin 2.4.0** + **Compose Multiplatform 1.11.1** + **Material 3 1.11.0-alpha07** (Expressive APIs)
- **JetBrains Navigation 3 1.1.1**, **Koin 4.2.2** (annotations + compiler plugin), **Room 3.0.0-rc01** (KSP 2.3.9), **DataStore 1.2.1**
- **Kotlinx Datetime 0.8.0 / Serialization 1.11.0 / Coroutines 1.11.0**
- **AGP 9.2.1**, compileSdk/targetSdk 37, minSdk 29, Java 21
- **Spotless** + **Ktfmt 0.61** (Kotlin lang style), **KSP 2.3.9** for codegen
- Compiler flags: `-Xcontext-sensitive-resolution`, `-Xexpect-actual-classes`
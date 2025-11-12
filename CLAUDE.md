# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is an Android application built with Kotlin and Jetpack Compose. The project uses modern Android development practices with Material Design 3.

- **Package Name**: `com.example.prm392demo`
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Build System**: Gradle with Kotlin DSL

## Build Commands

### Building the Project
```bash
# Windows
gradlew.bat build

# Unix/Mac
./gradlew build
```

### Running the App
```bash
# Install debug build on connected device/emulator
gradlew.bat installDebug    # Windows
./gradlew installDebug      # Unix/Mac
```

### Testing
```bash
# Run unit tests
gradlew.bat test    # Windows
./gradlew test      # Unix/Mac

# Run instrumented tests (requires connected device/emulator)
gradlew.bat connectedAndroidTest    # Windows
./gradlew connectedAndroidTest      # Unix/Mac

# Run a specific test class
gradlew.bat test --tests com.example.prm392demo.ExampleUnitTest    # Windows
./gradlew test --tests com.example.prm392demo.ExampleUnitTest      # Unix/Mac
```

### Cleaning Build
```bash
gradlew.bat clean    # Windows
./gradlew clean      # Unix/Mac
```

### Linting
```bash
gradlew.bat lint    # Windows
./gradlew lint      # Unix/Mac
```

## Architecture

### Technology Stack
- **UI Framework**: Jetpack Compose with Material Design 3
- **Language**: Kotlin (JVM target 11)
- **Theme Support**: Dynamic color theming (Android 12+), dark/light themes

### Project Structure
- `app/src/main/java/com/example/prm392demo/`: Main source code
  - `MainActivity.kt`: Entry point activity using Compose
  - `ui/theme/`: Theme configuration including colors, typography, and Material 3 theme setup
- `app/src/test/`: Unit tests (JUnit)
- `app/src/androidTest/`: Instrumented tests (Espresso, Compose UI testing)

### Key Architectural Patterns
- **Single Activity Architecture**: Uses `MainActivity` as the sole entry point with Compose navigation
- **Material 3 Theming**: Centralized theme configuration in `ui/theme/Theme.kt` with support for:
  - System dark mode detection
  - Dynamic color extraction from wallpaper (Android 12+)
  - Custom light/dark color schemes
- **Compose-first**: All UI built with declarative Compose components

### Configuration Files
- `build.gradle.kts`: Root project configuration using version catalog pattern (`libs.plugins.*`)
- `app/build.gradle.kts`: App module configuration with Compose compiler plugin
- `settings.gradle.kts`: Repository management (Google, Maven Central)
- Version catalog is managed via `gradle/libs.versions.toml` (standard pattern)

## Development Notes

### Gradle Configuration
The project uses centralized dependency management through Gradle version catalogs. Plugin versions are referenced via `alias(libs.plugins.*)` pattern.

### Compose Previews
Use `@Preview` annotations on composables for visual development without running the app. Preview functions should be suffixed with "Preview" (e.g., `GreetingPreview`).

### Test Instrumentation
Instrumented tests use `androidx.test.runner.AndroidJUnitRunner` and require a connected device or emulator to run.

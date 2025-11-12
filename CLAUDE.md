# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a comprehensive Android application demonstrating features from the Deitel "Android: How to Program" book. The app includes 7 complete feature demonstrations built with modern Android development practices using Kotlin and Jetpack Compose.

**Based on**: "Android: How to Program" by Deitel (2014/2015) - adapted to modern Android development

- **Package Name**: `com.example.prm392demo`
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 36
- **Build System**: Gradle with Kotlin DSL

## Implemented Features

The app contains 7 feature demonstrations (Chapters 1-3, 5-8, excluding Chapter 4):

1. **Introduction to Android** (Chapter 1)
   - Hello World demonstration
   - Android platform fundamentals overview
   - Project structure explanation

2. **Welcome App** (Chapter 2)
   - Event handling with buttons and text inputs
   - Toast notifications
   - State management with Compose

3. **Tip Calculator** (Chapter 3)
   - Real-time calculations with live updates
   - Number formatting (currency)
   - Slider controls for tip percentage

4. **Flag Quiz** (Chapter 5)
   - Quiz game with random questions
   - Score tracking and progress indicator
   - Delayed feedback with animations
   - Results screen

5. **Cannon Game** (Chapter 6)
   - Canvas-based game rendering
   - Physics simulation (gravity, velocity, projectile motion)
   - Collision detection
   - Game loop running at 60 FPS
   - Interactive controls (angle slider)

6. **Doodle Drawing App** (Chapter 7)
   - Touch-based drawing with drag gestures
   - Multiple colors and brush sizes
   - Path rendering with Canvas
   - Real-time stroke preview

7. **Address Book** (Chapter 8)
   - Room database with SQLite
   - Full CRUD operations (Create, Read, Update, Delete)
   - MVVM architecture with ViewModel
   - Form validation
   - Material Design dialogs

**Note**: Chapter 4 (Twitter Searches) was skipped due to Twitter API authentication requirements.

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
- **Navigation**: Navigation Compose for screen navigation
- **Database**: Room with KSP for compile-time SQL validation
- **Architecture**: MVVM (Model-View-ViewModel) for database features
- **State Management**: Compose State and StateFlow
- **Theme Support**: Dynamic color theming (Android 12+), dark/light themes

### Dependencies
```kotlin
// Core Compose
- androidx.compose.material3
- androidx.compose.ui
- androidx.activity.compose

// Navigation
- androidx.navigation:navigation-compose:2.8.5

// Room Database
- androidx.room:room-runtime:2.6.1
- androidx.room:room-ktx:2.6.1
- KSP 2.0.21-1.0.27 (for Room annotation processing)

// ViewModel
- androidx.lifecycle:lifecycle-viewmodel-compose:2.8.7
- androidx.lifecycle:lifecycle-runtime-compose:2.8.7

// Material Icons Extended
- androidx.compose.material:material-icons-extended:1.7.6
```

### Project Structure
```
app/src/main/java/com/example/prm392demo/
├── MainActivity.kt                    # Single activity entry point
├── navigation/
│   ├── Screen.kt                      # Navigation routes
│   └── AppNavigation.kt               # NavHost setup
├── ui/
│   ├── screens/
│   │   ├── HomeScreen.kt              # Main menu with feature cards
│   │   ├── IntroductionScreen.kt     # Chapter 1: Hello World & basics
│   │   ├── WelcomeAppScreen.kt       # Chapter 2: Event handling
│   │   ├── TipCalculatorScreen.kt    # Chapter 3: Real-time calculations
│   │   ├── FlagQuizScreen.kt         # Chapter 5: Quiz game
│   │   ├── CannonGameScreen.kt       # Chapter 6: Physics game
│   │   ├── DoodleAppScreen.kt        # Chapter 7: Drawing app
│   │   └── AddressBookScreen.kt      # Chapter 8: Database CRUD
│   └── theme/
│       ├── Color.kt
│       ├── Theme.kt
│       └── Type.kt
├── data/
│   ├── Contact.kt                     # Room entity
│   ├── ContactDao.kt                  # Database access object
│   └── ContactDatabase.kt             # Room database
└── viewmodel/
    └── ContactViewModel.kt            # ViewModel for Address Book
```

### Key Architectural Patterns
- **Single Activity Architecture**: Uses `MainActivity` as the sole entry point with Navigation Compose
- **MVVM Pattern**: Used in Address Book feature with ViewModel and Room database
- **Declarative UI**: 100% Jetpack Compose (no XML layouts)
- **State Management**:
  - `remember` and `mutableStateOf` for local UI state
  - `StateFlow` for database operations
  - `LaunchedEffect` for coroutines and animations
- **Material 3 Theming**: Centralized theme configuration with support for:
  - System dark mode detection
  - Dynamic color extraction from wallpaper (Android 12+)
  - Custom light/dark color schemes
- **Navigation**: Type-safe navigation with sealed class routes

### Configuration Files
- `build.gradle.kts`: Root project configuration
- `app/build.gradle.kts`: App module with KSP plugin for Room
- `settings.gradle.kts`: Repository management (Google, Maven Central)
- `gradle/libs.versions.toml`: Version catalog (Kotlin 2.0.21, AGP 8.13.1)

## Development Notes

### Gradle Configuration
- The project uses centralized dependency management through Gradle version catalogs
- Plugin versions are referenced via `alias(libs.plugins.*)` pattern
- **KSP Version**: Must match Kotlin version (currently 2.0.21-1.0.27 for Kotlin 2.0.21)
- If Kotlin version is updated, KSP version must be updated accordingly

### Compose Previews
Use `@Preview` annotations on composables for visual development without running the app. Preview functions should be suffixed with "Preview" (e.g., `GreetingPreview`).

### Test Instrumentation
Instrumented tests use `androidx.test.runner.AndroidJUnitRunner` and require a connected device or emulator to run.

### Feature-Specific Notes

#### Cannon Game (Chapter 6)
- Uses realistic physics with gravity (0.5f acceleration per frame)
- Cannonballs follow parabolic trajectories
- Collision detection uses distance calculation (< 50 units)
- Game loop runs at ~60 FPS (16ms delay)
- Cannonballs spawn from barrel tip based on angle

#### Doodle App (Chapter 7)
- Uses `detectDragGestures` for touch input
- Real-time drawing with state trigger (`drawTrigger`) for recomposition
- Path objects are immutable, requiring state changes to trigger redraws
- Supports 8 colors and adjustable brush size (2-50dp)

#### Address Book (Chapter 8)
- Room database with coroutine support (room-ktx)
- ViewModel manages database operations on background threads
- StateFlow provides reactive UI updates
- Email validation uses Android's `Patterns.EMAIL_ADDRESS`

#### Flag Quiz (Chapter 5)
- Uses flag emojis (unicode) for simplicity
- Questions are shuffled on game start
- LaunchedEffect handles delayed feedback (1.5s)
- Progress tracked with LinearProgressIndicator

## Known Behaviors

1. **Cannon Game Physics**: Bullets fly in an arc due to gravity simulation - this is intentional for realistic physics
2. **Doodle App**: Drawing appears in real-time while dragging (fixed with `drawTrigger` state)
3. **Room Database**: First build may take longer due to KSP annotation processing
4. **Navigation**: Back button handled automatically by Navigation Compose

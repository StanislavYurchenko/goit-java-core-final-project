# Cities Game (Гра «Міста»)

A desktop implementation of the classic word game "Cities" in Ukrainian, built with Java 17 and the standard **Swing** GUI toolkit.

---

## Features & Game Rules

* **Player vs. Computer:** The player enters a city name, and the computer responds with an unused city from the dictionary starting with the last valid letter of the player's word.
* **Special Ending Letters:** If a city name ends with **`ь`**, **`и`**, or **`й`**, the next city must start with the preceding valid letter (e.g., *Київ* → *В*, *Суми* → *М*).
* **Smart Normalization & Original Formatting:** City names are normalized uniformly (`Locale.ROOT` and apostrophe unification `'`, `’`, `ʼ`) during validation while preserving original multi-word and hyphenated casing (e.g., *Івано-Франківськ*, *Біла Церква*) in the UI.
* **Live Score & Game State:** Tracks both player and computer scores in real time and enforces strict game-over state transitions. Enter **`здаюсь`** (give up) to end the round early.

---

## Project Architecture

The project follows a **package-by-feature** structure with clean separation between game logic, data loading, and the user interface:

```text
src/main
├── java/ua/goit
│   ├── AppLauncher.java              # Application entry point; handles startup errors & navigation
│   ├── game
│   │   ├── City.java                 # Record holding original display name and normalized key
│   │   ├── CityNameNormalizer.java   # Unified text normalization utility
│   │   ├── Game.java                 # Core game engine, state management, and AI logic
│   │   ├── MoveResult.java           # Immutable DTO transferring move outcome and scores
│   │   └── Result.java               # Enum representing possible move outcomes
│   ├── loader
│   │   ├── CitiesLoader.java         # Loads, validates, and deduplicates cities into an immutable map
│   │   └── CitiesLoadException.java  # Checked exception for dictionary loading failures
│   └── ui
│       ├── UiTheme.java              # Custom color palette, typography, and generated app icon
│       ├── WelcomeFrame.java         # Initial welcome screen with callback navigation
│       └── GameFrame.java            # Main gameplay screen with live score tracking
└── resources
    └── cities.txt                    # UTF-8 dictionary of Ukrainian city names
```

---

## Tech Stack

* **Java 17+** (record, switch expressions, Stream API)
* **Java Swing / AWT** (java.desktop) — Desktop GUI
* **Gradle** (Kotlin DSL) — Build automation and executable JAR packaging

---

## Build & Run

1. Build an Executable JAR

Run the following command in the project root directory:
```bash
./gradlew jar
```
(On Windows, use ```gradlew.bat jar```)

The packaged archive will be generated at ```build/libs/goit-java-core-final-project-1.0-SNAPSHOT.jar```(the prefix matches your root project folder name).

2. Run the Application

Launch the JAR file from the terminal or double-click it in your file manager:

```bash
java java -jar build/libs/goit-java-core-final-project-1.0-SNAPSHOT.jar
```
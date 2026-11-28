# Cities Game (Гра «Міста»)

A desktop implementation of the classic word game "Cities" in Ukrainian, built with Java and the standard **Swing** GUI toolkit.

---

## Features & Game Rules

* **Player vs. Computer:** The player enters a city name, and the computer responds with an unused city from the dictionary starting with the last valid letter of the player's word.
* **Special Ending Letters:** If a city name ends with **`ь`**, **`и`**, or **`й`**, the next city must start with the preceding valid letter (e.g., *Київ* → *В*, *Суми* → *М*).
* **Move Validation:** The engine verifies whether the entered city exists in the dictionary, has not been used yet, and starts with the expected letter.
* **Scoring & Game Over:** Each valid player move awards 1 point. Enter **`здаюсь`** (give up) to end the game early. Once a round ends in a win or loss, the game automatically resets for a new session.

---

## Project Architecture

The project follows a **package-by-feature** structure with clean separation between game logic, data loading, and the user interface:

```text
src/main
├── java/ua/goit
│   ├── AppLauncher.java          # Application entry point; launches UI on the EDT
│   ├── game
│   │   ├── Game.java             # Core game engine, move validation, and AI opponent logic
│   │   ├── MoveResult.java       # Immutable DTO (record) transferring move state to the UI
│   │   └── Result.java           # Enum representing possible move outcomes
│   ├── loader
│   │   └── CitiesLoader.java     # Utility class for loading and grouping cities from resources
│   └── ui
│       ├── WelcomeFrame.java     # Initial welcome window
│       └── GameFrame.java        # Main gameplay window
└── resources
    └── cities.txt                # UTF-8 dictionary of Ukrainian city names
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

The packaged archive will be generated at ```build/libs/Cities-1.0-SNAPSHOT.jar```(the prefix matches your root project folder name).

2. Run the Application

Launch the JAR file from the terminal or double-click it in your file manager:

```bash
java -jar build/libs/Cities-1.0-SNAPSHOT.jar
```
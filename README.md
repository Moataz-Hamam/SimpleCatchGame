# SimpleCatchGame 🎮

A simple catch game built with **libGDX** (Java game development framework)  
FH Joanneum Graz – Mobile Software Development Project

## 🎯 About the Game
A player-controlled catcher moves left and right to catch  
falling objects. Built as an introduction to game development  
with libGDX and Java OOP principles.

## 🛠️ Built With
- **Java** – game logic and OOP structure
- **libGDX** – cross-platform game development framework
- **Gradle** – dependency management

## 🚀 How to Run

**Desktop:**
```bash
./gradlew lwjgl3:run
```

**Build runnable JAR:**
```bash
./gradlew lwjgl3:jar
```
The JAR file will be at `lwjgl3/build/libs/`

## 📁 Project Structure
```
├── core/       # Main game logic (shared across platforms)
└── lwjgl3/     # Desktop launcher
```

## 📚 Course Info
- Institution: FH Joanneum Graz
- Program: BSc Mobile Software Development
- Concept: OOP, Game Loop, Rendering, LibGDX Lifecycle

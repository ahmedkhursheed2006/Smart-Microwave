# SmartMicrowave - Java SOLID & Design Patterns Demo

A modular, highly maintainable Java simulation of a Smart Microwave. This project is designed to demonstrate how **SOLID Principles** and **Design Patterns** can be used to create clean, extensible code that is easy to present and explain.

## 🚀 Key Features
- **Multiple Cooking Modes**: Defrost, Power Cooking (Strategy Pattern).
- **State-Aware Logic**: Responds differently based on whether the door is open or the timer is running (State Pattern).
- **Real-time Notifications**: Updates display and plays sounds without tight coupling (Observer Pattern).
- **Modular Architecture**: Easy to add new states or heating strategies.

## 🏗️ Design Patterns Used

### 1. State Pattern
Managed in the `com.smartmicrowave.state` package.
- **Why?**: The microwave's behavior depends on its current state (Idle, Cooking, DoorOpen). Using the State pattern eliminates complex `if-else` chains.
- **Classes**: `IMicrowaveState`, `IdleState`, `CookingState`, `DoorOpenState`.

### 2. Strategy Pattern
Managed in the `com.smartmicrowave.strategy` package.
- **Why?**: Different cooking modes (Defrost vs. Grill) have different heating algorithms. Strategy allows switching these at runtime.
- **Classes**: `ICookingStrategy`, `PowerCookingStrategy`, `DefrostStrategy`.

### 3. Observer Pattern
Managed in the `com.smartmicrowave.observer` package.
- **Why?**: The `Microwave` (Subject) shouldn't care how the UI or Sound (Observers) are implemented. It just notifies them when something changes.
- **Classes**: `IObserver`, `Display`, `Beeper`.

## 🛠️ SOLID Principles Applied

- **S (Single Responsibility)**: Each state class handles only the logic for that state. The `Beeper` only handles sound.
- **O (Open/Closed)**: You can add a `GrillStrategy` without modifying the core `Microwave` class.
- **L (Liskov Substitution)**: All strategies and states are interchangeable via their respective interfaces.
- **I (Interface Segregation)**: Small, focused interfaces like `IObserver` ensure components only implement what they need.
- **D (Dependency Inversion)**: The `Microwave` class depends on the `IMicrowaveState` and `ICookingStrategy` interfaces, not concrete implementations.

## 📂 Project Structure
```text
src/
└── com/smartmicrowave/
    ├── App.java (Main Entry)
    ├── core/
    │   └── Microwave.java (Context / Subject)
    ├── observer/
    │   ├── IObserver.java
    │   ├── Display.java
    │   └── Beeper.java
    ├── state/
    │   ├── IMicrowaveState.java
    │   ├── IdleState.java
    │   ├── CookingState.java
    │   └── DoorOpenState.java
    └── strategy/
        ├── ICookingStrategy.java
        ├── PowerCookingStrategy.java
        └── DefrostStrategy.java
```

## 🔨 How to Run
1. Navigate to the `src` directory.
2. Compile all files: `javac com/smartmicrowave/*.java com/smartmicrowave/**/*.java`
3. Run the application: `java com.smartmicrowave.App`

## 💬 Developer Comments
The project uses a simplified "Tick" system to simulate the passage of time. In a real-world scenario, this would be replaced by a hardware timer interrupt or a multi-threaded timer.

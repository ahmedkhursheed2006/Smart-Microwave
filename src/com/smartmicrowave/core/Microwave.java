package com.smartmicrowave.core;

import com.smartmicrowave.state.*;
import com.smartmicrowave.strategy.*;
import com.smartmicrowave.observer.*;
import java.util.ArrayList;
import java.util.List;

/**
 * The Context class in State pattern and Subject in Observer pattern.
 * Adheres to SOLID: Dependency Inversion by depending on interfaces.
 */
public class Microwave {
    private IMicrowaveState currentState;
    private ICookingStrategy currentStrategy;
    private int timeRemaining;
    private final List<IObserver> observers = new ArrayList<>();

    // States are initialized and held here
    private final IMicrowaveState idleState;
    private final IMicrowaveState cookingState;
    private final IMicrowaveState doorOpenState;

    public Microwave() {
        // Concrete state initialization
        idleState = new IdleState(this);
        cookingState = new CookingState(this);
        doorOpenState = new DoorOpenState(this);

        // Default setup
        this.currentState = idleState;
        this.currentStrategy = new PowerCookingStrategy(1.0); // Default full power
        this.timeRemaining = 0;
    }

    // --- State Management ---
    public void setState(IMicrowaveState state) {
        this.currentState = state;
    }

    public IMicrowaveState getIdleState() { return idleState; }
    public IMicrowaveState getCookingState() { return cookingState; }
    public IMicrowaveState getDoorOpenState() { return doorOpenState; }

    // --- Strategy Management ---
    public void setStrategy(ICookingStrategy strategy) {
        if (!(currentState instanceof CookingState)) {
            this.currentStrategy = strategy;
            notifyObservers("Strategy changed to: " + strategy.getName(), timeRemaining);
        } else {
            System.out.println("[ERROR] Cannot change strategy while cooking!");
        }
    }

    // --- Observer Logic ---
    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String status, int time) {
        for (IObserver observer : observers) {
            observer.update(status, time);
        }
    }

    // --- Actions (Delegated to Current State) ---
    public void pressStart() { currentState.pressStart(); }
    public void pressStop() { currentState.pressStop(); }
    public void openDoor() { currentState.openDoor(); }
    public void closeDoor() { currentState.closeDoor(); }
    public void tick() { currentState.tick(); }

    // --- Data Accessors ---
    public int getTimeRemaining() { return timeRemaining; }
    public void setTimeRemaining(int timeRemaining) { this.timeRemaining = timeRemaining; }
    public ICookingStrategy getCurrentStrategy() { return currentStrategy; }
}

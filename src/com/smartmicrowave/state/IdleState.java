package com.smartmicrowave.state;

import com.smartmicrowave.core.Microwave;

/**
 * Microwave is waiting for input or starting.
 * SOLID: Single Responsibility - handles idle logic.
 */
public class IdleState implements IMicrowaveState {
    private final Microwave context;

    public IdleState(Microwave context) {
        this.context = context;
    }

    @Override
    public void pressStart() {
        if (context.getTimeRemaining() > 0) {
            System.out.println("[STATE] Starting microwave...");
            context.setState(context.getCookingState());
            context.notifyObservers("Cooking Started", context.getTimeRemaining());
        } else {
            // Quick start logic: Add 30 seconds if time is zero
            context.setTimeRemaining(30);
            System.out.println("[STATE] Quick Start: Added 30s.");
            context.setState(context.getCookingState());
            context.notifyObservers("Quick Start (30s)", context.getTimeRemaining());
        }
    }

    @Override
    public void pressStop() {
        System.out.println("[STATE] Already idle. Clearing time.");
        context.setTimeRemaining(0);
        context.notifyObservers("Time Cleared", 0);
    }

    @Override
    public void openDoor() {
        System.out.println("[STATE] Door opened.");
        context.setState(context.getDoorOpenState());
        context.notifyObservers("Door Open", context.getTimeRemaining());
    }

    @Override
    public void closeDoor() {
        System.out.println("[STATE] Door is already closed.");
    }

    @Override
    public void tick() {
        // No ticking in idle
    }
}

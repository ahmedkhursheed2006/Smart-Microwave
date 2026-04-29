package com.smartmicrowave.state;

import com.smartmicrowave.core.Microwave;

/**
 * Microwave cannot start while door is open.
 * Safety protocol implementation.
 */
public class DoorOpenState implements IMicrowaveState {
    private final Microwave context;

    public DoorOpenState(Microwave context) {
        this.context = context;
    }

    @Override
    public void pressStart() {
        System.out.println("[ERROR] Cannot start while door is open.");
        context.notifyObservers("CANNOT START (DOOR OPEN)", context.getTimeRemaining());
    }

    @Override
    public void pressStop() {
        System.out.println("[STATE] Clearing time while door is open.");
        context.setTimeRemaining(0);
        context.notifyObservers("Time Cleared", 0);
    }

    @Override
    public void openDoor() {
        // Already open
    }

    @Override
    public void closeDoor() {
        System.out.println("[STATE] Door closed.");
        context.setState(context.getIdleState());
        context.notifyObservers("Ready", context.getTimeRemaining());
    }

    @Override
    public void tick() {
        // No ticking while door is open
    }
}

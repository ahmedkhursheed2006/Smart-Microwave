package com.smartmicrowave.state;

import com.smartmicrowave.core.Microwave;

/**
 * Microwave is currently heating food.
 * SOLID: Single Responsibility - handles active cooking logic.
 */
public class CookingState implements IMicrowaveState {
    private final Microwave context;

    public CookingState(Microwave context) {
        this.context = context;
    }

    @Override
    public void pressStart() {
        // Add 30 seconds to ongoing timer
        context.setTimeRemaining(context.getTimeRemaining() + 30);
        System.out.println("[STATE] Added 30s. New time: " + context.getTimeRemaining());
    }

    @Override
    public void pressStop() {
        System.out.println("[STATE] Cooking paused.");
        context.setState(context.getIdleState());
        context.notifyObservers("Paused", context.getTimeRemaining());
    }

    @Override
    public void openDoor() {
        System.out.println("[STATE] Emergency Stop: Door opened while cooking!");
        context.setState(context.getDoorOpenState());
        context.notifyObservers("Interrupted (Door Open)", context.getTimeRemaining());
    }

    @Override
    public void closeDoor() {
        // Already closed
    }

    @Override
    public void tick() {
        if (context.getTimeRemaining() > 0) {
            context.setTimeRemaining(context.getTimeRemaining() - 1);
            context.getCurrentStrategy().cook(1);
            context.notifyObservers("Cooking...", context.getTimeRemaining());
        }

        if (context.getTimeRemaining() <= 0) {
            System.out.println("[STATE] Cooking finished!");
            context.setState(context.getIdleState());
            context.notifyObservers("FINISHED", 0);
        }
    }
}

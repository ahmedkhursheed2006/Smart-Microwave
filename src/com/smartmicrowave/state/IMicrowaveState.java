package com.smartmicrowave.state;

/**
 * Interface representing the state of the Microwave.
 * Implements State pattern (SOLID: Single Responsibility).
 */
public interface IMicrowaveState {
    void pressStart();
    void pressStop();
    void openDoor();
    void closeDoor();
    void tick();
}

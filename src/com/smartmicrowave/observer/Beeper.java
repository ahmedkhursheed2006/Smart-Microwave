package com.smartmicrowave.observer;

/**
 * Concrete observer for sound notifications.
 */
public class Beeper implements IObserver {
    @Override
    public void update(String status, int timeRemaining) {
        if ("FINISHED".equals(status)) {
            System.out.println("  [BEEPER] *BEEP* *BEEP* *BEEP*! Your food is ready!");
        } else if (status.contains("CANNOT START")) {
            System.out.println("  [BEEPER] *WRONG*! Please close the door.");
        }
    }
}

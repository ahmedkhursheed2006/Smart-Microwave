package com.smartmicrowave.observer;

/**
 * Concrete observer for the UI display.
 * Adheres to SOLID: Liskov Substitution (can use any IObserver).
 */
public class Display implements IObserver {
    @Override
    public void update(String status, int timeRemaining) {
        String timeStr = String.format("%02d:%02d", timeRemaining / 60, timeRemaining % 60);
        System.out.println("  [DISPLAY] Status: " + status + " | Time: " + timeStr);
    }
}

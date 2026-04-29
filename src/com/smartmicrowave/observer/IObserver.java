package com.smartmicrowave.observer;

/**
 * Interface for components that need to be notified about Microwave updates.
 * Implements the Observer design pattern (SOLID: Interface Segregation).
 */
public interface IObserver {
    void update(String status, int timeRemaining);
}

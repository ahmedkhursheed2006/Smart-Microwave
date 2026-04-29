package com.smartmicrowave.strategy;

/**
 * Strategy interface for different cooking modes.
 * Implements Strategy pattern (SOLID: Open/Closed Principle).
 */
public interface ICookingStrategy {
    String getName();
    void cook(int seconds);
    double getPowerLevel();
}

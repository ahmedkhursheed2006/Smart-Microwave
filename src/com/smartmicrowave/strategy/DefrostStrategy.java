package com.smartmicrowave.strategy;

/**
 * Concrete implementation for defrosting.
 * Uses lower power and specialized heating patterns.
 */
public class DefrostStrategy implements ICookingStrategy {
    @Override
    public String getName() {
        return "Defrost Mode";
    }

    @Override
    public void cook(int seconds) {
        System.out.println("[DEFROST] Gentle heating cycles to preserve food texture.");
    }

    @Override
    public double getPowerLevel() {
        return 0.3; // Always 30% for defrost
    }
}

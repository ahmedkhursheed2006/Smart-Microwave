package com.smartmicrowave.strategy;

/**
 * Concrete implementation for normal cooking.
 * Demonstrates Open/Closed Principle (can add more strategies without changing Microwave).
 */
public class PowerCookingStrategy implements ICookingStrategy {
    private final double powerLevel;

    public PowerCookingStrategy(double powerLevel) {
        this.powerLevel = powerLevel;
    }

    @Override
    public String getName() {
        return "Normal Cooking (Power: " + (powerLevel * 100) + "%)";
    }

    @Override
    public void cook(int seconds) {
        // Implementation detail: Logic for magnetron pulses based on powerLevel
        System.out.println("[HEATING] Magnetron active at " + (powerLevel * 100) + "% power.");
    }

    @Override
    public double getPowerLevel() {
        return powerLevel;
    }
}

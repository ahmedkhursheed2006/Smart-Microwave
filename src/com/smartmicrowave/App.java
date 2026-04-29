package com.smartmicrowave;

import com.smartmicrowave.core.Microwave;
import com.smartmicrowave.observer.Beeper;
import com.smartmicrowave.observer.Display;
import com.smartmicrowave.strategy.DefrostStrategy;
import com.smartmicrowave.strategy.PowerCookingStrategy;

/**
 * Main Application to demonstrate the Smart Microwave.
 * This showcases the interaction between State, Strategy, and Observer patterns.
 */
public class App {
    public static void main(String[] args) {
        System.out.println("=== Welcome to SmartMicrowave v1.0 ===");
        
        // 1. Initialize Microwave (Subject)
        Microwave microwave = new Microwave();

        // 2. Attach Observers
        microwave.addObserver(new Display());
        microwave.addObserver(new Beeper());

        // 3. Scenario 1: Quick Start (30s)
        System.out.println("\n--- Scenario 1: Quick Start ---");
        microwave.pressStart();
        runSimulation(microwave, 5); // Simulate 5 seconds of ticking

        // 4. Scenario 2: Change Strategy to Defrost and Start
        System.out.println("\n--- Scenario 2: Defrosting ---");
        microwave.pressStop(); // Pause/Reset
        microwave.setStrategy(new DefrostStrategy());
        microwave.setTimeRemaining(60); // Set time to 1 minute
        microwave.pressStart();
        runSimulation(microwave, 3);

        // 5. Scenario 3: Open Door while cooking
        System.out.println("\n--- Scenario 3: Open Door While Cooking ---");
        microwave.openDoor();
        microwave.pressStart(); // Should fail
        microwave.closeDoor();
        microwave.pressStart(); // Should resume
        runSimulation(microwave, 2);

        // 6. Scenario 4: Cooking until finish
        System.out.println("\n--- Scenario 4: Finishing Cooking ---");
        microwave.setTimeRemaining(3); // Set short time to see finish
        runSimulation(microwave, 5);

        System.out.println("\n=== Demonstration Complete ===");
    }

    /**
     * Helper to simulate time passage.
     */
    private static void runSimulation(Microwave microwave, int ticks) {
        for (int i = 0; i < ticks; i++) {
            microwave.tick();
            try {
                Thread.sleep(100); // 100ms instead of 1000ms for faster demo
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

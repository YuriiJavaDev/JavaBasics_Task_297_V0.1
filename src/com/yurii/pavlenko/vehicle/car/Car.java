package com.yurii.pavlenko.vehicle.car;

import com.yurii.pavlenko.vehicle.Vehicle;

/**
 * Specialized class representing a car, extending Vehicle capabilities.
 */
public class Car extends Vehicle {

    /**
     * Unique behavior specific only to cars.
     */
    public void beep() {
        System.out.println("Car honks: Beep beep!");
    }
}
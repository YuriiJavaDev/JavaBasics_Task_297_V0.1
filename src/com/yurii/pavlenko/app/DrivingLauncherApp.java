package com.yurii.pavlenko.app;

import com.yurii.pavlenko.vehicle.car.Car;

/**
 * Entry point for demonstrating the driving school simulation.
 */
public class DrivingLauncherApp {

    public static void main(String[] args) {
        // Instantiate the specialized Car object
        Car car = new Car();

        // Invoke the inherited method from Vehicle
        car.move();

        // Invoke the specific method from Car
        car.beep();
    }
}
# Driving School Simulator: Extended Behavior (JavaBasics_Task_297_V0.1)

## 📖 Description
In modular software design, specialized objects often possess unique capabilities that their general counterparts do not. This project demonstrates **Functional Extension** through inheritance. The `Vehicle` superclass defines the essential `move()` behavior, while the `Car` subclass "extends" this by introducing a `beep()` method. This architecture proves that a subclass is a specialized version of its parent, inheriting existing logic while offering additional features specific to its role.

## 📋 Requirements Compliance
- **Base Functionality**: Implemented a generic `move()` method in the `Vehicle` class.
- **Subclass Specialization**: Added a unique `beep()` method to the `Car` class.
- **Inheritance Chain**: Verified that a `Car` instance can access both its own methods and those of its parent.
- **Professional Structure**: Organized the code into `vehicle` and `app` packages to reflect industry standards.

## 🚀 Architectural Stack
- Java 8+ (Inheritance, Method Extension, Class Hierarchies)

## 🏗️ Implementation Details
- **Vehicle**: The root class providing the motion foundation.
- **Car**: The derived class adding specialized sound signaling.
- **DrivingLauncherApp**: The entry point for the simulation.

## 📋 Expected result
```text
Vehicle is moving.
Car honks: Beep beep!
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_297/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 ├── app/
    │                 │   └── DrivingLauncherApp.java
    │                 └── vehicle/
    │                     ├── car/
    │                     │   └── Car.java
    │                     └── Vehicle.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import com.yurii.pavlenko.vehicle.car.Car;

public class DrivingLauncherApp {

    public static void main(String[] args) {

        Car car = new Car();
        car.move();
        car.beep();
    }
}
```
```java
package com.yurii.pavlenko.vehicle;

public class Vehicle {

    public void move() {
        System.out.println("Vehicle is moving.");
    }
}
```
```java
package com.yurii.pavlenko.vehicle.car;

import com.yurii.pavlenko.vehicle.Vehicle;

public class Car extends Vehicle {

    public void beep() {
        System.out.println("Car honks: Beep beep!");
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)

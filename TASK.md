### You're developing a simulator for a virtual driving school where vehicles can move and honk.

#### - Create a base class, Vehicle, with a void move() method that displays "Vehicle is moving."

#### - Now create a subclass, Car, that inherits from Vehicle. A car, in addition to moving, has another important function: honking its horn. Add a new void beep() method to the Car class that displays "Car honking: Beep beep!"

#### - In your main method, create a Car object. Then demonstrate its capabilities by calling first the move() method and then the beep() method. Your program should display:

```
Vehicle is moving.
Car honks: Beep beep!
```

```java
public class DrivingLauncherApp {
    public static void main(String[] args) {
        // Create a Car class object
        Car car = new Car();

        // Demonstrate the capabilities: first move, then beep
        car.move();
        car.beep();
    }
}
```

## Creating a class hierarchy: real-life examples

### 1. What is a class hierarchy?

In programming (and elsewhere), a hierarchy is a tree-like structure where we have "general" entities at the top of the tree (base classes), and more specific entities (subclasses) below them. In Java, a class hierarchy is built using inheritance: each subclass can itself be a parent for other subclasses, and so on.

Analogy:

- Animal is a general class.
- Mammal is a special case of animal.
- Dog is a special case of mammal.
- But the specific "Ball" is an object of the Dog class.

**In code, it looks like this:**

```java
class Animal { }
    class Mammal extends Animal { }
    class Dog extends Mammal { }
```

A class hierarchy allows you to describe common properties and behavior "at the top" and detail "at the bottom." This makes your code more logical and eliminates duplication.

#### Hierarchy Diagram

```
    Animal
    ├── Mammal
    │    ├── Dog
    │    └── Cat
    └── Bird
        └── Sparrow
```

### 2. How to Build a Hierarchy: Logic and Practice

**Defining the General and the Specific**

The main rule: a base class should contain what is common to all its descendants. But everything unique is moved to subclasses.

**Example:**

- All animals can breathe and eat, so the **breathe()** and **eat()** methods should be in the **Animal** class.
- Only birds can fly, so the **fly()** method will be in the **Bird** class, not in **Animal**.
- Only dogs can bark, so the **bark()** method will be in the **Dog** class.

#### Example: Animals

```java
// Base class
class Animal {
String name;

    Animal(String name) {
    this.name = name;
    }

    void eat() {
    System.out.println(name + " eats.");
    }

    void makeSound() {
    System.out.println(name + " makes a sound.");
    }
}

// Subclass: Mammal
class Mammal extends Animal {
    Mammal(String name) {
    super(name);
    }
    
    void feedMilk() {
    System.out.println(name + "feeds babies with milk.");
    }
}

// Subclass: Dog
class Dog extends Mammal {
    Dog(String name) {
    super(name);
    }
    
    @Override
    void makeSound() {
    System.out.println(name + "barks: Woof-woof!");
    }
    
    void wagTail() {
    System.out.println(name + "wags tail.");
    }
}

// Subclass: Cat
class Cat extends Mammal {
    Cat(String name) {
    super(name);
    }
    
    @Override
    void makeSound() {
    System.out.println(name + " meows: Meow!");
    }
    
    void purr() {
    System.out.println(name + " purrs.");
    }
}

// Subclass: Bird
class Bird extends Animal {
    Bird(String name) {
    super(name);
    }
    
    void fly() {
    System.out.println(name + " flies.");
    }
    
    @Override
    void makeSound() {
    System.out.println(name + " chirps: Chirp-chirp!");
    }
}
```

**Call in main:**

```java
public class ZooDemo {
    public static void main(String[] args) {
    Dog sharik = new Dog("Sharik");
    Cat murka = new Cat("Murka");
    Bird sparrow = new Bird("Sparrow");
    
    sharik.eat(); // Sharik eats.
    sharik.makeSound(); // Sharik barks: Woof-woof!
    sharik.feedMilk(); // Sharik feeds her babies with milk.
    sharik.wagTail(); // Sharik wags her tail.
    
    murka.eat(); // Murka eats.
    murka.makeSound(); // Murka meows: Meow!
    murka.feedMilk(); // Murka feeds her babies with milk.
    murka.purr(); // Murka purrs.
    
    sparrow.eat(); // Sparrow eats.
    sparrow.makeSound(); // Sparrow chirps: Chirp-chirp!
    sparrow.fly(); // The sparrow flies.
    }
}
```

#### Visualization: Class Tree

| **Class** | **Parent** | **Features** |
| --- | --- | --- |
| `Animal` | `Object` | name, eat(), makeSound() |
| `Mammal` | `Animal` | feedMilk() |
| `Dog` | `Mammal` | makeSound(), wagTail() |
| `Cat` | `Mammal` | makeSound(), purr() |
| `Bird` | `Animal` | fly(), makeSound() |

### 3. More Real-World Examples

#### Geometric Shapes

**Class hierarchies are great for modeling geometry.**

```java
// Base class
class Shape {
    void draw() {
    System.out.println("Drawing a shape.");
    }
}

// Circle
class Circle extends Shape {
    double radius;
    
    Circle(double radius) {
    this.radius = radius;
    }
    
    @Override
    void draw() {
    System.out.println("Drawing a circle with radius " + radius);
    }
}
// Rectangle
class Rectangle extends Shape {
    double width, height;
    
    Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
    }
    
    @Override
    void draw() {
    System.out.println("Drawing a rectangle " + width + "x" + height);
    }
}
```

**Usage:**

```java
public class ShapeDemo {
    public static void main(String[] args) {
    Shape s1 = new Circle(5);
    Shape s2 = new Rectangle(3, 4);
    
    s1.draw(); // Draw a circle with a radius of 5.0
    s2.draw(); // Draw a rectangle 3.0x4.0
    }
}
```

#### Vehicles

```java
class Vehicle {
    void move() {
    System.out.println("The vehicle is moving.");
    }
}

class Car extends Vehicle {
    @Override
    void move() {
    System.out.println("The car is driving along the road.");
    }
}

class Bicycle extends Vehicle {
    @Override
    void move() {
    System.out.println("The cyclist is pedaling.");
    }
}
```

**main:**

```java
    Vehicle v1 = new Car();
    Vehicle v2 = new Bicycle();
    
    v1.move(); // The car is driving along the road.
    v2.move(); // The cyclist is pedaling.
```

#### Users

```java
class User {
String username;
    User(String username) {
        this.username = username;
    }
    void login() {
        System.out.println(username + " logged in.");
    }
}

class Admin extends User {
    Admin(String username) {
        super(username);
    }
    void deleteUser(String user) {
    System.out.println(username + " deleted user " + user);
    }
}

class Customer extends User {
    Customer(String username) {
        super(username);
    }
    void buy() {
        System.out.println(username + " made a purchase.");
    }
}
```

### 4. Useful nuances

**Don't overuse inheritance.** Inheritance is a tool for "**is-a**" relationships. If you want to say "A cat is an Animal," use inheritance. If you want to say "A cat has a Tail," use composition (**has-a**).

**Bad**:

```java
class Engine { /* ... */ }
class Car extends Engine { /* Is a car an engine? No, it's a composition! */ }
```

**Good**:

```java
class Car {
Engine engine; // A car contains an engine
}
```

**Don't make hierarchies too deep.** The more levels, the more difficult it is to maintain and understand the code. Typically, 2-3 levels is the maximum for most tasks.

**Don't make hierarchies too flat.** If you have 20 classes, all inheriting directly from a single base class, it might be worth rethinking the architecture.

**Inheritance "for the sake of convenience."** Sometimes you want to "steal" methods or fields without thinking about the logic. This is the path to chaos! If class A and class B aren't logically related, don't make class B extend A just for the sake of a couple of methods.

**Violation of the Liskov Substitution Principle.** If a subclass can't be used in place of its parent without causing surprises, the hierarchy is incorrect.

**Duplicate Code.** If you find yourself thinking, "Oh, this method is copied from class to class," it might be time to move it to a base class.

### 5. Common Mistakes in Building Class Hierarchies

**Mistake #1: Inheritance Without "Is-a" Logic.**

If you use inheritance only for access to methods or fields, and not because the subclass truly "is" the parent, your code will quickly become a mess. For example, "Car inherits Engine" isn't **is-a**, it's **has-a**.

**Mistake #2: Ignoring the Unique Features of a Subclass.**

If all your subclasses look the same and don't add anything new, perhaps a hierarchy isn't necessary—use a single class.

**Mistake #3: Duplicating Code in Subclasses.**

If you're copying the same implementation across multiple subclasses, consider moving it to a parent class.

**Mistake #4: Having an Overly Complex or Deep Hierarchy.**

Multi-level hierarchies are difficult to maintain and test. The simpler, the better!

**Mistake #5: Overriding Methods Without the @Override Annotation.**

Without the annotation, it's easy to make a mistake in the method signature, in which case the method won't be overridden but will be considered new. Always use @Override!

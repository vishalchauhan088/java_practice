/*
TASK: Learn and practice upcasting and downcasting in Java

LEARNING OBJECTIVES:
- Understand what upcasting and downcasting are
- Learn about implicit vs explicit casting
- Practice safe downcasting with instanceof
- Understand casting with interfaces
- Learn about casting edge cases and ClassCastException

EXERCISES TO COMPLETE:
1. Practice upcasting (implicit casting)
2. Practice downcasting (explicit casting)
3. Use instanceof for safe downcasting
4. Handle ClassCastException
5. Work with casting and interfaces

HINT: Upcasting is always safe, downcasting requires explicit cast and can fail!
*/

public class UpcastingDowncasting {
    public static void main(String[] args) {
        // Basic upcasting and downcasting examples
        System.out.println("=== Basic Upcasting and Downcasting Examples ===");
        
        // Upcasting (implicit - always safe)
        Animal animal = new Dog("Buddy", "Golden Retriever"); // Upcasting
        System.out.println("Upcasted animal: " + animal.getClass().getSimpleName());
        animal.makeSound(); // Calls Dog's makeSound() due to polymorphism
        
        // Downcasting (explicit - can fail)
        if (animal instanceof Dog) {
            Dog dog = (Dog) animal; // Downcasting
            System.out.println("Downcasted to Dog: " + dog.breed);
            dog.makeSound();
        }
        
        // TODO: YOUR TURN! Add your own upcasting/downcasting practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Basic upcasting scenarios
        // System.out.println("=== Basic Upcasting Scenarios ===");
        // 
        // class Vehicle {
        //     String brand;
        //     
        //     Vehicle(String brand) {
        //         this.brand = brand;
        //     }
        //     
        //     void start() {
        //         System.out.println(brand + " vehicle starting");
        //     }
        // }
        // 
        // class Car extends Vehicle {
        //     String model;
        //     
        //     Car(String brand, String model) {
        //         super(brand);
        //         this.model = model;
        //     }
        //     
        //     @Override
        //     void start() {
        //         System.out.println(brand + " " + model + " car starting");
        //     }
        //     
        //     void honk() {
        //         System.out.println("Honk! Honk!");
        //     }
        // }
        // 
        // class Motorcycle extends Vehicle {
        //     int engineCC;
        //     
        //     Motorcycle(String brand, int engineCC) {
        //         super(brand);
        //         this.engineCC = engineCC;
        //     }
        //     
        //     @Override
        //     void start() {
        //         System.out.println(brand + " motorcycle (" + engineCC + "cc) starting");
        //     }
        //     
        //     void wheelie() {
        //         System.out.println("Doing a wheelie!");
        //     }
        // }
        // 
        // // Upcasting examples
        // Vehicle vehicle1 = new Car("Toyota", "Camry"); // Upcasting
        // Vehicle vehicle2 = new Motorcycle("Honda", 150); // Upcasting
        // 
        // System.out.println("Vehicle1 type: " + vehicle1.getClass().getSimpleName());
        // System.out.println("Vehicle2 type: " + vehicle2.getClass().getSimpleName());
        // 
        // vehicle1.start(); // Polymorphic call
        // vehicle2.start(); // Polymorphic call
        
        // Task 2: Basic downcasting scenarios
        // System.out.println("\n=== Basic Downcasting Scenarios ===");
        // 
        // // Safe downcasting with instanceof
        // if (vehicle1 instanceof Car) {
        //     Car car = (Car) vehicle1; // Downcasting
        //     car.honk(); // Can now call Car-specific method
        //     System.out.println("Car model: " + car.model);
        // }
        // 
        // if (vehicle2 instanceof Motorcycle) {
        //     Motorcycle motorcycle = (Motorcycle) vehicle2; // Downcasting
        //     motorcycle.wheelie(); // Can now call Motorcycle-specific method
        //     System.out.println("Motorcycle engine: " + motorcycle.engineCC + "cc");
        // }
        // 
        // // Unsafe downcasting (will cause ClassCastException)
        // try {
        //     Car car = (Car) vehicle2; // This will fail!
        //     car.honk();
        // } catch (ClassCastException e) {
        //     System.out.println("ClassCastException caught: " + e.getMessage());
        // }
        
        // Task 3: Downcasting with instanceof patterns
        // System.out.println("\n=== Downcasting with instanceof Patterns ===");
        // 
        // Vehicle[] vehicles = {
        //     new Car("BMW", "X5"),
        //     new Motorcycle("Yamaha", 250),
        //     new Car("Audi", "A4"),
        //     new Motorcycle("Kawasaki", 600)
        // };
        // 
        // for (Vehicle vehicle : vehicles) {
        //     vehicle.start();
        //     
        //     // Pattern matching with instanceof (Java 16+)
        //     if (vehicle instanceof Car car) {
        //         car.honk();
        //         System.out.println("Car model: " + car.model);
        //     } else if (vehicle instanceof Motorcycle motorcycle) {
        //         motorcycle.wheelie();
        //         System.out.println("Motorcycle engine: " + motorcycle.engineCC + "cc");
        //     }
        //     System.out.println("---");
        // }
        
        // Task 4: Casting with interfaces
        // System.out.println("\n=== Casting with Interfaces ===");
        // 
        // interface Flyable {
        //     void fly();
        // }
        // 
        // interface Swimmable {
        //     void swim();
        // }
        // 
        // class Bird implements Flyable {
        //     String species;
        //     
        //     Bird(String species) {
        //         this.species = species;
        //     }
        //     
        //     @Override
        //     public void fly() {
        //         System.out.println(species + " is flying");
        //     }
        // }
        // 
        // class Duck implements Flyable, Swimmable {
        //     String name;
        //     
        //     Duck(String name) {
        //         this.name = name;
        //     }
        //     
        //     @Override
        //     public void fly() {
        //         System.out.println(name + " duck is flying");
        //     }
        //     
        //     @Override
        //     public void swim() {
        //         System.out.println(name + " duck is swimming");
        //     }
        // }
        // 
        // class Fish implements Swimmable {
        //     String type;
        //     
        //     Fish(String type) {
        //         this.type = type;
        //     }
        //     
        //     @Override
        //     public void swim() {
        //         System.out.println(type + " fish is swimming");
        //     }
        // }
        // 
        // // Upcasting to interfaces
        // Flyable flyable1 = new Bird("Eagle");
        // Flyable flyable2 = new Duck("Donald");
        // Swimmable swimmable1 = new Duck("Donald");
        // Swimmable swimmable2 = new Fish("Salmon");
        // 
        // flyable1.fly();
        // flyable2.fly();
        // swimmable1.swim();
        // swimmable2.swim();
        // 
        // // Downcasting from interfaces
        // if (flyable2 instanceof Duck duck) {
        //     duck.swim(); // Can call both fly() and swim()
        //     System.out.println("Duck name: " + duck.name);
        // }
        // 
        // if (swimmable1 instanceof Duck duck) {
        //     duck.fly(); // Can call both fly() and swim()
        //     System.out.println("Duck name: " + duck.name);
        // }
        
        // Task 5: Casting with abstract classes
        // System.out.println("\n=== Casting with Abstract Classes ===");
        // 
        // abstract class Shape {
        //     String color;
        //     
        //     Shape(String color) {
        //         this.color = color;
        //     }
        //     
        //     abstract double getArea();
        //     
        //     void displayColor() {
        //         System.out.println("Color: " + color);
        //     }
        // }
        // 
        // class Circle extends Shape {
        //     double radius;
        //     
        //     Circle(String color, double radius) {
        //         super(color);
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     double getArea() {
        //         return Math.PI * radius * radius;
        //     }
        //     
        //     void displayRadius() {
        //         System.out.println("Radius: " + radius);
        //     }
        // }
        // 
        // class Rectangle extends Shape {
        //     double width, height;
        //     
        //     Rectangle(String color, double width, double height) {
        //         super(color);
        //         this.width = width;
        //         this.height = height;
        //     }
        //     
        //     @Override
        //     double getArea() {
        //         return width * height;
        //     }
        //     
        //     void displayDimensions() {
        //         System.out.println("Width: " + width + ", Height: " + height);
        //     }
        // }
        // 
        // // Upcasting to abstract class
        // Shape shape1 = new Circle("Red", 5.0);
        // Shape shape2 = new Rectangle("Blue", 4.0, 6.0);
        // 
        // shape1.displayColor();
        // System.out.println("Area: " + shape1.getArea());
        // 
        // shape2.displayColor();
        // System.out.println("Area: " + shape2.getArea());
        // 
        // // Downcasting to concrete classes
        // if (shape1 instanceof Circle circle) {
        //     circle.displayRadius();
        // }
        // 
        // if (shape2 instanceof Rectangle rectangle) {
        //     rectangle.displayDimensions();
        // }
        
        // Task 6: Casting with generics
        // System.out.println("\n=== Casting with Generics ===");
        // 
        // class Box<T> {
        //     private T content;
        //     
        //     Box(T content) {
        //         this.content = content;
        //     }
        //     
        //     T getContent() {
        //         return content;
        //     }
        //     
        //     void setContent(T content) {
        //         this.content = content;
        //     }
        // }
        // 
        // class NumberBox<T extends Number> extends Box<T> {
        //     NumberBox(T content) {
        //         super(content);
        //     }
        //     
        //     double getDoubleValue() {
        //         return getContent().doubleValue();
        //     }
        // }
        // 
        // // Upcasting with generics
        // Box<Integer> intBox = new NumberBox<>(42);
        // Box<Double> doubleBox = new NumberBox<>(3.14);
        // 
        // // Downcasting with generics
        // if (intBox instanceof NumberBox<?> numberBox) {
        //     System.out.println("Double value: " + numberBox.getDoubleValue());
        // }
        // 
        // if (doubleBox instanceof NumberBox<?> numberBox) {
        //     System.out.println("Double value: " + numberBox.getDoubleValue());
        // }
        
        // Task 7: Casting with arrays
        // System.out.println("\n=== Casting with Arrays ===");
        // 
        // // Upcasting with arrays
        // Car[] cars = {new Car("Toyota", "Camry"), new Car("Honda", "Civic")};
        // Vehicle[] vehicles = cars; // Array upcasting
        // 
        // for (Vehicle vehicle : vehicles) {
        //     vehicle.start();
        // }
        // 
        // // Downcasting with arrays
        // try {
        //     Car[] downcastedCars = (Car[]) vehicles; // Array downcasting
        //     for (Car car : downcastedCars) {
        //         car.honk();
        //     }
        // } catch (ClassCastException e) {
        //     System.out.println("Array casting failed: " + e.getMessage());
        // }
        // 
        // // Mixed array casting
        // Vehicle[] mixedVehicles = {
        //     new Car("BMW", "X5"),
        //     new Motorcycle("Honda", 150),
        //     new Car("Audi", "A4")
        // };
        // 
        // // This will fail because not all elements are Car
        // try {
        //     Car[] allCars = (Car[]) mixedVehicles;
        // } catch (ClassCastException e) {
        //     System.out.println("Mixed array casting failed: " + e.getMessage());
        // }
        
        // Task 8: Casting with null values
        // System.out.println("\n=== Casting with Null Values ===");
        // 
        // // Null can be cast to any reference type
        // Vehicle nullVehicle = null;
        // Car nullCar = (Car) nullVehicle; // This is safe
        // 
        // System.out.println("nullCar is null: " + (nullCar == null));
        // 
        // // instanceof with null
        // System.out.println("null instanceof Vehicle: " + (null instanceof Vehicle));
        // System.out.println("null instanceof Car: " + (null instanceof Car));
        // 
        // // Safe null checking
        // Vehicle someVehicle = null;
        // if (someVehicle instanceof Car) {
        //     Car car = (Car) someVehicle; // This won't execute
        //     car.honk();
        // } else {
        //     System.out.println("someVehicle is null or not a Car");
        // }
        
        // Task 9: Create absurd casting scenarios
        // System.out.println("\n=== Absurd Casting Scenarios ===");
        // 
        // // Casting to Object and back
        // Car originalCar = new Car("Tesla", "Model S");
        // Object obj = originalCar; // Upcast to Object
        // Car castedCar = (Car) obj; // Downcast back to Car
        // 
        // System.out.println("Original car: " + originalCar.model);
        // System.out.println("Casted car: " + castedCar.model);
        // 
        // // Multiple interface casting
        // Duck duck = new Duck("Donald");
        // Flyable flyable = duck; // Upcast to Flyable
        // Swimmable swimmable = (Swimmable) flyable; // Cast between interfaces
        // 
        // flyable.fly();
        // swimmable.swim();
        // 
        // // Casting with method chaining
        // Vehicle vehicle = new Car("Ferrari", "F40");
        // if (vehicle instanceof Car car) {
        //     car.start().honk(); // Method chaining after casting
        // }
        
        // Task 10: Advanced casting patterns
        // System.out.println("\n=== Advanced Casting Patterns ===");
        // 
        // // Factory pattern with casting
        // class VehicleFactory {
        //     static Vehicle createVehicle(String type, String brand) {
        //         switch (type.toLowerCase()) {
        //             case "car":
        //                 return new Car(brand, "Default Model");
        //             case "motorcycle":
        //                 return new Motorcycle(brand, 150);
        //             default:
        //                 throw new IllegalArgumentException("Unknown vehicle type: " + type);
        //         }
        //     }
        // }
        // 
        // Vehicle[] factoryVehicles = {
        //     VehicleFactory.createVehicle("car", "Toyota"),
        //     VehicleFactory.createVehicle("motorcycle", "Honda"),
        //     VehicleFactory.createVehicle("car", "BMW")
        // };
        // 
        // for (Vehicle vehicle : factoryVehicles) {
        //     vehicle.start();
        //     
        //     // Type-specific operations
        //     if (vehicle instanceof Car car) {
        //         car.honk();
        //     } else if (vehicle instanceof Motorcycle motorcycle) {
        //         motorcycle.wheelie();
        //     }
        //     System.out.println("---");
        // }
        // 
        // // Visitor pattern with casting
        // interface VehicleVisitor {
        //     void visit(Car car);
        //     void visit(Motorcycle motorcycle);
        // }
        // 
        // class MaintenanceVisitor implements VehicleVisitor {
        //     @Override
        //     public void visit(Car car) {
        //         System.out.println("Performing car maintenance on " + car.brand + " " + car.model);
        //     }
        //     
        //     @Override
        //     public void visit(Motorcycle motorcycle) {
        //         System.out.println("Performing motorcycle maintenance on " + motorcycle.brand + " " + motorcycle.engineCC + "cc");
        //     }
        // }
        // 
        // VehicleVisitor visitor = new MaintenanceVisitor();
        // for (Vehicle vehicle : factoryVehicles) {
        //     if (vehicle instanceof Car car) {
        //         visitor.visit(car);
        //     } else if (vehicle instanceof Motorcycle motorcycle) {
        //         visitor.visit(motorcycle);
        //     }
        // }
    }
}

// Basic classes for demonstration (reused from previous file)
class Animal {
    String name;
    
    Animal(String name) {
        this.name = name;
    }
    
    void makeSound() {
        System.out.println("Some animal sound");
    }
}

class Dog extends Animal {
    String breed;
    
    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }
    
    @Override
    void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

class Cat extends Animal {
    String breed;
    
    Cat(String name, String breed) {
        super(name);
        this.breed = breed;
    }
    
    @Override
    void makeSound() {
        System.out.println("Meow! Meow!");
    }
}

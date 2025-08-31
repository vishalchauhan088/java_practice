/*
TASK: Learn and practice the super keyword in Java inheritance

LEARNING OBJECTIVES:
- Understand the super keyword for accessing parent class members
- Learn about super() for constructor chaining
- Practice super.method() for calling parent methods
- Understand super.field for accessing parent fields
- Learn about super in method overriding

EXERCISES TO COMPLETE:
1. Use super() in constructors
2. Call parent methods with super.method()
3. Access parent fields with super.field
4. Practice super in method overriding
5. Handle super in multi-level inheritance

HINT: super refers to the immediate parent class!
*/

public class SuperKeyword {
    public static void main(String[] args) {
        // Basic super keyword examples
        System.out.println("=== Basic Super Keyword Examples ===");
        
        // Create objects to demonstrate super
        Dog myDog = new Dog("Buddy", "Golden Retriever");
        Cat myCat = new Cat("Whiskers", "Persian");
        
        // Test super in constructors
        System.out.println("Dog created: " + myDog.name + ", Breed: " + myDog.breed);
        System.out.println("Cat created: " + myCat.name + ", Breed: " + myCat.breed);
        
        // Test super in methods
        myDog.makeSound();
        myCat.makeSound();
        
        // Test super for field access
        myDog.displayInfo();
        myCat.displayInfo();
        
        // TODO: YOUR TURN! Add your own super keyword practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Super in constructors with different parameters
        // System.out.println("=== Super in Constructors ===");
        // class Vehicle {
        //     String brand;
        //     int year;
        //     
        //     Vehicle(String brand) {
        //         this.brand = brand;
        //         this.year = 2020;
        //         System.out.println("Vehicle constructor called");
        //     }
        //     
        //     Vehicle(String brand, int year) {
        //         this.brand = brand;
        //         this.year = year;
        //         System.out.println("Vehicle constructor with year called");
        //     }
        // }
        // 
        // class Car extends Vehicle {
        //     String model;
        //     
        //     Car(String brand, String model) {
        //         super(brand); // Call parent constructor
        //         this.model = model;
        //         System.out.println("Car constructor called");
        //     }
        //     
        //     Car(String brand, int year, String model) {
        //         super(brand, year); // Call parent constructor with year
        //         this.model = model;
        //         System.out.println("Car constructor with year called");
        //     }
        // }
        // 
        // Car car1 = new Car("Toyota", "Camry");
        // Car car2 = new Car("Honda", 2019, "Civic");
        // System.out.println("Car1: " + car1.brand + " " + car1.model + " " + car1.year);
        // System.out.println("Car2: " + car2.brand + " " + car2.model + " " + car2.year);
        
        // Task 2: Super for method calls
        // System.out.println("\n=== Super for Method Calls ===");
        // class Parent {
        //     void display() {
        //         System.out.println("Parent display method");
        //     }
        //     
        //     void show() {
        //         System.out.println("Parent show method");
        //     }
        // }
        // 
        // class Child extends Parent {
        //     void display() {
        //         System.out.println("Child display method");
        //         super.display(); // Call parent method
        //     }
        //     
        //     void show() {
        //         super.show(); // Call parent method first
        //         System.out.println("Child show method");
        //     }
        // }
        // 
        // Child child = new Child();
        // child.display();
        // System.out.println("---");
        // child.show();
        
        // Task 3: Super for field access
        // System.out.println("\n=== Super for Field Access ===");
        // class Animal {
        //     String name = "Animal";
        //     int age = 0;
        // }
        // 
        // class Bird extends Animal {
        //     String name = "Bird";
        //     String species = "Unknown";
        //     
        //     void printNames() {
        //         System.out.println("Local name: " + name);
        //         System.out.println("Parent name: " + super.name);
        //         System.out.println("Local age: " + age);
        //         System.out.println("Parent age: " + super.age);
        //     }
        // }
        // 
        // Bird bird = new Bird();
        // bird.printNames();
        
        // Task 4: Super in method overriding with different scenarios
        // System.out.println("\n=== Super in Method Overriding ===");
        // class Shape {
        //     String color = "White";
        //     
        //     void draw() {
        //         System.out.println("Drawing a shape");
        //     }
        //     
        //     void describe() {
        //         System.out.println("This is a " + color + " shape");
        //     }
        // }
        // 
        // class Circle extends Shape {
        //     double radius;
        //     
        //     Circle(double radius) {
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     void draw() {
        //         System.out.println("Drawing a circle with radius " + radius);
        //         super.draw(); // Call parent method
        //     }
        //     
        //     @Override
        //     void describe() {
        //         super.describe(); // Call parent method first
        //         System.out.println("It's a circle with radius " + radius);
        //     }
        // }
        // 
        // Circle circle = new Circle(5.0);
        // circle.draw();
        // System.out.println("---");
        // circle.describe();
        
        // Task 5: Super in multi-level inheritance
        // System.out.println("\n=== Super in Multi-level Inheritance ===");
        // class GrandParent {
        //     String name = "GrandParent";
        //     
        //     void greet() {
        //         System.out.println("Hello from " + name);
        //     }
        // }
        // 
        // class Parent extends GrandParent {
        //     String name = "Parent";
        //     
        //     void greet() {
        //         System.out.println("Hello from " + name);
        //         super.greet(); // Call GrandParent method
        //     }
        // }
        // 
        // class Child extends Parent {
        //     String name = "Child";
        //     
        //     void greet() {
        //         System.out.println("Hello from " + name);
        //         super.greet(); // Call Parent method
        //     }
        //     
        //     void showAllNames() {
        //         System.out.println("Child name: " + name);
        //         System.out.println("Parent name: " + super.name);
        //         // Can't access GrandParent name directly with super
        //     }
        // }
        // 
        // Child child = new Child();
        // child.greet();
        // System.out.println("---");
        // child.showAllNames();
        
        // Task 6: Super with static methods (tricky!)
        // System.out.println("\n=== Super with Static Methods ===");
        // class StaticParent {
        //     static void staticMethod() {
        //         System.out.println("Parent static method");
        //     }
        //     
        //     void instanceMethod() {
        //         System.out.println("Parent instance method");
        //     }
        // }
        // 
        // class StaticChild extends StaticParent {
        //     static void staticMethod() {
        //         System.out.println("Child static method");
        //         // super.staticMethod(); // This won't work! Static methods can't use super
        //         StaticParent.staticMethod(); // Use class name instead
        //     }
        //     
        //     @Override
        //     void instanceMethod() {
        //         System.out.println("Child instance method");
        //         super.instanceMethod(); // This works fine
        //     }
        // }
        // 
        // StaticChild child = new StaticChild();
        // child.staticMethod();
        // System.out.println("---");
        // child.instanceMethod();
        
        // Task 7: Super in abstract classes
        // System.out.println("\n=== Super in Abstract Classes ===");
        // abstract class AbstractParent {
        //     String name = "AbstractParent";
        //     
        //     abstract void abstractMethod();
        //     
        //     void concreteMethod() {
        //         System.out.println("Concrete method in " + name);
        //     }
        // }
        // 
        // class ConcreteChild extends AbstractParent {
        //     String name = "ConcreteChild";
        //     
        //     @Override
        //     void abstractMethod() {
        //         System.out.println("Implementing abstract method");
        //         super.concreteMethod(); // Call parent concrete method
        //     }
        //     
        //     void showNames() {
        //         System.out.println("Child name: " + name);
        //         System.out.println("Parent name: " + super.name);
        //     }
        // }
        // 
        // ConcreteChild concrete = new ConcreteChild();
        // concrete.abstractMethod();
        // System.out.println("---");
        // concrete.showNames();
        
        // Task 8: Super with interfaces (Java 8+ default methods)
        // System.out.println("\n=== Super with Interface Default Methods ===");
        // interface InterfaceA {
        //     default void defaultMethod() {
        //         System.out.println("Default method in InterfaceA");
        //     }
        // }
        // 
        // interface InterfaceB {
        //     default void defaultMethod() {
        //         System.out.println("Default method in InterfaceB");
        //     }
        // }
        // 
        // class InterfaceChild implements InterfaceA, InterfaceB {
        //     @Override
        //     public void defaultMethod() {
        //         System.out.println("Child default method");
        //         InterfaceA.super.defaultMethod(); // Call specific interface method
        //         InterfaceB.super.defaultMethod(); // Call specific interface method
        //     }
        // }
        // 
        // InterfaceChild child = new InterfaceChild();
        // child.defaultMethod();
        
        // Task 9: Create absurd super scenarios
        // System.out.println("\n=== Absurd Super Scenarios ===");
        // 
        // // Super in constructor with complex logic
        // class ComplexParent {
        //     int value;
        //     
        //     ComplexParent(int value) {
        //         this.value = value * 2;
        //         System.out.println("Parent value: " + this.value);
        //     }
        // }
        // 
        // class ComplexChild extends ComplexParent {
        //     int childValue;
        //     
        //     ComplexChild(int value) {
        //         super(value + 10); // Pass modified value to parent
        //         this.childValue = value;
        //         System.out.println("Child value: " + this.childValue);
        //         System.out.println("Parent value from child: " + super.value);
        //     }
        // }
        // 
        // ComplexChild complex = new ComplexChild(5);
        
        // Task 10: Advanced super patterns
        // System.out.println("\n=== Advanced Super Patterns ===");
        // 
        // // Super in method chaining
        // class ChainParent {
        //     void method1() {
        //         System.out.println("Parent method1");
        //     }
        //     
        //     void method2() {
        //         System.out.println("Parent method2");
        //         method1();
        //     }
        // }
        // 
        // class ChainChild extends ChainParent {
        //     @Override
        //     void method1() {
        //         System.out.println("Child method1");
        //         super.method1();
        //     }
        //     
        //     @Override
        //     void method2() {
        //         System.out.println("Child method2");
        //         super.method2(); // This will call parent method2, which calls parent method1
        //     }
        // }
        // 
        // ChainChild chain = new ChainChild();
        // chain.method2();
    }
}

// Basic classes for demonstration
class Animal {
    String name;
    
    Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called");
    }
    
    void makeSound() {
        System.out.println("Some animal sound");
    }
    
    void displayInfo() {
        System.out.println("Animal: " + name);
    }
}

class Dog extends Animal {
    String breed;
    
    Dog(String name, String breed) {
        super(name); // Call parent constructor
        this.breed = breed;
        System.out.println("Dog constructor called");
    }
    
    @Override
    void makeSound() {
        System.out.println("Woof! Woof!");
        super.makeSound(); // Call parent method
    }
    
    @Override
    void displayInfo() {
        super.displayInfo(); // Call parent method first
        System.out.println("Breed: " + breed);
    }
}

class Cat extends Animal {
    String breed;
    
    Cat(String name, String breed) {
        super(name); // Call parent constructor
        this.breed = breed;
        System.out.println("Cat constructor called");
    }
    
    @Override
    void makeSound() {
        System.out.println("Meow! Meow!");
        super.makeSound(); // Call parent method
    }
    
    @Override
    void displayInfo() {
        super.displayInfo(); // Call parent method first
        System.out.println("Breed: " + breed);
    }
}

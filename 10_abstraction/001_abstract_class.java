/*
 * TASK: Abstract Classes - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand abstract classes and their purpose
 * - Implement abstract methods in concrete subclasses
 * - Use abstract classes for common behavior and structure
 * - Apply abstraction principles in real-world scenarios
 * - Integrate with polymorphism and encapsulation concepts
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Abstract Class Implementation
 * 2. Abstract Class with Common Behavior
 * 3. Abstract Class with Multiple Abstract Methods
 * 4. Abstract Class with Constructor and Final Methods
 * 5. Absurd Abstract Class with Extreme Abstraction
 * 
 * HINT: Abstract classes cannot be instantiated directly.
 * They provide a template for subclasses to implement.
 */

import java.util.*;

// ===== EXERCISE 1: Basic Abstract Class Implementation =====
// TASK: Create an abstract class and implement it

abstract class Shape {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Use abstract keyword for methods that must be implemented by subclasses
    // You need an abstract method:
    // - calculateArea() that returns double
    
    // TODO: DECLARE CONCRETE METHOD
    // HINT: Abstract classes can have concrete methods too
    // You need a concrete method:
    // - getShapeType() that returns String
}

// TODO: CREATE CONCRETE SUBCLASSES
// HINT: Extend the abstract class and implement all abstract methods
// You need classes:
// - Circle (with radius field)
// - Rectangle (with width and height fields)

class Circle extends Shape {
    // TODO: DECLARE PRIVATE FIELD
    // HINT: Use private for encapsulation
    // You need a field:
    // - radius (double)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize the radius field
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override calculateArea() to return π * radius²
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Override getShapeType() to return "Circle"
}

class Rectangle extends Shape {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - width (double)
    // - height (double)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize both width and height fields
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override calculateArea() to return width * height
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Override getShapeType() to return "Rectangle"
}

// ===== EXERCISE 2: Abstract Class with Common Behavior =====
// TASK: Create an abstract class with shared functionality

abstract class Animal {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for fields that subclasses need access to
    // You need fields:
    // - name (String)
    // - age (int)
    // - isAlive (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method that subclasses must implement
    // You need:
    // - makeSound() that returns String
    
    // TODO: IMPLEMENT CONCRETE METHODS
    // HINT: Common behavior that all animals share
    // You need methods:
    // - eat() that prints eating message
    // - sleep() that prints sleeping message
    // - getInfo() that returns animal information
}

// TODO: CREATE CONCRETE SUBCLASSES
// HINT: Implement the abstract method with specific behavior
// You need classes:
// - Dog (makes "Woof!" sound)
// - Cat (makes "Meow!" sound)
// - Bird (makes "Tweet!" sound)

class Dog extends Animal {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override makeSound() to return "Woof!"
}

class Cat extends Animal {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override makeSound() to return "Meow!"
}

class Bird extends Animal {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override makeSound() to return "Tweet!"
}

// ===== EXERCISE 3: Abstract Class with Multiple Abstract Methods =====
// TASK: Create an abstract class with multiple abstract methods

abstract class Vehicle {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for inheritance
    // You need fields:
    // - brand (String)
    // - model (String)
    // - year (int)
    // - isRunning (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: DECLARE MULTIPLE ABSTRACT METHODS
    // HINT: Multiple abstract methods that subclasses must implement
    // You need methods:
    // - startEngine() that returns String
    // - stopEngine() that returns String
    // - getMaxSpeed() that returns int
    // - getFuelType() that returns String
    
    // TODO: IMPLEMENT CONCRETE METHODS
    // HINT: Common vehicle behavior
    // You need methods:
    // - getInfo() that returns vehicle information
    // - setRunning(boolean) to set running state
}

// TODO: CREATE CONCRETE SUBCLASSES
// HINT: Implement all abstract methods with specific behavior
// You need classes:
// - Car (gasoline, max speed 200, "Vroom!" start, "Engine stopped" stop)
// - Motorcycle (gasoline, max speed 150, "Vroom vroom!" start, "Engine off" stop)
// - ElectricCar (electric, max speed 180, "Silent start" start, "Engine stopped" stop)

class Car extends Vehicle {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods with car-specific behavior
}

class Motorcycle extends Vehicle {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods with motorcycle-specific behavior
}

class ElectricCar extends Vehicle {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods with electric car-specific behavior
}

// ===== EXERCISE 4: Abstract Class with Constructor and Final Methods =====
// TASK: Create an abstract class with final methods and complex constructor

abstract class BankAccount {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - accountNumber (String)
    // - balance (double)
    // - accountType (String)
    // - isActive (boolean)
    
    // TODO: CREATE CONSTRUCTOR WITH VALIDATION
    // HINT: Validate input parameters in constructor
    // - accountNumber cannot be null or empty
    // - initial balance must be non-negative
    // - accountType cannot be null or empty
    
    // TODO: DECLARE ABSTRACT METHODS
    // HINT: Methods that subclasses must implement
    // You need methods:
    // - calculateInterest() that returns double
    // - getAccountType() that returns String
    
    // TODO: IMPLEMENT FINAL METHODS
    // HINT: Final methods cannot be overridden
    // You need methods:
    // - getAccountNumber() that returns accountNumber
    // - isAccountActive() that returns isActive
    // - deactivateAccount() that sets isActive to false
    
    // TODO: IMPLEMENT CONCRETE METHODS
    // HINT: Common banking operations
    // You need methods:
    // - deposit(double amount) with validation
    // - withdraw(double amount) with validation
    // - getBalance() that returns balance
}

// TODO: CREATE CONCRETE SUBCLASSES
// HINT: Implement abstract methods with specific account behavior
// You need classes:
// - SavingsAccount (2.5% interest, "Savings" type)
// - CheckingAccount (0.1% interest, "Checking" type)
// - BusinessAccount (1.5% interest, "Business" type)

class SavingsAccount extends BankAccount {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override with savings account specific behavior
}

class CheckingAccount extends BankAccount {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override with checking account specific behavior
}

class BusinessAccount extends BankAccount {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override with business account specific behavior
}

// ===== EXERCISE 5: Absurd Abstract Class with Extreme Abstraction =====
// TASK: Create an absurd abstract class with extreme abstraction

abstract class AbsurdAbstractClass {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - quantumState (String)
    // - parallelUniverseId (int)
    // - timeDilation (double)
    // - realityLevel (int)
    // - absurdityFactor (double)
    // - chaosData (Map<String, Object>)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    // - quantumState = "superposition"
    // - parallelUniverseId = current time in seconds
    // - timeDilation = Math.random() * 1000
    // - realityLevel = 42
    // - absurdityFactor = 3.14159
    // - chaosData = new HashMap<>()
    
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with absurd requirements
    // You need methods:
    // - bendReality() that returns String
    // - calculateImpossible() that returns double
    // - accessParallelUniverse() that returns Object
    // - performQuantumOperation() that returns boolean
    
    // TODO: IMPLEMENT ABSURD FINAL METHODS
    // HINT: Final methods with absurd behavior
    // You need methods:
    // - getQuantumState() that returns quantumState
    // - setRealityLevel(int level) with absurd validation (only prime numbers)
    // - isInParallelUniverse() that returns true if parallelUniverseId > 1000
    
    // TODO: IMPLEMENT ABSURD CONCRETE METHODS
    // HINT: Concrete methods with absurd logic
    // You need methods:
    // - increaseAbsurdity() that multiplies absurdityFactor by π
    // - addChaosData(String key, Object value) that adds to chaosData
    // - getChaosLevel() that returns chaosData.size() * absurdityFactor
}

// TODO: CREATE ABSURD CONCRETE SUBCLASSES
// HINT: Implement abstract methods with absurd behavior
// You need classes:
// - QuantumObject (bends reality to "quantum", impossible calculation returns π², parallel access returns "quantum data", quantum operation returns random boolean)
// - TimeTraveler (bends reality to "temporal", impossible calculation returns current time, parallel access returns "future data", quantum operation returns true if time is even)
// - RealityBender (bends reality to "bent", impossible calculation returns absurdityFactor * realityLevel, parallel access returns chaosData, quantum operation returns chaosData.size() > 0)

class QuantumObject extends AbsurdAbstractClass {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSURD ABSTRACT METHODS
    // HINT: Override with quantum-specific absurd behavior
}

class TimeTraveler extends AbsurdAbstractClass {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSURD ABSTRACT METHODS
    // HINT: Override with time travel-specific absurd behavior
}

class RealityBender extends AbsurdAbstractClass {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor
    
    // TODO: IMPLEMENT ABSURD ABSTRACT METHODS
    // HINT: Override with reality bending-specific absurd behavior
}

// ===== MAIN METHOD FOR TESTING =====
public class AbstractClassDemo {
    public static void main(String[] args) {
        System.out.println("=== ABSTRACT CLASS DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Abstract Class
        System.out.println("--- Exercise 1: Basic Abstract Class ---");
        // TODO: CREATE SHAPE OBJECTS AND TEST
        // HINT: Create Circle and Rectangle objects, call calculateArea() and getShapeType()
        
        // Test Exercise 2: Abstract Class with Common Behavior
        System.out.println("\n--- Exercise 2: Abstract Class with Common Behavior ---");
        // TODO: CREATE ANIMAL OBJECTS AND TEST
        // HINT: Create Dog, Cat, and Bird objects, call makeSound(), eat(), sleep(), getInfo()
        
        // Test Exercise 3: Abstract Class with Multiple Abstract Methods
        System.out.println("\n--- Exercise 3: Abstract Class with Multiple Abstract Methods ---");
        // TODO: CREATE VEHICLE OBJECTS AND TEST
        // HINT: Create Car, Motorcycle, and ElectricCar objects, call all abstract methods
        
        // Test Exercise 4: Abstract Class with Constructor and Final Methods
        System.out.println("\n--- Exercise 4: Abstract Class with Constructor and Final Methods ---");
        // TODO: CREATE BANK ACCOUNT OBJECTS AND TEST
        // HINT: Create different account types, test deposit/withdraw, call final methods
        
        // Test Exercise 5: Absurd Abstract Class
        System.out.println("\n--- Exercise 5: Absurd Abstract Class ---");
        // TODO: CREATE ABSURD OBJECTS AND TEST
        // HINT: Create QuantumObject, TimeTraveler, and RealityBender objects, test absurd methods
        
        System.out.println("\n=== ABSTRACT CLASS DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. Abstract classes cannot be instantiated directly
 * 2. Abstract methods must be implemented by concrete subclasses
 * 3. Abstract classes can have both abstract and concrete methods
 * 4. Use protected fields for inheritance access
 * 5. Final methods cannot be overridden by subclasses
 * 6. Constructors in abstract classes are called by subclasses
 * 7. Abstract classes provide a template for related classes
 * 8. Integration with polymorphism allows treating subclasses as abstract class type
 * 9. Encapsulation principles apply to abstract class fields
 * 10. Absurd scenarios help understand extreme cases of abstraction
 */

/*
 * TASK: Inner Classes - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand inner classes and their purpose
 * - Create and use non-static inner classes
 * - Access outer class members from inner classes
 * - Apply inner class patterns in real-world scenarios
 * - Integrate with polymorphism and encapsulation concepts
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Inner Class Implementation
 * 2. Inner Class with Access to Outer Class Members
 * 3. Inner Class with Interface Implementation
 * 4. Inner Class with Abstract Class Extension
 * 5. Absurd Inner Class with Extreme Behavior
 * 
 * HINT: Inner classes are non-static nested classes that have access
 * to all members of the outer class, including private members.
 */

import java.util.*;

// ===== EXERCISE 1: Basic Inner Class Implementation =====
// TASK: Create basic inner classes

class Bank {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - bankName (String)
    // - totalAccounts (int)
    // - isOpen (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT OUTER CLASS METHODS
    // HINT: Methods for bank operations
    // You need methods:
    // - getBankName() that returns bankName
    // - getTotalAccounts() that returns totalAccounts
    // - isBankOpen() that returns isOpen
    
    // TODO: CREATE INNER CLASS
    // HINT: Create a non-static inner class
    // You need an inner class:
    // - Account (inner class for bank accounts)
    
    class Account {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - accountNumber (String)
        // - balance (double)
        // - accountType (String)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Initialize all fields
        
        // TODO: IMPLEMENT INNER CLASS METHODS
        // HINT: Methods for account operations
        // You need methods:
        // - getAccountNumber() that returns accountNumber
        // - getBalance() that returns balance
        // - deposit(double amount) that adds to balance
        // - withdraw(double amount) that subtracts from balance
        // - getAccountInfo() that returns account information including bank name
    }
}

// ===== EXERCISE 2: Inner Class with Access to Outer Class Members =====
// TASK: Create inner classes that access outer class members

class University {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - universityName (String)
    // - totalStudents (int)
    // - departments (List<String>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT OUTER CLASS METHODS
    // HINT: Methods for university operations
    // You need methods:
    // - getUniversityName() that returns universityName
    // - getTotalStudents() that returns totalStudents
    // - addDepartment(String department) that adds to departments
    // - getDepartments() that returns departments
    
    // TODO: CREATE INNER CLASS WITH ACCESS TO OUTER MEMBERS
    // HINT: Create inner class that accesses outer class fields
    // You need an inner class:
    // - Student (inner class for university students)
    
    class Student {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - studentId (String)
        // - name (String)
        // - department (String)
        // - gpa (double)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Initialize all fields
        
        // TODO: IMPLEMENT INNER CLASS METHODS WITH OUTER ACCESS
        // HINT: Methods that access outer class members
        // You need methods:
        // - getStudentInfo() that returns student info including university name
        // - enrollInDepartment(String dept) that adds to outer departments and sets student department
        // - getUniversityDepartments() that returns outer departments
        // - updateUniversityStats() that increments outer totalStudents
    }
}

// ===== EXERCISE 3: Inner Class with Interface Implementation =====
// TASK: Create inner classes that implement interfaces

interface Drawable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for drawing
    // You need a method:
    // - draw() that returns String
}

interface Movable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for movement
    // You need a method:
    // - move() that returns String
}

class Canvas {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - canvasName (String)
    // - width (int)
    // - height (int)
    // - backgroundColor (String)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT OUTER CLASS METHODS
    // HINT: Methods for canvas operations
    // You need methods:
    // - getCanvasInfo() that returns canvas information
    // - setBackgroundColor(String color) that sets backgroundColor
    
    // TODO: CREATE INNER CLASS IMPLEMENTING INTERFACE
    // HINT: Create inner class that implements Drawable
    // You need an inner class:
    // - Circle (inner class implementing Drawable)
    
    class Circle implements Drawable {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - radius (double)
        // - x (int)
        // - y (int)
        // - color (String)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Initialize all fields
        
        // TODO: IMPLEMENT INTERFACE METHOD
        // HINT: Override draw() method
        // - draw() should return "Drawing circle on " + canvasName + " at (" + x + "," + y + ")"
        
        // TODO: IMPLEMENT INNER CLASS METHODS
        // HINT: Methods for circle operations
        // You need methods:
        // - getCircleInfo() that returns circle information including canvas info
        // - setColor(String color) that sets circle color
        // - getArea() that returns circle area (π * radius²)
    }
    
    // TODO: CREATE ANOTHER INNER CLASS IMPLEMENTING INTERFACE
    // HINT: Create inner class that implements Movable
    // You need an inner class:
    // - Rectangle (inner class implementing Movable)
    
    class Rectangle implements Movable {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - width (double)
        // - height (double)
        // - x (int)
        // - y (int)
        // - color (String)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Initialize all fields
        
        // TODO: IMPLEMENT INTERFACE METHOD
        // HINT: Override move() method
        // - move() should return "Moving rectangle on " + canvasName + " from (" + x + "," + y + ")"
        
        // TODO: IMPLEMENT INNER CLASS METHODS
        // HINT: Methods for rectangle operations
        // You need methods:
        // - getRectangleInfo() that returns rectangle information including canvas info
        // - setColor(String color) that sets rectangle color
        // - getArea() that returns rectangle area (width * height)
    }
}

// ===== EXERCISE 4: Inner Class with Abstract Class Extension =====
// TASK: Create inner classes that extend abstract classes

abstract class Vehicle {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for inheritance
    // You need fields:
    // - brand (String)
    // - model (String)
    // - year (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for vehicle behavior
    // You need a method:
    // - startEngine() that returns String
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Concrete method for vehicle info
    // You need a method:
    // - getVehicleInfo() that returns vehicle information
}

class Garage {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - garageName (String)
    // - capacity (int)
    // - currentVehicles (int)
    // - isOpen (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT OUTER CLASS METHODS
    // HINT: Methods for garage operations
    // You need methods:
    // - getGarageInfo() that returns garage information
    // - addVehicle() that increments currentVehicles
    // - removeVehicle() that decrements currentVehicles
    // - isGarageFull() that returns true if currentVehicles >= capacity
    
    // TODO: CREATE INNER CLASS EXTENDING ABSTRACT CLASS
    // HINT: Create inner class that extends Vehicle
    // You need an inner class:
    // - Car (inner class extending Vehicle)
    
    class Car extends Vehicle {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - fuelType (String)
        // - maxSpeed (int)
        // - isRunning (boolean)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Call super constructor and initialize additional fields
        
        // TODO: IMPLEMENT ABSTRACT METHOD
        // HINT: Override startEngine() method
        // - startEngine() should return "Car engine started in " + garageName
        
        // TODO: IMPLEMENT INNER CLASS METHODS
        // HINT: Methods for car operations
        // You need methods:
        // - getCarInfo() that returns car information including garage info
        // - setRunning(boolean running) that sets isRunning
        // - getFuelType() that returns fuelType
        // - getMaxSpeed() that returns maxSpeed
    }
    
    // TODO: CREATE ANOTHER INNER CLASS EXTENDING ABSTRACT CLASS
    // HINT: Create inner class that extends Vehicle
    // You need an inner class:
    // - Motorcycle (inner class extending Vehicle)
    
    class Motorcycle extends Vehicle {
        // TODO: DECLARE PRIVATE FIELDS
        // HINT: Use private for encapsulation
        // You need fields:
        // - engineSize (int)
        // - hasSidecar (boolean)
        // - isRunning (boolean)
        
        // TODO: CREATE CONSTRUCTOR
        // HINT: Call super constructor and initialize additional fields
        
        // TODO: IMPLEMENT ABSTRACT METHOD
        // HINT: Override startEngine() method
        // - startEngine() should return "Motorcycle engine started in " + garageName
        
        // TODO: IMPLEMENT INNER CLASS METHODS
        // HINT: Methods for motorcycle operations
        // You need methods:
        // - getMotorcycleInfo() that returns motorcycle information including garage info
        // - setRunning(boolean running) that sets isRunning
        // - getEngineSize() that returns engineSize
        // - hasSidecar() that returns hasSidecar
    }
}

// ===== EXERCISE 5: Absurd Inner Class with Extreme Behavior =====
// TASK: Create absurd inner classes with extreme behavior

class AbsurdOuterClass {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - quantumState (String)
    // - realityLevel (int)
    // - chaosFactor (double)
    // - absurdityLevel (double)
    // - parallelUniverseId (int)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: IMPLEMENT ABSURD OUTER CLASS METHODS
    // HINT: Methods with absurd behavior
    // You need methods:
    // - getQuantumState() that returns quantumState
    // - setRealityLevel(int level) that sets realityLevel
    // - increaseChaos() that multiplies chaosFactor by Math.PI
    // - getAbsurdityLevel() that returns absurdityLevel
    // - getParallelUniverseId() that returns parallelUniverseId
    
    // TODO: CREATE ABSURD INNER CLASS
    // HINT: Create inner class with absurd behavior
    // You need an inner class:
    // - QuantumEntity (inner class with quantum behavior)
    
    class QuantumEntity {
        // TODO: DECLARE ABSURD PRIVATE FIELDS
        // HINT: Use private for extreme encapsulation
        // You need fields:
        // - entityName (String)
        // - superpositionState (String)
        // - entanglementLevel (double)
        // - temporalDisplacement (long)
        
        // TODO: CREATE ABSURD CONSTRUCTOR
        // HINT: Initialize with absurd values
        
        // TODO: IMPLEMENT ABSURD INNER CLASS METHODS
        // HINT: Methods with absurd behavior accessing outer class
        // You need methods:
        // - observe() that returns "Observing " + entityName + " in " + quantumState + " reality"
        // - collapse() that returns Math.random() > 0.5
        // - entangle() that returns "Entangled with chaos factor " + chaosFactor
        // - timeTravel() that returns "Time traveling to universe " + parallelUniverseId
        // - getEntityInfo() that returns entity information including outer class absurdity
    }
    
    // TODO: CREATE ANOTHER ABSURD INNER CLASS
    // HINT: Create inner class with reality bending behavior
    // You need an inner class:
    // - RealityBender (inner class with reality bending behavior)
    
    class RealityBender {
        // TODO: DECLARE ABSURD PRIVATE FIELDS
        // HINT: Use private for extreme encapsulation
        // You need fields:
        // - benderName (String)
        // - realityBendingPower (double)
        // - dimensionalCoordinates (String)
        // - temporalAnomaly (boolean)
        
        // TODO: CREATE ABSURD CONSTRUCTOR
        // HINT: Initialize with absurd values
        
        // TODO: IMPLEMENT ABSURD INNER CLASS METHODS
        // HINT: Methods with absurd behavior accessing outer class
        // You need methods:
        // - bendReality() that returns "Bending reality to level " + realityLevel + " with power " + realityBendingPower
        // - createAnomaly() that returns "Creating anomaly in " + quantumState + " with chaos " + chaosFactor
        // - dimensionalShift() that returns "Shifting to dimension " + dimensionalCoordinates + " in universe " + parallelUniverseId
        // - temporalManipulation() that returns "Manipulating time with absurdity " + absurdityLevel
        // - getBenderInfo() that returns bender information including outer class quantum state
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class InnerClassDemo {
    public static void main(String[] args) {
        System.out.println("=== INNER CLASS DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Inner Class Implementation
        System.out.println("--- Exercise 1: Basic Inner Class Implementation ---");
        // TODO: CREATE BANK OBJECT AND INNER ACCOUNT OBJECTS
        // HINT: Create Bank object, then create Account objects using bank.new Account(), test all methods
        
        // Test Exercise 2: Inner Class with Access to Outer Class Members
        System.out.println("\n--- Exercise 2: Inner Class with Access to Outer Class Members ---");
        // TODO: CREATE UNIVERSITY OBJECT AND INNER STUDENT OBJECTS
        // HINT: Create University object, then create Student objects using university.new Student(), test all methods
        
        // Test Exercise 3: Inner Class with Interface Implementation
        System.out.println("\n--- Exercise 3: Inner Class with Interface Implementation ---");
        // TODO: CREATE CANVAS OBJECT AND INNER SHAPE OBJECTS
        // HINT: Create Canvas object, then create Circle and Rectangle objects, test interface methods
        
        // Test Exercise 4: Inner Class with Abstract Class Extension
        System.out.println("\n--- Exercise 4: Inner Class with Abstract Class Extension ---");
        // TODO: CREATE GARAGE OBJECT AND INNER VEHICLE OBJECTS
        // HINT: Create Garage object, then create Car and Motorcycle objects, test abstract methods
        
        // Test Exercise 5: Absurd Inner Class
        System.out.println("\n--- Exercise 5: Absurd Inner Class ---");
        // TODO: CREATE ABSURD OUTER OBJECT AND INNER ABSURD OBJECTS
        // HINT: Create AbsurdOuterClass object, then create QuantumEntity and RealityBender objects, test absurd methods
        
        System.out.println("\n=== INNER CLASS DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. Inner classes are non-static nested classes
 * 2. Inner classes have access to all outer class members (including private)
 * 3. To create an inner class object: outerObject.new InnerClass()
 * 4. Inner classes can implement interfaces and extend classes
 * 5. Inner classes can access outer class fields directly
 * 6. Inner classes can call outer class methods
 * 7. Inner classes are associated with an instance of the outer class
 * 8. Integration with polymorphism allows treating inner objects as interface/abstract types
 * 9. Inner classes support encapsulation and data hiding
 * 10. Absurd scenarios help understand extreme cases of inner class behavior
 */

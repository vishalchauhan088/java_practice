/*
 * TASK: Interface Basics - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand interfaces and their purpose
 * - Implement interfaces in classes
 * - Use interfaces for contract definition
 * - Apply interface principles in real-world scenarios
 * - Integrate with polymorphism and abstraction concepts
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Interface Implementation
 * 2. Interface with Default Methods
 * 3. Interface with Static Methods
 * 4. Interface with Constants
 * 5. Absurd Interface with Extreme Contract
 * 
 * HINT: Interfaces define a contract that implementing classes must follow.
 * They provide abstraction and enable multiple inheritance of behavior.
 */

import java.util.*;

// ===== EXERCISE 1: Basic Interface Implementation =====
// TASK: Create basic interfaces and implement them

interface Drawable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface methods are implicitly abstract
    // You need a method:
    // - draw() that returns String
}

interface Movable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface methods are implicitly abstract
    // You need a method:
    // - move() that returns String
}

// TODO: CREATE CLASS THAT IMPLEMENTS BOTH INTERFACES
// HINT: Use implements keyword to implement interfaces
// You need a class:
// - Circle that implements both Drawable and Movable

class Circle implements Drawable, Movable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - radius (double)
    // - x (int)
    // - y (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT INTERFACE METHODS
    // HINT: Override methods from both interfaces
    // - draw() should return "Drawing circle with radius " + radius
    // - move() should return "Moving circle from (" + x + "," + y + ")"
}

// TODO: CREATE ANOTHER IMPLEMENTING CLASS
// HINT: Create a different class implementing the same interfaces
// You need a class:
// - Rectangle that implements both Drawable and Movable

class Rectangle implements Drawable, Movable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - width (double)
    // - height (double)
    // - x (int)
    // - y (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT INTERFACE METHODS
    // HINT: Override methods from both interfaces
    // - draw() should return "Drawing rectangle " + width + "x" + height
    // - move() should return "Moving rectangle from (" + x + "," + y + ")"
}

// ===== EXERCISE 2: Interface with Default Methods =====
// TASK: Create interfaces with default methods

interface Playable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method that must be implemented
    // You need a method:
    // - play() that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default methods provide default implementation
    // You need a method:
    // - pause() that returns "Paused" (default implementation)
    
    // TODO: DECLARE ANOTHER DEFAULT METHOD
    // HINT: Another default method
    // You need a method:
    // - stop() that returns "Stopped" (default implementation)
}

interface Recordable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method that must be implemented
    // You need a method:
    // - record() that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method with default implementation
    // You need a method:
    // - save() that returns "Saved" (default implementation)
}

// TODO: CREATE CLASS IMPLEMENTING BOTH INTERFACES
// HINT: Implement both Playable and Recordable interfaces
// You need a class:
// - MusicPlayer that implements both interfaces

class MusicPlayer implements Playable, Recordable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - currentTrack (String)
    // - isPlaying (boolean)
    // - volume (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override abstract methods from both interfaces
    // - play() should return "Playing " + currentTrack
    // - record() should return "Recording " + currentTrack
    
    // TODO: OPTIONALLY OVERRIDE DEFAULT METHODS
    // HINT: You can override default methods if needed
    // Override pause() to return "Paused " + currentTrack
}

// ===== EXERCISE 3: Interface with Static Methods =====
// TASK: Create interfaces with static methods

interface MathOperations {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for mathematical operations
    // You need a method:
    // - calculate(double a, double b) that returns double
    
    // TODO: DECLARE STATIC METHOD
    // HINT: Static methods belong to the interface, not instances
    // You need a method:
    // - validateInput(double a, double b) that returns boolean (validates non-negative numbers)
    
    // TODO: DECLARE ANOTHER STATIC METHOD
    // HINT: Another static utility method
    // You need a method:
    // - getOperationName() that returns "Mathematical Operation"
}

interface StringOperations {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for string operations
    // You need a method:
    // - process(String input) that returns String
    
    // TODO: DECLARE STATIC METHOD
    // HINT: Static method for string validation
    // You need a method:
    // - isValid(String input) that returns boolean (validates non-null, non-empty)
    
    // TODO: DECLARE ANOTHER STATIC METHOD
    // HINT: Another static utility method
    // You need a method:
    // - getOperationType() that returns "String Operation"
}

// TODO: CREATE CLASSES IMPLEMENTING THESE INTERFACES
// HINT: Implement MathOperations and StringOperations
// You need classes:
// - Calculator (implements MathOperations, calculates a + b)
// - StringProcessor (implements StringOperations, converts to uppercase)

class Calculator implements MathOperations {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Simple constructor
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override calculate() to return a + b
}

class StringProcessor implements StringOperations {
    // TODO: CREATE CONSTRUCTOR
    // HINT: Simple constructor
    
    // TODO: IMPLEMENT ABSTRACT METHOD
    // HINT: Override process() to return input.toUpperCase()
}

// ===== EXERCISE 4: Interface with Constants =====
// TASK: Create interfaces with constants

interface DatabaseConstants {
    // TODO: DECLARE CONSTANTS
    // HINT: Interface constants are implicitly public static final
    // You need constants:
    // - MAX_CONNECTIONS = 100
    // - DEFAULT_TIMEOUT = 30
    // - DATABASE_NAME = "MyDatabase"
    // - VERSION = "1.0"
}

interface NetworkConstants {
    // TODO: DECLARE CONSTANTS
    // HINT: Interface constants are implicitly public static final
    // You need constants:
    // - DEFAULT_PORT = 8080
    // - MAX_RETRIES = 3
    // - PROTOCOL = "HTTP"
    // - TIMEOUT_MS = 5000
}

// TODO: CREATE CLASS USING THESE CONSTANTS
// HINT: Create a class that uses constants from both interfaces
// You need a class:
// - DatabaseConnection that uses both interface constants

class DatabaseConnection implements DatabaseConstants, NetworkConstants {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - connectionId (int)
    // - isConnected (boolean)
    // - currentPort (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize with default values using constants
    
    // TODO: IMPLEMENT METHODS USING CONSTANTS
    // HINT: Create methods that use the interface constants
    // You need methods:
    // - connect() that uses DEFAULT_PORT and DATABASE_NAME
    // - getMaxConnections() that returns MAX_CONNECTIONS
    // - getTimeout() that returns DEFAULT_TIMEOUT
    // - getProtocol() that returns PROTOCOL
}

// ===== EXERCISE 5: Absurd Interface with Extreme Contract =====
// TASK: Create absurd interfaces with extreme contracts

interface AbsurdInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with absurd requirements
    // You need methods:
    // - bendReality() that returns String
    // - calculateImpossible() that returns double
    // - accessParallelUniverse() that returns Object
    // - performQuantumOperation() that returns boolean
    
    // TODO: DECLARE ABSURD DEFAULT METHODS
    // HINT: Default methods with absurd behavior
    // You need methods:
    // - increaseAbsurdity() that returns "Absurdity increased"
    // - addChaos() that returns "Chaos added"
    // - getQuantumState() that returns "superposition"
    
    // TODO: DECLARE ABSURD STATIC METHODS
    // HINT: Static methods with absurd logic
    // You need methods:
    // - validateAbsurdity(int level) that returns boolean (only prime numbers)
    // - getRealityLevel() that returns 42
    // - calculateChaosFactor() that returns Math.random() * 1000
}

interface QuantumInterface {
    // TODO: DECLARE QUANTUM ABSTRACT METHODS
    // HINT: Abstract methods with quantum behavior
    // You need methods:
    // - observe() that returns String
    // - collapse() that returns boolean
    // - entangle() that returns Object
    // - teleport() that returns String
    
    // TODO: DECLARE QUANTUM DEFAULT METHODS
    // HINT: Default methods with quantum behavior
    // You need methods:
    // - getQuantumState() that returns "entangled"
    // - setSuperposition() that returns "superposition set"
    // - measure() that returns "measured"
    
    // TODO: DECLARE QUANTUM STATIC METHODS
    // HINT: Static methods with quantum logic
    // You need methods:
    // - isQuantumValid(int state) that returns boolean (state > 0)
    // - getQuantumConstant() that returns 6.62607015e-34
    // - calculateUncertainty() that returns Math.random()
}

// TODO: CREATE ABSURD CLASSES IMPLEMENTING THESE INTERFACES
// HINT: Implement both absurd interfaces
// You need classes:
// - QuantumObject (implements both interfaces with quantum behavior)
// - RealityBender (implements both interfaces with reality bending behavior)

class QuantumObject implements AbsurdInterface, QuantumInterface {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - quantumState (String)
    // - realityLevel (int)
    // - absurdityFactor (double)
    // - chaosData (Map<String, Object>)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods with absurd behavior
    // - bendReality() returns "reality bent"
    // - calculateImpossible() returns Math.PI * Math.PI
    // - accessParallelUniverse() returns "parallel data"
    // - performQuantumOperation() returns Math.random() > 0.5
    // - observe() returns "observed"
    // - collapse() returns true
    // - entangle() returns chaosData
    // - teleport() returns "teleported"
}

class RealityBender implements AbsurdInterface, QuantumInterface {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - realityLevel (int)
    // - quantumState (String)
    // - absurdityFactor (double)
    // - chaosData (Map<String, Object>)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods with reality bending behavior
    // - bendReality() returns "reality bent to " + realityLevel
    // - calculateImpossible() returns absurdityFactor * realityLevel
    // - accessParallelUniverse() returns chaosData
    // - performQuantumOperation() returns chaosData.size() > 0
    // - observe() returns "reality observed"
    // - collapse() returns realityLevel > 0
    // - entangle() returns "entangled with reality"
    // - teleport() returns "teleported through reality"
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceBasicsDemo {
    public static void main(String[] args) {
        System.out.println("=== INTERFACE BASICS DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Interface Implementation
        System.out.println("--- Exercise 1: Basic Interface Implementation ---");
        // TODO: CREATE SHAPE OBJECTS AND TEST
        // HINT: Create Circle and Rectangle objects, call draw() and move()
        
        // Test Exercise 2: Interface with Default Methods
        System.out.println("\n--- Exercise 2: Interface with Default Methods ---");
        // TODO: CREATE MUSIC PLAYER OBJECT AND TEST
        // HINT: Create MusicPlayer object, call play(), record(), pause(), stop(), save()
        
        // Test Exercise 3: Interface with Static Methods
        System.out.println("\n--- Exercise 3: Interface with Static Methods ---");
        // TODO: CREATE CALCULATOR AND STRING PROCESSOR OBJECTS AND TEST
        // HINT: Create Calculator and StringProcessor objects, call calculate(), process(), and static methods
        
        // Test Exercise 4: Interface with Constants
        System.out.println("\n--- Exercise 4: Interface with Constants ---");
        // TODO: CREATE DATABASE CONNECTION OBJECT AND TEST
        // HINT: Create DatabaseConnection object, call methods that use constants
        
        // Test Exercise 5: Absurd Interface
        System.out.println("\n--- Exercise 5: Absurd Interface ---");
        // TODO: CREATE ABSURD OBJECTS AND TEST
        // HINT: Create QuantumObject and RealityBender objects, test all absurd methods
        
        System.out.println("\n=== INTERFACE BASICS DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. Interfaces define contracts that implementing classes must follow
 * 2. Interface methods are implicitly abstract (except default and static)
 * 3. A class can implement multiple interfaces
 * 4. Default methods provide default implementation that can be overridden
 * 5. Static methods belong to the interface, not instances
 * 6. Interface constants are implicitly public static final
 * 7. Interfaces enable multiple inheritance of behavior
 * 8. Integration with polymorphism allows treating objects as interface type
 * 9. Interfaces provide abstraction and loose coupling
 * 10. Absurd scenarios help understand extreme cases of interface contracts
 */

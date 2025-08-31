/*
 * TASK: Multiple Interfaces - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand multiple interface implementation
 * - Handle interface conflicts and resolution
 * - Use interfaces for complex behavior composition
 * - Apply multiple interface patterns in real-world scenarios
 * - Integrate with polymorphism and abstraction concepts
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Multiple Interface Implementation
 * 2. Interface Conflict Resolution
 * 3. Interface Composition Patterns
 * 4. Interface with Default Method Conflicts
 * 5. Absurd Multiple Interface with Extreme Conflicts
 * 
 * HINT: Multiple interfaces allow a class to have multiple contracts.
 * Conflicts between interfaces must be resolved explicitly.
 */

import java.util.*;

// ===== EXERCISE 1: Basic Multiple Interface Implementation =====
// TASK: Create classes implementing multiple interfaces

interface Flyable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for flying behavior
    // You need a method:
    // - fly() that returns String
}

interface Swimmable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for swimming behavior
    // You need a method:
    // - swim() that returns String
}

interface Walkable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for walking behavior
    // You need a method:
    // - walk() that returns String
}

// TODO: CREATE CLASS IMPLEMENTING MULTIPLE INTERFACES
// HINT: Implement all three interfaces in one class
// You need a class:
// - Duck that implements Flyable, Swimmable, and Walkable

class Duck implements Flyable, Swimmable, Walkable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - name (String)
    // - age (int)
    // - isFlying (boolean)
    // - isSwimming (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL INTERFACE METHODS
    // HINT: Override methods from all three interfaces
    // - fly() should return "Duck " + name + " is flying"
    // - swim() should return "Duck " + name + " is swimming"
    // - walk() should return "Duck " + name + " is walking"
}

// TODO: CREATE ANOTHER CLASS WITH DIFFERENT COMBINATION
// HINT: Create a class implementing a different combination of interfaces
// You need a class:
// - Fish that implements Swimmable only

class Fish implements Swimmable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - species (String)
    // - depth (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT INTERFACE METHOD
    // HINT: Override swim() method
    // - swim() should return species + " is swimming at depth " + depth
}

// ===== EXERCISE 2: Interface Conflict Resolution =====
// TASK: Handle conflicts between interfaces

interface Printable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for printing
    // You need a method:
    // - print() that returns String
}

interface Displayable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for displaying
    // You need a method:
    // - display() that returns String
}

interface Formattable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for formatting
    // You need a method:
    // - format() that returns String
}

// TODO: CREATE CLASS IMPLEMENTING ALL THREE INTERFACES
// HINT: Implement all interfaces and resolve any conflicts
// You need a class:
// - Document that implements Printable, Displayable, and Formattable

class Document implements Printable, Displayable, Formattable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - content (String)
    // - title (String)
    // - format (String)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL INTERFACE METHODS
    // HINT: Override methods from all three interfaces
    // - print() should return "Printing: " + title
    // - display() should return "Displaying: " + content
    // - format() should return "Formatting as: " + format
}

// ===== EXERCISE 3: Interface Composition Patterns =====
// TASK: Create complex interface compositions

interface Readable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for reading
    // You need a method:
    // - read() that returns String
}

interface Writable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for writing
    // You need a method:
    // - write(String data) that returns String
}

interface Executable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for executing
    // You need a method:
    // - execute() that returns String
}

interface Configurable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Interface method for configuration
    // You need a method:
    // - configure(String config) that returns String
}

// TODO: CREATE COMPLEX CLASS IMPLEMENTING MULTIPLE INTERFACES
// HINT: Implement all four interfaces in one class
// You need a class:
// - FileProcessor that implements Readable, Writable, Executable, and Configurable

class FileProcessor implements Readable, Writable, Executable, Configurable {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - fileName (String)
    // - content (String)
    // - configuration (String)
    // - isExecuted (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL INTERFACE METHODS
    // HINT: Override methods from all four interfaces
    // - read() should return "Reading from " + fileName
    // - write(String data) should set content and return "Writing to " + fileName
    // - execute() should set isExecuted to true and return "Executing " + fileName
    // - configure(String config) should set configuration and return "Configured " + fileName
}

// ===== EXERCISE 4: Interface with Default Method Conflicts =====
// TASK: Handle default method conflicts between interfaces

interface Processor {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for processing
    // You need a method:
    // - process(String input) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that might conflict
    // You need a method:
    // - getStatus() that returns "Processing" (default implementation)
}

interface Analyzer {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for analyzing
    // You need a method:
    // - analyze(String input) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method with same signature as Processor
    // You need a method:
    // - getStatus() that returns "Analyzing" (default implementation)
}

interface Validator {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for validation
    // You need a method:
    // - validate(String input) that returns boolean
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method with same signature as others
    // You need a method:
    // - getStatus() that returns "Validating" (default implementation)
}

// TODO: CREATE CLASS RESOLVING DEFAULT METHOD CONFLICTS
// HINT: Implement all three interfaces and resolve the getStatus() conflict
// You need a class:
// - DataProcessor that implements Processor, Analyzer, and Validator

class DataProcessor implements Processor, Analyzer, Validator {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - data (String)
    // - isProcessed (boolean)
    // - isAnalyzed (boolean)
    // - isValid (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override abstract methods from all three interfaces
    // - process(String input) should set data and return "Processed: " + input
    // - analyze(String input) should set isAnalyzed and return "Analyzed: " + input
    // - validate(String input) should set isValid and return input.length() > 0
    
    // TODO: RESOLVE DEFAULT METHOD CONFLICT
    // HINT: Override getStatus() to resolve the conflict
    // - getStatus() should return "DataProcessor is ready"
}

// ===== EXERCISE 5: Absurd Multiple Interface with Extreme Conflicts =====
// TASK: Create absurd interfaces with extreme conflicts

interface RealityInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with absurd behavior
    // You need methods:
    // - bendReality() that returns String
    // - calculateImpossible() that returns double
    
    // TODO: DECLARE ABSURD DEFAULT METHOD
    // HINT: Default method that will conflict
    // You need a method:
    // - getQuantumState() that returns "reality quantum state" (default implementation)
}

interface TimeInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with time-related behavior
    // You need methods:
    // - travelInTime() that returns String
    // - freezeTime() that returns boolean
    
    // TODO: DECLARE ABSURD DEFAULT METHOD
    // HINT: Default method with same signature as RealityInterface
    // You need a method:
    // - getQuantumState() that returns "time quantum state" (default implementation)
}

interface SpaceInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with space-related behavior
    // You need methods:
    // - teleport() that returns String
    // - createWormhole() that returns Object
    
    // TODO: DECLARE ABSURD DEFAULT METHOD
    // HINT: Default method with same signature as others
    // You need a method:
    // - getQuantumState() that returns "space quantum state" (default implementation)
}

interface ChaosInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with chaos-related behavior
    // You need methods:
    // - addChaos() that returns String
    // - calculateChaosFactor() that returns double
    
    // TODO: DECLARE ABSURD DEFAULT METHOD
    // HINT: Default method with same signature as others
    // You need a method:
    // - getQuantumState() that returns "chaos quantum state" (default implementation)
}

// TODO: CREATE ABSURD CLASS RESOLVING ALL CONFLICTS
// HINT: Implement all four absurd interfaces and resolve all conflicts
// You need a class:
// - AbsurdEntity that implements all four interfaces

class AbsurdEntity implements RealityInterface, TimeInterface, SpaceInterface, ChaosInterface {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - realityLevel (int)
    // - timeDilation (double)
    // - spaceCoordinates (String)
    // - chaosFactor (double)
    // - quantumState (String)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: IMPLEMENT ALL ABSURD ABSTRACT METHODS
    // HINT: Override all abstract methods with absurd behavior
    // - bendReality() returns "reality bent to level " + realityLevel
    // - calculateImpossible() returns Math.PI * realityLevel
    // - travelInTime() returns "traveled through time with dilation " + timeDilation
    // - freezeTime() returns timeDilation > 1000
    // - teleport() returns "teleported to " + spaceCoordinates
    // - createWormhole() returns "wormhole to " + spaceCoordinates
    // - addChaos() returns "chaos increased by " + chaosFactor
    // - calculateChaosFactor() returns chaosFactor * Math.random()
    
    // TODO: RESOLVE ALL DEFAULT METHOD CONFLICTS
    // HINT: Override getQuantumState() to resolve all conflicts
    // - getQuantumState() should return "absurd quantum superposition state"
}

// ===== MAIN METHOD FOR TESTING =====
public class MultipleInterfacesDemo {
    public static void main(String[] args) {
        System.out.println("=== MULTIPLE INTERFACES DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Multiple Interface Implementation
        System.out.println("--- Exercise 1: Basic Multiple Interface Implementation ---");
        // TODO: CREATE DUCK AND FISH OBJECTS AND TEST
        // HINT: Create Duck and Fish objects, call all interface methods
        
        // Test Exercise 2: Interface Conflict Resolution
        System.out.println("\n--- Exercise 2: Interface Conflict Resolution ---");
        // TODO: CREATE DOCUMENT OBJECT AND TEST
        // HINT: Create Document object, call print(), display(), format()
        
        // Test Exercise 3: Interface Composition Patterns
        System.out.println("\n--- Exercise 3: Interface Composition Patterns ---");
        // TODO: CREATE FILE PROCESSOR OBJECT AND TEST
        // HINT: Create FileProcessor object, call all interface methods
        
        // Test Exercise 4: Interface with Default Method Conflicts
        System.out.println("\n--- Exercise 4: Interface with Default Method Conflicts ---");
        // TODO: CREATE DATA PROCESSOR OBJECT AND TEST
        // HINT: Create DataProcessor object, call all methods including getStatus()
        
        // Test Exercise 5: Absurd Multiple Interface
        System.out.println("\n--- Exercise 5: Absurd Multiple Interface ---");
        // TODO: CREATE ABSURD ENTITY OBJECT AND TEST
        // HINT: Create AbsurdEntity object, test all absurd methods
        
        System.out.println("\n=== MULTIPLE INTERFACES DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. A class can implement multiple interfaces using comma separation
 * 2. All abstract methods from all interfaces must be implemented
 * 3. Default method conflicts must be resolved by overriding the conflicting method
 * 4. Interface composition allows building complex behavior from simple interfaces
 * 5. Multiple interfaces enable multiple inheritance of behavior
 * 6. Conflicts between interfaces provide opportunities for explicit resolution
 * 7. Interface segregation principle suggests keeping interfaces focused
 * 8. Integration with polymorphism allows treating objects as any interface type
 * 9. Multiple interfaces support complex design patterns
 * 10. Absurd scenarios help understand extreme cases of interface conflicts
 */

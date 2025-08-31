/*
 * TASK: Anonymous Classes - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand anonymous classes and their purpose
 * - Create and use anonymous classes for interfaces and abstract classes
 * - Apply anonymous class patterns in real-world scenarios
 * - Integrate with polymorphism and functional programming concepts
 * - Handle complex anonymous class scenarios
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Anonymous Class Implementation
 * 2. Anonymous Class with Interface Implementation
 * 3. Anonymous Class with Abstract Class Extension
 * 4. Anonymous Class with Multiple Methods
 * 5. Anonymous Class with Lambda-like Behavior
 * 6. Anonymous Class with Event Handling
 * 7. Anonymous Class with Callback Patterns
 * 8. Anonymous Class with Strategy Pattern
 * 9. Anonymous Class with Observer Pattern
 * 10. Absurd Anonymous Class with Extreme Behavior
 * 
 * HINT: Anonymous classes are unnamed local classes that can implement
 * interfaces or extend classes inline.
 */

import java.util.*;
import java.util.function.*;

// ===== EXERCISE 1: Basic Anonymous Class Implementation =====
// TASK: Create basic anonymous classes

interface Greetable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for greeting
    // You need a method:
    // - greet(String name) that returns String
}

abstract class Processor {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for processing
    // You need a method:
    // - process(String input) that returns String
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Concrete method for validation
    // You need a method:
    // - validate(String input) that returns boolean (checks if input is not null and not empty)
}

// TODO: CREATE ANONYMOUS CLASS IMPLEMENTATIONS
// HINT: Create anonymous classes that implement Greetable and extend Processor
// You need to create:
// - Anonymous Greetable that returns "Hello, " + name + "!"
// - Anonymous Processor that returns "Processed: " + input.toUpperCase()

// ===== EXERCISE 2: Anonymous Class with Interface Implementation =====
// TASK: Create anonymous classes implementing interfaces

interface Calculable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for calculation
    // You need a method:
    // - calculate(double a, double b) that returns double
}

interface Transformable {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for transformation
    // You need a method:
    // - transform(String input) that returns String
}

// TODO: CREATE ANONYMOUS CLASS IMPLEMENTATIONS
// HINT: Create anonymous classes implementing these interfaces
// You need to create:
// - Anonymous Calculable that adds two numbers
// - Anonymous Calculable that multiplies two numbers
// - Anonymous Transformable that converts to uppercase
// - Anonymous Transformable that reverses the string

// ===== EXERCISE 3: Anonymous Class with Abstract Class Extension =====
// TASK: Create anonymous classes extending abstract classes

abstract class Animal {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for inheritance
    // You need fields:
    // - name (String)
    // - age (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for animal behavior
    // You need a method:
    // - makeSound() that returns String
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Concrete method for animal info
    // You need a method:
    // - getInfo() that returns "Animal: " + name + " (age: " + age + ")"
}

abstract class Vehicle {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for inheritance
    // You need fields:
    // - brand (String)
    // - model (String)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for vehicle behavior
    // You need a method:
    // - startEngine() that returns String
    
    // TODO: IMPLEMENT CONCRETE METHOD
    // HINT: Concrete method for vehicle info
    // You need a method:
    // - getInfo() that returns "Vehicle: " + brand + " " + model
}

// TODO: CREATE ANONYMOUS CLASS EXTENSIONS
// HINT: Create anonymous classes extending these abstract classes
// You need to create:
// - Anonymous Animal that makes "Woof!" sound
// - Anonymous Animal that makes "Meow!" sound
// - Anonymous Vehicle that starts with "Vroom!"
// - Anonymous Vehicle that starts with "Silent electric start"

// ===== EXERCISE 4: Anonymous Class with Multiple Methods =====
// TASK: Create anonymous classes with multiple method implementations

interface ComplexInterface {
    // TODO: DECLARE MULTIPLE ABSTRACT METHODS
    // HINT: Multiple abstract methods for complex behavior
    // You need methods:
    // - process(String input) that returns String
    // - validate(String input) that returns boolean
    // - transform(String input) that returns String
    // - getStatus() that returns String
}

// TODO: CREATE ANONYMOUS CLASS WITH MULTIPLE METHODS
// HINT: Create anonymous class implementing all methods
// You need to implement:
// - process() returns "Processed: " + input
// - validate() returns input.length() > 0
// - transform() returns input.toUpperCase()
// - getStatus() returns "Ready"

// ===== EXERCISE 5: Anonymous Class with Lambda-like Behavior =====
// TASK: Create anonymous classes that mimic lambda behavior

interface Function<T, R> {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Generic functional interface
    // You need a method:
    // - apply(T input) that returns R
}

interface Predicate<T> {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Generic predicate interface
    // You need a method:
    // - test(T input) that returns boolean
}

// TODO: CREATE ANONYMOUS CLASSES WITH LAMBDA-LIKE BEHAVIOR
// HINT: Create anonymous classes that mimic lambda expressions
// You need to create:
// - Anonymous Function<String, Integer> that returns string length
// - Anonymous Function<Integer, String> that returns "Number: " + input
// - Anonymous Predicate<String> that tests if string starts with "A"
// - Anonymous Predicate<Integer> that tests if number is even

// ===== EXERCISE 6: Anonymous Class with Event Handling =====
// TASK: Create anonymous classes for event handling patterns

interface EventListener {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for event handling
    // You need a method:
    // - onEvent(String eventType, String data) that returns void
}

interface ActionListener {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for action handling
    // You need a method:
    // - onAction(String action) that returns String
}

// TODO: CREATE ANONYMOUS EVENT HANDLERS
// HINT: Create anonymous classes for event handling
// You need to create:
// - Anonymous EventListener that prints event information
// - Anonymous EventListener that logs events to a list
// - Anonymous ActionListener that returns "Action performed: " + action
// - Anonymous ActionListener that returns "Action cancelled: " + action

// ===== EXERCISE 7: Anonymous Class with Callback Patterns =====
// TASK: Create anonymous classes for callback patterns

interface Callback<T> {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Generic callback interface
    // You need a method:
    // - call(T result) that returns void
}

interface AsyncProcessor {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for async processing
    // You need a method:
    // - processAsync(String input, Callback<String> callback) that returns void
}

// TODO: CREATE ANONYMOUS CALLBACKS
// HINT: Create anonymous classes for callback patterns
// You need to create:
// - Anonymous Callback<String> that prints success message
// - Anonymous Callback<String> that prints error message
// - Anonymous AsyncProcessor that simulates async processing
// - Anonymous AsyncProcessor that processes with delay

// ===== EXERCISE 8: Anonymous Class with Strategy Pattern =====
// TASK: Create anonymous classes for strategy pattern

interface SortingStrategy {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for sorting strategy
    // You need a method:
    // - sort(List<Integer> numbers) that returns List<Integer>
}

interface FilterStrategy {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for filtering strategy
    // You need a method:
    // - filter(List<String> items) that returns List<String>
}

// TODO: CREATE ANONYMOUS STRATEGIES
// HINT: Create anonymous classes for different strategies
// You need to create:
// - Anonymous SortingStrategy that sorts in ascending order
// - Anonymous SortingStrategy that sorts in descending order
// - Anonymous FilterStrategy that filters strings starting with "A"
// - Anonymous FilterStrategy that filters strings longer than 5 characters

// ===== EXERCISE 9: Anonymous Class with Observer Pattern =====
// TASK: Create anonymous classes for observer pattern

interface Observer {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for observer behavior
    // You need a method:
    // - update(String message) that returns void
}

interface Subject {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for subject behavior
    // You need a method:
    // - notifyObservers(String message) that returns void
}

// TODO: CREATE ANONYMOUS OBSERVERS
// HINT: Create anonymous classes for observer pattern
// You need to create:
// - Anonymous Observer that prints received message
// - Anonymous Observer that stores messages in a list
// - Anonymous Observer that counts received messages
// - Anonymous Subject that notifies multiple observers

// ===== EXERCISE 10: Absurd Anonymous Class with Extreme Behavior =====
// TASK: Create absurd anonymous classes with extreme behavior

interface AbsurdInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with absurd behavior
    // You need methods:
    // - bendReality(String input) that returns String
    // - calculateImpossible(double input) that returns double
    // - accessParallelUniverse() that returns Object
    // - performQuantumOperation() that returns boolean
}

abstract class AbsurdAbstractClass {
    // TODO: DECLARE ABSURD PROTECTED FIELDS
    // HINT: Use protected for inheritance
    // You need fields:
    // - quantumState (String)
    // - realityLevel (int)
    // - chaosFactor (double)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: DECLARE ABSURD ABSTRACT METHOD
    // HINT: Abstract method with absurd requirements
    // You need a method:
    // - performAbsurdOperation(String input) that returns String
    
    // TODO: IMPLEMENT ABSURD CONCRETE METHOD
    // HINT: Concrete method with absurd behavior
    // You need a method:
    // - getQuantumState() that returns quantumState
}

// TODO: CREATE ABSURD ANONYMOUS CLASSES
// HINT: Create anonymous classes with absurd behavior
// You need to create:
// - Anonymous AbsurdInterface with quantum behavior
// - Anonymous AbsurdInterface with reality bending behavior
// - Anonymous AbsurdAbstractClass with chaos behavior
// - Anonymous AbsurdAbstractClass with temporal behavior

// ===== MAIN METHOD FOR TESTING =====
public class AnonymousClassDemo {
    public static void main(String[] args) {
        System.out.println("=== ANONYMOUS CLASS DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Anonymous Class Implementation
        System.out.println("--- Exercise 1: Basic Anonymous Class Implementation ---");
        // TODO: CREATE ANONYMOUS GREETABLE AND PROCESSOR OBJECTS
        // HINT: Create anonymous classes implementing Greetable and extending Processor
        
        // Test Exercise 2: Anonymous Class with Interface Implementation
        System.out.println("\n--- Exercise 2: Anonymous Class with Interface Implementation ---");
        // TODO: CREATE ANONYMOUS CALCULABLE AND TRANSFORMABLE OBJECTS
        // HINT: Create anonymous classes implementing these interfaces
        
        // Test Exercise 3: Anonymous Class with Abstract Class Extension
        System.out.println("\n--- Exercise 3: Anonymous Class with Abstract Class Extension ---");
        // TODO: CREATE ANONYMOUS ANIMAL AND VEHICLE OBJECTS
        // HINT: Create anonymous classes extending these abstract classes
        
        // Test Exercise 4: Anonymous Class with Multiple Methods
        System.out.println("\n--- Exercise 4: Anonymous Class with Multiple Methods ---");
        // TODO: CREATE ANONYMOUS COMPLEX INTERFACE OBJECT
        // HINT: Create anonymous class implementing all methods
        
        // Test Exercise 5: Anonymous Class with Lambda-like Behavior
        System.out.println("\n--- Exercise 5: Anonymous Class with Lambda-like Behavior ---");
        // TODO: CREATE ANONYMOUS FUNCTION AND PREDICATE OBJECTS
        // HINT: Create anonymous classes that mimic lambda behavior
        
        // Test Exercise 6: Anonymous Class with Event Handling
        System.out.println("\n--- Exercise 6: Anonymous Class with Event Handling ---");
        // TODO: CREATE ANONYMOUS EVENT LISTENER AND ACTION LISTENER OBJECTS
        // HINT: Create anonymous classes for event handling
        
        // Test Exercise 7: Anonymous Class with Callback Patterns
        System.out.println("\n--- Exercise 7: Anonymous Class with Callback Patterns ---");
        // TODO: CREATE ANONYMOUS CALLBACK AND ASYNC PROCESSOR OBJECTS
        // HINT: Create anonymous classes for callback patterns
        
        // Test Exercise 8: Anonymous Class with Strategy Pattern
        System.out.println("\n--- Exercise 8: Anonymous Class with Strategy Pattern ---");
        // TODO: CREATE ANONYMOUS SORTING AND FILTER STRATEGY OBJECTS
        // HINT: Create anonymous classes for different strategies
        
        // Test Exercise 9: Anonymous Class with Observer Pattern
        System.out.println("\n--- Exercise 9: Anonymous Class with Observer Pattern ---");
        // TODO: CREATE ANONYMOUS OBSERVER AND SUBJECT OBJECTS
        // HINT: Create anonymous classes for observer pattern
        
        // Test Exercise 10: Absurd Anonymous Class
        System.out.println("\n--- Exercise 10: Absurd Anonymous Class ---");
        // TODO: CREATE ABSURD ANONYMOUS OBJECTS
        // HINT: Create anonymous classes with absurd behavior
        
        System.out.println("\n=== ANONYMOUS CLASS DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. Anonymous classes are unnamed local classes
 * 2. Anonymous classes can implement interfaces or extend classes
 * 3. Anonymous classes are created inline with new keyword
 * 4. Anonymous classes can access final or effectively final variables
 * 5. Anonymous classes can have their own fields and methods
 * 6. Anonymous classes are useful for one-time implementations
 * 7. Anonymous classes can mimic lambda behavior before Java 8
 * 8. Anonymous classes support complex method implementations
 * 9. Anonymous classes are commonly used for event handling
 * 10. Absurd scenarios help understand extreme cases of anonymous class behavior
 */

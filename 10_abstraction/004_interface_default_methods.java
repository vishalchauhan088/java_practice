/*
 * TASK: Interface Default Methods - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand interface default methods and their purpose
 * - Use default methods to provide common behavior
 * - Handle default method inheritance and conflicts
 * - Apply default method patterns in real-world scenarios
 * - Integrate with polymorphism and abstraction concepts
 * 
 * EXERCISES TO COMPLETE:
 * 1. Basic Default Method Implementation
 * 2. Default Method Inheritance Chain
 * 3. Default Method Overriding
 * 4. Default Method with Abstract Methods
 * 5. Absurd Default Methods with Extreme Behavior
 * 
 * HINT: Default methods provide default implementation in interfaces.
 * They can be overridden by implementing classes.
 */

import java.util.*;

// ===== EXERCISE 1: Basic Default Method Implementation =====
// TASK: Create interfaces with basic default methods

interface Logger {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method that must be implemented
    // You need a method:
    // - log(String message) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method with common behavior
    // You need a method:
    // - getTimestamp() that returns current timestamp as String
}

interface Formatter {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for formatting
    // You need a method:
    // - format(String input) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method for common formatting
    // You need a method:
    // - addPrefix(String prefix, String text) that returns prefix + ": " + text
}

// TODO: CREATE CLASS IMPLEMENTING BOTH INTERFACES
// HINT: Implement both interfaces and use their default methods
// You need a class:
// - ConsoleLogger that implements Logger and Formatter

class ConsoleLogger implements Logger, Formatter {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - name (String)
    // - isEnabled (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override abstract methods from both interfaces
    // - log(String message) should return "[" + name + "] " + message
    // - format(String input) should return input.toUpperCase()
    
    // TODO: USE DEFAULT METHODS
    // HINT: You can call default methods directly
    // Create a method that uses both default methods:
    // - logWithTimestamp(String message) that uses getTimestamp() and addPrefix()
}

// ===== EXERCISE 2: Default Method Inheritance Chain =====
// TASK: Create interface hierarchy with default methods

interface Animal {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for animal behavior
    // You need a method:
    // - makeSound() that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method for common animal behavior
    // You need a method:
    // - sleep() that returns "Animal is sleeping"
}

interface Mammal extends Animal {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method specific to mammals
    // You need a method:
    // - giveBirth() that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that overrides parent's default method
    // You need a method:
    // - sleep() that returns "Mammal is sleeping deeply"
}

interface Dog extends Mammal {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method specific to dogs
    // You need a method:
    // - wagTail() that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that overrides parent's default method
    // You need a method:
    // - sleep() that returns "Dog is sleeping and dreaming"
}

// TODO: CREATE CLASS IMPLEMENTING THE INTERFACE CHAIN
// HINT: Implement the Dog interface and inherit all default methods
// You need a class:
// - GoldenRetriever that implements Dog

class GoldenRetriever implements Dog {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - name (String)
    // - age (int)
    // - isFriendly (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods from the inheritance chain
    // - makeSound() should return name + " says Woof!"
    // - giveBirth() should return name + " gave birth to puppies"
    // - wagTail() should return name + " is wagging tail happily"
    
    // TODO: OPTIONALLY OVERRIDE DEFAULT METHODS
    // HINT: You can override default methods if needed
    // Override sleep() to return name + " is sleeping peacefully"
}

// ===== EXERCISE 3: Default Method Overriding =====
// TASK: Create interfaces with overridable default methods

interface Calculator {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for calculation
    // You need a method:
    // - calculate(double a, double b) that returns double
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method for validation
    // You need a method:
    // - validateInput(double a, double b) that returns boolean (validates non-negative)
    
    // TODO: DECLARE ANOTHER DEFAULT METHOD
    // HINT: Default method for formatting result
    // You need a method:
    // - formatResult(double result) that returns "Result: " + result
}

interface AdvancedCalculator extends Calculator {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for advanced operations
    // You need a method:
    // - power(double base, double exponent) that returns double
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that overrides parent's default method
    // You need a method:
    // - validateInput(double a, double b) that returns boolean (validates positive numbers)
}

// TODO: CREATE CLASS IMPLEMENTING THE INTERFACE
// HINT: Implement AdvancedCalculator and optionally override default methods
// You need a class:
// - ScientificCalculator that implements AdvancedCalculator

class ScientificCalculator implements AdvancedCalculator {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - precision (int)
    // - isRadians (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ALL ABSTRACT METHODS
    // HINT: Override all abstract methods from both interfaces
    // - calculate(double a, double b) should return a + b
    // - power(double base, double exponent) should return Math.pow(base, exponent)
    
    // TODO: OPTIONALLY OVERRIDE DEFAULT METHODS
    // HINT: Override formatResult() to include precision
    // - formatResult(double result) should return "Scientific Result: " + String.format("%." + precision + "f", result)
}

// ===== EXERCISE 4: Default Method with Abstract Methods =====
// TASK: Create interfaces mixing abstract and default methods

interface DataProcessor {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for data processing
    // You need a method:
    // - process(String data) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that uses the abstract method
    // You need a method:
    // - processWithValidation(String data) that validates and then calls process()
}

interface DataAnalyzer {
    // TODO: DECLARE ABSTRACT METHOD
    // HINT: Abstract method for data analysis
    // You need a method:
    // - analyze(String data) that returns String
    
    // TODO: DECLARE DEFAULT METHOD
    // HINT: Default method that uses the abstract method
    // You need a method:
    // - analyzeWithReport(String data) that calls analyze() and adds report header
}

// TODO: CREATE CLASS IMPLEMENTING BOTH INTERFACES
// HINT: Implement both interfaces and their abstract methods
// You need a class:
// - DataManager that implements DataProcessor and DataAnalyzer

class DataManager implements DataProcessor, DataAnalyzer {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for encapsulation
    // You need fields:
    // - processorType (String)
    // - analyzerType (String)
    // - isActive (boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields
    
    // TODO: IMPLEMENT ABSTRACT METHODS
    // HINT: Override abstract methods from both interfaces
    // - process(String data) should return "Processed with " + processorType + ": " + data
    // - analyze(String data) should return "Analyzed with " + analyzerType + ": " + data
    
    // TODO: USE INHERITED DEFAULT METHODS
    // HINT: The default methods will automatically use your abstract method implementations
    // Create a method that demonstrates both default methods:
    // - fullDataOperation(String data) that calls both default methods
}

// ===== EXERCISE 5: Absurd Default Methods with Extreme Behavior =====
// TASK: Create absurd interfaces with extreme default method behavior

interface AbsurdInterface {
    // TODO: DECLARE ABSURD ABSTRACT METHODS
    // HINT: Abstract methods with absurd requirements
    // You need methods:
    // - bendReality() that returns String
    // - calculateImpossible() that returns double
    
    // TODO: DECLARE ABSURD DEFAULT METHODS
    // HINT: Default methods with absurd behavior
    // You need methods:
    // - increaseAbsurdity() that returns "Absurdity increased by " + Math.random()
    // - addChaos() that returns "Chaos factor: " + (Math.random() * 1000)
    // - getQuantumState() that returns "quantum superposition"
}

interface QuantumInterface extends AbsurdInterface {
    // TODO: DECLARE QUANTUM ABSTRACT METHODS
    // HINT: Abstract methods with quantum behavior
    // You need methods:
    // - observe() that returns String
    // - collapse() that returns boolean
    
    // TODO: DECLARE QUANTUM DEFAULT METHODS
    // HINT: Default methods that override parent's absurd methods
    // You need methods:
    // - increaseAbsurdity() that returns "Quantum absurdity: " + Math.PI
    // - getQuantumState() that returns "entangled quantum state"
}

interface ChaosInterface extends QuantumInterface {
    // TODO: DECLARE CHAOS ABSTRACT METHODS
    // HINT: Abstract methods with chaos behavior
    // You need methods:
    // - addChaos() that returns String
    // - calculateChaosFactor() that returns double
    
    // TODO: DECLARE CHAOS DEFAULT METHODS
    // HINT: Default methods that override parent's methods
    // You need methods:
    // - addChaos() that returns "Chaos multiplied by " + Math.E
    // - getQuantumState() that returns "chaotic quantum state"
}

// TODO: CREATE ABSURD CLASS IMPLEMENTING THE INTERFACE CHAIN
// HINT: Implement ChaosInterface and inherit all absurd default methods
// You need a class:
// - AbsurdEntity that implements ChaosInterface

class AbsurdEntity implements ChaosInterface {
    // TODO: DECLARE ABSURD PRIVATE FIELDS
    // HINT: Use private for extreme encapsulation
    // You need fields:
    // - realityLevel (int)
    // - quantumState (String)
    // - chaosFactor (double)
    // - absurdityLevel (double)
    
    // TODO: CREATE ABSURD CONSTRUCTOR
    // HINT: Initialize with absurd values
    
    // TODO: IMPLEMENT ALL ABSURD ABSTRACT METHODS
    // HINT: Override all abstract methods from the inheritance chain
    // - bendReality() returns "reality bent to level " + realityLevel
    // - calculateImpossible() returns Math.PI * realityLevel
    // - observe() returns "observed quantum state: " + quantumState
    // - collapse() returns Math.random() > 0.5
    // - addChaos() returns "chaos added with factor " + chaosFactor
    // - calculateChaosFactor() returns chaosFactor * Math.random()
    
    // TODO: OPTIONALLY OVERRIDE DEFAULT METHODS
    // HINT: Override getQuantumState() to return "absurd quantum chaos state"
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceDefaultMethodsDemo {
    public static void main(String[] args) {
        System.out.println("=== INTERFACE DEFAULT METHODS DEMONSTRATION ===\n");
        
        // Test Exercise 1: Basic Default Method Implementation
        System.out.println("--- Exercise 1: Basic Default Method Implementation ---");
        // TODO: CREATE CONSOLE LOGGER OBJECT AND TEST
        // HINT: Create ConsoleLogger object, call log(), format(), logWithTimestamp()
        
        // Test Exercise 2: Default Method Inheritance Chain
        System.out.println("\n--- Exercise 2: Default Method Inheritance Chain ---");
        // TODO: CREATE GOLDEN RETRIEVER OBJECT AND TEST
        // HINT: Create GoldenRetriever object, call makeSound(), giveBirth(), wagTail(), sleep()
        
        // Test Exercise 3: Default Method Overriding
        System.out.println("\n--- Exercise 3: Default Method Overriding ---");
        // TODO: CREATE SCIENTIFIC CALCULATOR OBJECT AND TEST
        // HINT: Create ScientificCalculator object, call calculate(), power(), validateInput(), formatResult()
        
        // Test Exercise 4: Default Method with Abstract Methods
        System.out.println("\n--- Exercise 4: Default Method with Abstract Methods ---");
        // TODO: CREATE DATA MANAGER OBJECT AND TEST
        // HINT: Create DataManager object, call process(), analyze(), processWithValidation(), analyzeWithReport()
        
        // Test Exercise 5: Absurd Default Methods
        System.out.println("\n--- Exercise 5: Absurd Default Methods ---");
        // TODO: CREATE ABSURD ENTITY OBJECT AND TEST
        // HINT: Create AbsurdEntity object, test all absurd methods and default methods
        
        System.out.println("\n=== INTERFACE DEFAULT METHODS DEMONSTRATION COMPLETE ===");
    }
}

/*
 * HINTS FOR IMPLEMENTATION:
 * 
 * 1. Default methods provide default implementation in interfaces
 * 2. Default methods can be overridden by implementing classes
 * 3. Default methods can call abstract methods in the same interface
 * 4. Interface inheritance allows default methods to be inherited
 * 5. Default methods can be overridden in child interfaces
 * 6. Default methods help evolve interfaces without breaking existing code
 * 7. Default methods enable multiple inheritance of behavior
 * 8. Default methods can have complex logic and state
 * 9. Integration with polymorphism allows treating objects as interface type
 * 10. Absurd scenarios help understand extreme cases of default method behavior
 */

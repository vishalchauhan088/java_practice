/*
 * TASK: Interface Debugging Challenges - Fix Implementation Issues
 * 
 * LEARNING OBJECTIVES:
 * - Identify common interface implementation bugs
 * - Fix method signature mismatches
 * - Debug default method conflicts
 * - Resolve interface inheritance issues
 * - Practice interface debugging techniques
 * 
 * EXERCISES TO COMPLETE:
 * 1. Fix method signature mismatch in Calculator interface
 * 2. Debug default method conflict in Logger interface
 * 3. Resolve interface inheritance problem in Vehicle hierarchy
 * 4. Fix functional interface implementation bug
 * 5. Debug interface composition issue
 * 
 * HINT: Pay attention to method signatures, inheritance relationships, and interface contracts!
 */

import java.util.*;

// ===== EXERCISE 1: Fix Method Signature Mismatch =====
// TASK: The Calculator interface has a method signature mismatch. Find and fix it.

interface Calculator {
    int add(int a, int b);
    int subtract(int a, int b);
    int multiply(int a, int b);
    double divide(int a, int b);
}

class BasicCalculator implements Calculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }
    
    @Override
    public int subtract(int a, int b) {
        return a - b;
    }
    
    @Override
    public int multiply(int a, int b) {
        return a * b;
    }
    
    // BUG: This method has a signature mismatch
    // TODO: FIX THE METHOD SIGNATURE
    // HINT: Check the return type in the interface
    @Override
    public int divide(int a, int b) {
        // TODO: FIX THE RETURN TYPE TO MATCH THE INTERFACE
        // The interface expects double, but this returns int
        return a / b;
    }
}

// ===== EXERCISE 2: Debug Default Method Conflict =====
// TASK: The Logger interface has a default method conflict. Resolve it.

interface Logger {
    void log(String message);
    
    default void logError(String error) {
        log("ERROR: " + error);
    }
    
    default void logInfo(String info) {
        log("INFO: " + info);
    }
}

interface AdvancedLogger {
    void log(String message);
    
    default void logError(String error) {
        log("***ERROR*** " + error);
    }
    
    default void logWarning(String warning) {
        log("WARNING: " + warning);
    }
}

// BUG: This class has a default method conflict
// TODO: FIX THE DEFAULT METHOD CONFLICT
// HINT: You need to override the conflicting method
class ConsoleLogger implements Logger, AdvancedLogger {
    @Override
    public void log(String message) {
        System.out.println("[" + System.currentTimeMillis() + "] " + message);
    }
    
    // TODO: RESOLVE THE DEFAULT METHOD CONFLICT
    // Both Logger and AdvancedLogger have logError default methods
    // You need to override logError to resolve the conflict
}

// ===== EXERCISE 3: Resolve Interface Inheritance Problem =====
// TASK: The Vehicle interface hierarchy has an inheritance issue. Fix it.

interface Vehicle {
    void start();
    void stop();
    String getType();
}

interface Car extends Vehicle {
    void drive();
    void park();
}

interface ElectricCar extends Car {
    void charge();
    int getBatteryLevel();
}

// BUG: This class has an interface inheritance problem
// TODO: FIX THE INTERFACE IMPLEMENTATION
// HINT: Check which interfaces need to be implemented
class Tesla implements ElectricCar {
    private int batteryLevel = 100;
    
    @Override
    public void start() {
        System.out.println("Tesla starting silently");
    }
    
    @Override
    public void stop() {
        System.out.println("Tesla stopping");
    }
    
    @Override
    public String getType() {
        return "Electric Car";
    }
    
    @Override
    public void drive() {
        System.out.println("Tesla driving");
    }
    
    @Override
    public void park() {
        System.out.println("Tesla auto-parking");
    }
    
    @Override
    public void charge() {
        System.out.println("Tesla charging");
        batteryLevel = 100;
    }
    
    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }
    
    // TODO: IMPLEMENT MISSING METHODS
    // Check if all required methods from the interface hierarchy are implemented
}

// ===== EXERCISE 4: Fix Functional Interface Implementation Bug =====
// TASK: The functional interface has an implementation bug. Find and fix it.

@FunctionalInterface
interface StringTransformer {
    String transform(String input);
    
    // BUG: This default method violates functional interface rules
    // TODO: FIX THE FUNCTIONAL INTERFACE
    // HINT: Functional interfaces can have only one abstract method
    default String reverse(String input) {
        return new StringBuilder(input).reverse().toString();
    }
}

class StringProcessor {
    private StringTransformer transformer;
    
    public StringProcessor(StringTransformer transformer) {
        this.transformer = transformer;
    }
    
    public String process(String input) {
        // BUG: This method has a potential null pointer issue
        // TODO: FIX THE NULL POINTER ISSUE
        // HINT: Check if transformer is null before calling it
        return transformer.transform(input);
    }
    
    public void setTransformer(StringTransformer transformer) {
        this.transformer = transformer;
    }
}

// ===== EXERCISE 5: Debug Interface Composition Issue =====
// TASK: The interface composition has a bug. Find and fix it.

interface Readable {
    String read();
    boolean isReadable();
}

interface Writable {
    void write(String content);
    boolean isWritable();
}

interface Editable extends Readable, Writable {
    void edit(String newContent);
    void delete();
}

// BUG: This class has an interface composition issue
// TODO: FIX THE INTERFACE COMPOSITION
// HINT: Check if all methods from all interfaces are implemented
class Document implements Editable {
    private String content;
    private boolean isReadOnly;
    
    public Document(String initialContent) {
        this.content = initialContent;
        this.isReadOnly = false;
    }
    
    @Override
    public String read() {
        return content;
    }
    
    @Override
    public boolean isReadable() {
        return true;
    }
    
    @Override
    public void write(String content) {
        if (!isReadOnly) {
            this.content = content;
        }
    }
    
    @Override
    public boolean isWritable() {
        return !isReadOnly;
    }
    
    @Override
    public void edit(String newContent) {
        if (!isReadOnly) {
            content += " " + newContent;
        }
    }
    
    @Override
    public void delete() {
        if (!isReadOnly) {
            content = "";
        }
    }
    
    // TODO: IMPLEMENT MISSING METHODS
    // Check if all methods from Readable, Writable, and Editable are implemented
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceDebuggingChallenges {
    public static void main(String[] args) {
        System.out.println("=== Interface Debugging Challenges ===");
        
        // TODO: UNCOMMENT AND FIX EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Method Signature Mismatch
        /*
        System.out.println("\n--- Testing Method Signature Mismatch ---");
        Calculator calc = new BasicCalculator();
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("10 / 3 = " + calc.divide(10, 3)); // Should return double
        */
        
        // Test Exercise 2: Default Method Conflict
        /*
        System.out.println("\n--- Testing Default Method Conflict ---");
        ConsoleLogger logger = new ConsoleLogger();
        logger.log("Regular message");
        logger.logError("Something went wrong!");
        logger.logInfo("System started");
        logger.logWarning("Low memory");
        */
        
        // Test Exercise 3: Interface Inheritance Problem
        /*
        System.out.println("\n--- Testing Interface Inheritance ---");
        Tesla tesla = new Tesla();
        tesla.start();
        tesla.drive();
        tesla.charge();
        System.out.println("Battery level: " + tesla.getBatteryLevel() + "%");
        tesla.stop();
        */
        
        // Test Exercise 4: Functional Interface Implementation
        /*
        System.out.println("\n--- Testing Functional Interface ---");
        StringTransformer upperCase = String::toUpperCase;
        StringTransformer reverse = StringTransformer::reverse;
        
        StringProcessor processor = new StringProcessor(upperCase);
        System.out.println("Processed: " + processor.process("hello"));
        
        processor.setTransformer(reverse);
        System.out.println("Reversed: " + processor.process("hello"));
        */
        
        // Test Exercise 5: Interface Composition
        /*
        System.out.println("\n--- Testing Interface Composition ---");
        Document doc = new Document("Initial content");
        System.out.println("Readable: " + doc.isReadable());
        System.out.println("Writable: " + doc.isWritable());
        System.out.println("Content: " + doc.read());
        
        doc.write("New content");
        doc.edit("Additional text");
        System.out.println("After edit: " + doc.read());
        
        doc.delete();
        System.out.println("After delete: " + doc.read());
        */
        
        System.out.println("\n=== All interface debugging exercises completed! ===");
    }
}

// ===== DEBUGGING HINTS =====

/*
 * HINT 1: Method Signature Mismatch
 * - Check return types match exactly
 * - Verify parameter types and order
 * - Look for missing @Override annotations
 * - Ensure visibility modifiers match
 */

/*
 * HINT 2: Default Method Conflict
 * - When implementing multiple interfaces with same default method
 * - You must override the conflicting method
 * - Choose which implementation to use or create your own
 * - Use super.interfaceName.methodName() to call specific implementation
 */

/*
 * HINT 3: Interface Inheritance Problem
 * - Check the entire inheritance hierarchy
 * - Implement all methods from all interfaces in the chain
 * - Don't forget methods from parent interfaces
 * - Use @Override to catch signature errors
 */

/*
 * HINT 4: Functional Interface Implementation
 * - Functional interfaces can have only one abstract method
 * - Default methods don't count toward the abstract method limit
 * - Check for null references before calling methods
 * - Use defensive programming techniques
 */

/*
 * HINT 5: Interface Composition Issue
 * - When implementing an interface that extends others
 * - You must implement ALL methods from ALL interfaces in the hierarchy
 * - Check for missing method implementations
 * - Verify method signatures match exactly
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Complex Interface Hierarchy Bug
 * 
 * Create a complex interface hierarchy with multiple levels
 * and find a subtle bug where a method is not properly overridden
 * due to parameter type variance.
 */

/*
 * ADVANCED CHALLENGE 2: Interface Method Resolution Bug
 * 
 * Create a scenario where the Java compiler cannot resolve
 * which default method to call due to ambiguous inheritance.
 */

/*
 * ADVANCED CHALLENGE 3: Interface Contract Violation
 * 
 * Implement an interface but violate its implicit contract
 * (e.g., implementing Comparable but not maintaining consistency
 * with equals method).
 */

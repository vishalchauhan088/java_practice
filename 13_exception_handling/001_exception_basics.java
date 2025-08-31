/*
 * TASK: Master the fundamentals of Java Exception Handling
 * 
 * LEARNING OBJECTIVES:
 * - Understand exception hierarchy and types (checked vs unchecked)
 * - Master try-catch-finally blocks and their usage
 * - Create custom exceptions and exception handling strategies
 * - Work with multiple catch blocks and exception chaining
 * - Implement proper exception handling patterns
 * - Practice defensive programming techniques
 * 
 * EXERCISES TO COMPLETE:
 * 1. Implement basic try-catch blocks for different exceptions
 * 2. Create custom exception classes with meaningful messages
 * 3. Handle multiple exceptions with multiple catch blocks
 * 4. Implement finally blocks for resource cleanup
 * 5. Create exception handling for file operations
 * 6. Build exception handling for mathematical operations
 * 7. Implement exception handling for array operations
 * 8. Create exception handling for string operations
 * 9. Build absurd exception scenarios
 * 10. Debug exception handling issues
 */

import java.io.*;
import java.util.*;

public class ExceptionBasics {
    
    // TODO: Exercise 1 - Basic try-catch blocks
    // HINT: Use try-catch for ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException
    // TASK: Create methods that demonstrate different types of exceptions and their handling
    
    // TODO: Exercise 2 - Custom exception classes
    // HINT: Extend Exception or RuntimeException, add constructors, meaningful messages
    // TASK: Create custom exceptions for specific business logic scenarios
    
    // TODO: Exercise 3 - Multiple catch blocks
    // HINT: Use catch blocks in order from most specific to most general
    // TASK: Handle different types of exceptions with appropriate catch blocks
    
    // TODO: Exercise 4 - Finally blocks for resource cleanup
    // HINT: Use finally for cleanup operations, demonstrate with file operations
    // TASK: Implement proper resource cleanup regardless of exception occurrence
    
    // TODO: Exercise 5 - Exception handling for file operations
    // HINT: Handle FileNotFoundException, IOException, SecurityException
    // TASK: Create robust file handling with proper exception management
    
    // TODO: Exercise 6 - Exception handling for mathematical operations
    // HINT: Handle ArithmeticException, NumberFormatException, IllegalArgumentException
    // TASK: Implement safe mathematical operations with exception handling
    
    // TODO: Exercise 7 - Exception handling for array operations
    // HINT: Handle ArrayIndexOutOfBoundsException, NullPointerException
    // TASK: Create safe array manipulation with proper error handling
    
    // TODO: Exercise 8 - Exception handling for string operations
    // HINT: Handle StringIndexOutOfBoundsException, NumberFormatException
    // TASK: Implement safe string processing with exception handling
    
    // TODO: Exercise 9 - Absurd exception scenarios
    // HINT: Think of extreme cases - infinite recursion, impossible conditions
    // TASK: Create bizarre but valid exception handling scenarios
    
    // TODO: Exercise 10 - Debug exception handling issues
    // HINT: Look for missing catch blocks, improper exception order, resource leaks
    // TASK: Identify and fix common exception handling mistakes
    
    public static void main(String[] args) {
        System.out.println("=== EXCEPTION HANDLING BASICS EXERCISES ===");
        
        // Test your implementations here
        testBasicTryCatch();
        testCustomExceptions();
        testMultipleCatchBlocks();
        testFinallyBlocks();
        testFileExceptionHandling();
        testMathExceptionHandling();
        testArrayExceptionHandling();
        testStringExceptionHandling();
        testAbsurdExceptionScenarios();
        testExceptionDebugging();
    }
    
    // Test methods - implement these to verify your solutions
    private static void testBasicTryCatch() {
        System.out.println("\n--- Testing Basic Try-Catch ---");
        // TODO: Test different exception types with try-catch blocks
        // TODO: Verify exceptions are caught and handled properly
    }
    
    private static void testCustomExceptions() {
        System.out.println("\n--- Testing Custom Exceptions ---");
        // TODO: Test custom exception classes with meaningful messages
        // TODO: Verify custom exceptions work correctly
    }
    
    private static void testMultipleCatchBlocks() {
        System.out.println("\n--- Testing Multiple Catch Blocks ---");
        // TODO: Test multiple catch blocks with different exception types
        // TODO: Verify correct exception handling order
    }
    
    private static void testFinallyBlocks() {
        System.out.println("\n--- Testing Finally Blocks ---");
        // TODO: Test finally blocks for resource cleanup
        // TODO: Verify cleanup occurs regardless of exception
    }
    
    private static void testFileExceptionHandling() {
        System.out.println("\n--- Testing File Exception Handling ---");
        // TODO: Test file operations with exception handling
        // TODO: Verify proper file error handling
    }
    
    private static void testMathExceptionHandling() {
        System.out.println("\n--- Testing Math Exception Handling ---");
        // TODO: Test mathematical operations with exception handling
        // TODO: Verify safe mathematical calculations
    }
    
    private static void testArrayExceptionHandling() {
        System.out.println("\n--- Testing Array Exception Handling ---");
        // TODO: Test array operations with exception handling
        // TODO: Verify safe array manipulation
    }
    
    private static void testStringExceptionHandling() {
        System.out.println("\n--- Testing String Exception Handling ---");
        // TODO: Test string operations with exception handling
        // TODO: Verify safe string processing
    }
    
    private static void testAbsurdExceptionScenarios() {
        System.out.println("\n--- Testing Absurd Exception Scenarios ---");
        // TODO: Test your bizarre exception scenarios
        // TODO: Verify they work as expected
    }
    
    private static void testExceptionDebugging() {
        System.out.println("\n--- Testing Exception Debugging ---");
        // TODO: Test scenarios that might cause exception handling issues
        // TODO: Verify your fixes work correctly
    }
}

// TODO: Implement your exception handling classes and methods below this line

/*
 * SAMPLE SOLUTION STRUCTURES (for reference):
 * 
 * // Custom Exception Classes
 * class CustomBusinessException extends Exception {
 *     public CustomBusinessException(String message) {
 *         super(message);
 *     }
 *     
 *     public CustomBusinessException(String message, Throwable cause) {
 *         super(message, cause);
 *     }
 * }
 * 
 * class ValidationException extends RuntimeException {
 *     public ValidationException(String message) {
 *         super(message);
 *     }
 * }
 * 
 * // Basic Try-Catch Example
 * public static int safeDivision(int a, int b) {
 *     try {
 *         return a / b;
 *     } catch (ArithmeticException e) {
 *         System.out.println("Division by zero: " + e.getMessage());
 *         return 0; // Default value
 *     }
 * }
 * 
 * // Multiple Catch Blocks
 * public static void processArray(int[] array, int index) {
 *     try {
 *         if (array == null) {
 *             throw new NullPointerException("Array is null");
 *         }
 *         System.out.println("Value at index " + index + ": " + array[index]);
 *     } catch (NullPointerException e) {
 *         System.out.println("Null pointer error: " + e.getMessage());
 *     } catch (ArrayIndexOutOfBoundsException e) {
 *         System.out.println("Index out of bounds: " + e.getMessage());
 *     } catch (Exception e) {
 *         System.out.println("Unexpected error: " + e.getMessage());
 *     }
 * }
 * 
 * // Finally Block Example
 * public static void readFileWithFinally(String filename) {
 *     FileReader reader = null;
 *     try {
 *         reader = new FileReader(filename);
 *         // Read file content
 *         System.out.println("File read successfully");
 *     } catch (FileNotFoundException e) {
 *         System.out.println("File not found: " + e.getMessage());
 *     } finally {
 *         if (reader != null) {
 *             try {
 *                 reader.close();
 *                 System.out.println("File reader closed");
 *             } catch (IOException e) {
 *                 System.out.println("Error closing file: " + e.getMessage());
 *             }
 *         }
 *     }
 * }
 */

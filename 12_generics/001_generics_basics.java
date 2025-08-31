/*
 * TASK: Master the fundamentals of Java Generics
 * 
 * LEARNING OBJECTIVES:
 * - Understand generic type parameters and type safety
 * - Create generic classes and methods
 * - Work with bounded type parameters
 * - Understand type erasure and its implications
 * - Practice with basic generic collections
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create a generic Box class that can hold any type
 * 2. Implement a generic Pair class for two values
 * 3. Create generic methods for finding maximum values
 * 4. Build a generic Stack implementation
 * 5. Implement bounded type parameters for numeric operations
 * 6. Create a generic utility class with multiple type parameters
 * 7. Build a generic cache system
 * 8. Implement generic factory pattern
 * 9. Create absurd generic scenarios
 * 10. Debug generic type issues
 */

public class GenericsBasics {
    
    // TODO: Exercise 1 - Create a generic Box class
    // HINT: Use <T> as type parameter, private T content field, getter/setter methods
    // TASK: Implement a Box class that can hold any type of object safely
    
    // TODO: Exercise 2 - Create a generic Pair class
    // HINT: Use two type parameters <T, U>, private fields for first and second
    // TASK: Implement a Pair class that can hold two different types
    
    // TODO: Exercise 3 - Generic methods for finding maximum
    // HINT: Use <T extends Comparable<T>>, implement compareTo logic
    // TASK: Create methods to find maximum of 2, 3, or array of comparable objects
    
    // TODO: Exercise 4 - Generic Stack implementation
    // HINT: Use ArrayList<T> internally, push(), pop(), peek(), isEmpty() methods
    // TASK: Implement a type-safe stack with basic operations
    
    // TODO: Exercise 5 - Bounded type parameters
    // HINT: Use <T extends Number>, work with intValue(), doubleValue() methods
    // TASK: Create numeric operations that work with any Number type
    
    // TODO: Exercise 6 - Generic utility class
    // HINT: Use multiple type parameters <K, V, R>, static methods
    // TASK: Create utility methods for type conversion and transformation
    
    // TODO: Exercise 7 - Generic cache system
    // HINT: Use HashMap<K, V>, implement put(), get(), containsKey() methods
    // TASK: Build a type-safe cache with expiration functionality
    
    // TODO: Exercise 8 - Generic factory pattern
    // HINT: Use Supplier<T> functional interface, create factory methods
    // TASK: Implement factory pattern with generic type creation
    
    // TODO: Exercise 9 - Absurd generic scenarios
    // HINT: Think of extreme cases - nested generics, recursive types, wild combinations
    // TASK: Create bizarre but valid generic structures
    
    // TODO: Exercise 10 - Debug generic type issues
    // HINT: Look for type erasure problems, casting issues, raw type warnings
    // TASK: Identify and fix common generic programming mistakes
    
    public static void main(String[] args) {
        System.out.println("=== GENERICS BASICS EXERCISES ===");
        
        // Test your implementations here
        testBoxClass();
        testPairClass();
        testGenericMethods();
        testGenericStack();
        testBoundedTypes();
        testGenericUtility();
        testGenericCache();
        testGenericFactory();
        testAbsurdGenerics();
        testGenericDebugging();
    }
    
    // Test methods - implement these to verify your solutions
    private static void testBoxClass() {
        System.out.println("\n--- Testing Box Class ---");
        // TODO: Create Box<String>, Box<Integer>, Box<Double> instances
        // TODO: Test storing and retrieving different types
    }
    
    private static void testPairClass() {
        System.out.println("\n--- Testing Pair Class ---");
        // TODO: Create Pair<String, Integer>, Pair<Double, Boolean> instances
        // TODO: Test accessing first and second elements
    }
    
    private static void testGenericMethods() {
        System.out.println("\n--- Testing Generic Methods ---");
        // TODO: Test max() methods with Integer, String, Double arrays
        // TODO: Verify correct maximum values are returned
    }
    
    private static void testGenericStack() {
        System.out.println("\n--- Testing Generic Stack ---");
        // TODO: Create Stack<String>, Stack<Integer> instances
        // TODO: Test push, pop, peek operations
        // TODO: Test empty stack behavior
    }
    
    private static void testBoundedTypes() {
        System.out.println("\n--- Testing Bounded Types ---");
        // TODO: Test numeric operations with Integer, Double, Long
        // TODO: Verify calculations work correctly
    }
    
    private static void testGenericUtility() {
        System.out.println("\n--- Testing Generic Utility ---");
        // TODO: Test utility methods with different type combinations
        // TODO: Verify transformations work correctly
    }
    
    private static void testGenericCache() {
        System.out.println("\n--- Testing Generic Cache ---");
        // TODO: Create cache with String keys and Integer values
        // TODO: Test put, get, containsKey operations
    }
    
    private static void testGenericFactory() {
        System.out.println("\n--- Testing Generic Factory ---");
        // TODO: Test factory methods for creating different types
        // TODO: Verify objects are created correctly
    }
    
    private static void testAbsurdGenerics() {
        System.out.println("\n--- Testing Absurd Generics ---");
        // TODO: Test your bizarre generic structures
        // TODO: Verify they compile and work as expected
    }
    
    private static void testGenericDebugging() {
        System.out.println("\n--- Testing Generic Debugging ---");
        // TODO: Test scenarios that might cause type issues
        // TODO: Verify your fixes work correctly
    }
}

// TODO: Implement your generic classes and methods below this line
// Start with the Box class and work through each exercise systematically

/*
 * SAMPLE SOLUTION STRUCTURE (for reference):
 * 
 * class Box<T> {
 *     private T content;
 *     
 *     public void set(T content) { this.content = content; }
 *     public T get() { return content; }
 * }
 * 
 * class Pair<T, U> {
 *     private T first;
 *     private U second;
 *     
 *     public Pair(T first, U second) {
 *         this.first = first;
 *         this.second = second;
 *     }
 *     
 *     public T getFirst() { return first; }
 *     public U getSecond() { return second; }
 * }
 * 
 * public static <T extends Comparable<T>> T max(T a, T b) {
 *     return a.compareTo(b) > 0 ? a : b;
 * }
 */

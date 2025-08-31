/*
 * TASK: Functional Programming with Interfaces - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Implement functional interfaces with lambda expressions
 * - Use method references and constructor references
 * - Create custom functional interfaces
 * - Practice function composition and currying
 * - Understand higher-order functions with interfaces
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create custom functional interfaces for different operations
 * 2. Implement lambda expressions for mathematical operations
 * 3. Use method references for string processing
 * 4. Build function composition with interfaces
 * 5. Create higher-order functions using interfaces
 * 
 * HINT: Focus on how interfaces enable functional programming patterns in Java!
 */

import java.util.*;
import java.util.function.*;

// ===== EXERCISE 1: Custom Functional Interfaces =====
// TASK: Create custom functional interfaces for different operations

// TODO: CREATE CUSTOM FUNCTIONAL INTERFACES
// HINT: Use @FunctionalInterface annotation and create interfaces for:
// 1. TriFunction<T, U, V, R> - takes 3 parameters, returns R
// 2. QuadFunction<T, U, V, W, R> - takes 4 parameters, returns R
// 3. Predicate2<T, U> - takes 2 parameters, returns boolean
// 4. Consumer2<T, U> - takes 2 parameters, returns void
// 5. Supplier2<T, U, R> - takes 2 parameters, returns R

@FunctionalInterface
interface TriFunction<T, U, V, R> {
    // TODO: DEFINE THE FUNCTIONAL INTERFACE
    // Should have one abstract method that takes 3 parameters and returns R
}

@FunctionalInterface
interface QuadFunction<T, U, V, W, R> {
    // TODO: DEFINE THE FUNCTIONAL INTERFACE
    // Should have one abstract method that takes 4 parameters and returns R
}

@FunctionalInterface
interface Predicate2<T, U> {
    // TODO: DEFINE THE FUNCTIONAL INTERFACE
    // Should have one abstract method that takes 2 parameters and returns boolean
}

@FunctionalInterface
interface Consumer2<T, U> {
    // TODO: DEFINE THE FUNCTIONAL INTERFACE
    // Should have one abstract method that takes 2 parameters and returns void
}

@FunctionalInterface
interface Supplier2<T, U, R> {
    // TODO: DEFINE THE FUNCTIONAL INTERFACE
    // Should have one abstract method that takes 2 parameters and returns R
}

// ===== EXERCISE 2: Lambda Expressions for Mathematical Operations =====
// TASK: Implement mathematical operations using functional interfaces

class MathOperations {
    // TODO: IMPLEMENT MATHEMATICAL OPERATIONS USING LAMBDAS
    // HINT: Create static methods that return functional interfaces
    
    public static BinaryOperator<Integer> getAddition() {
        // TODO: RETURN A LAMBDA FOR ADDITION
        // Should add two integers
    }
    
    public static BinaryOperator<Integer> getMultiplication() {
        // TODO: RETURN A LAMBDA FOR MULTIPLICATION
        // Should multiply two integers
    }
    
    public static BinaryOperator<Double> getDivision() {
        // TODO: RETURN A LAMBDA FOR DIVISION
        // Should divide first number by second (handle division by zero)
    }
    
    public static Function<Integer, Integer> getSquare() {
        // TODO: RETURN A LAMBDA FOR SQUARING
        // Should square the input number
    }
    
    public static Predicate<Integer> getIsEven() {
        // TODO: RETURN A LAMBDA FOR CHECKING IF EVEN
        // Should return true if number is even
    }
    
    public static Predicate<Integer> getIsPositive() {
        // TODO: RETURN A LAMBDA FOR CHECKING IF POSITIVE
        // Should return true if number is positive
    }
    
    public static Consumer<Integer> getPrintNumber() {
        // TODO: RETURN A LAMBDA FOR PRINTING NUMBERS
        // Should print the number with a message
    }
    
    public static Supplier<Integer> getRandomNumber() {
        // TODO: RETURN A LAMBDA FOR GENERATING RANDOM NUMBERS
        // Should return a random number between 1 and 100
    }
}

// ===== EXERCISE 3: Method References for String Processing =====
// TASK: Use method references for string operations

class StringProcessor {
    // TODO: IMPLEMENT STRING PROCESSING USING METHOD REFERENCES
    // HINT: Use method references instead of lambda expressions
    
    public static Function<String, String> getUpperCase() {
        // TODO: RETURN A METHOD REFERENCE FOR TOUPPERCASE
        // Use String::toUpperCase
    }
    
    public static Function<String, String> getLowerCase() {
        // TODO: RETURN A METHOD REFERENCE FOR TOLOWERCASE
        // Use String::toLowerCase
    }
    
    public static Function<String, Integer> getLength() {
        // TODO: RETURN A METHOD REFERENCE FOR LENGTH
        // Use String::length
    }
    
    public static Predicate<String> getIsEmpty() {
        // TODO: RETURN A METHOD REFERENCE FOR ISEMPTY
        // Use String::isEmpty
    }
    
    public static Consumer<String> getPrintString() {
        // TODO: RETURN A METHOD REFERENCE FOR PRINTING
        // Use System.out::println
    }
    
    public static Supplier<String> getEmptyString() {
        // TODO: RETURN A METHOD REFERENCE FOR EMPTY STRING
        // Use String::new
    }
    
    public static Function<String, String[]> getSplitBySpace() {
        // TODO: RETURN A METHOD REFERENCE FOR SPLITTING
        // Use String::split with " " as argument
    }
    
    public static Function<String, String> getTrim() {
        // TODO: RETURN A METHOD REFERENCE FOR TRIMMING
        // Use String::trim
    }
}

// ===== EXERCISE 4: Function Composition with Interfaces =====
// TASK: Build function composition using functional interfaces

class FunctionComposer {
    // TODO: IMPLEMENT FUNCTION COMPOSITION METHODS
    // HINT: Create methods that compose multiple functions
    
    public static <T, U, V> Function<T, V> compose(Function<T, U> f, Function<U, V> g) {
        // TODO: IMPLEMENT FUNCTION COMPOSITION
        // Should return a function that applies f first, then g
    }
    
    public static <T> Function<T, T> composeMany(List<Function<T, T>> functions) {
        // TODO: IMPLEMENT MULTIPLE FUNCTION COMPOSITION
        // Should compose all functions in the list
    }
    
    public static <T, U, V, W> Function<T, W> composeThree(
            Function<T, U> f, Function<U, V> g, Function<V, W> h) {
        // TODO: IMPLEMENT THREE-FUNCTION COMPOSITION
        // Should compose three functions: f -> g -> h
    }
    
    public static <T> Predicate<T> andPredicates(Predicate<T> p1, Predicate<T> p2) {
        // TODO: IMPLEMENT PREDICATE AND COMPOSITION
        // Should return a predicate that is true when both p1 and p2 are true
    }
    
    public static <T> Predicate<T> orPredicates(Predicate<T> p1, Predicate<T> p2) {
        // TODO: IMPLEMENT PREDICATE OR COMPOSITION
        // Should return a predicate that is true when either p1 or p2 is true
    }
    
    public static <T> Consumer<T> chainConsumers(Consumer<T> c1, Consumer<T> c2) {
        // TODO: IMPLEMENT CONSUMER CHAINING
        // Should return a consumer that executes c1 then c2
    }
}

// ===== EXERCISE 5: Higher-Order Functions with Interfaces =====
// TASK: Create higher-order functions using functional interfaces

class HigherOrderFunctions {
    // TODO: IMPLEMENT HIGHER-ORDER FUNCTIONS
    // HINT: Create functions that take or return other functions
    
    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        // TODO: IMPLEMENT FUNCTION MEMOIZATION
        // Should cache results to avoid recomputation
        // Use a Map to store computed results
    }
    
    public static <T> Function<T, T> repeat(Function<T, T> function, int times) {
        // TODO: IMPLEMENT FUNCTION REPETITION
        // Should apply the function 'times' number of times
    }
    
    public static <T, R> Function<List<T>, List<R>> map(Function<T, R> function) {
        // TODO: IMPLEMENT MAP FUNCTION
        // Should apply the function to each element in the list
    }
    
    public static <T> Function<List<T>, List<T>> filter(Predicate<T> predicate) {
        // TODO: IMPLEMENT FILTER FUNCTION
        // Should filter list elements based on the predicate
    }
    
    public static <T, R> Function<List<T>, R> reduce(BinaryOperator<R> operator, R initial) {
        // TODO: IMPLEMENT REDUCE FUNCTION
        // Should reduce a list to a single value using the operator
    }
    
    public static <T, U, R> Function<Function<T, U>, Function<U, R>> curry(
            BiFunction<T, U, R> function, T firstArg) {
        // TODO: IMPLEMENT FUNCTION CURRYING
        // Should partially apply the first argument to the function
    }
    
    public static <T> Function<T, T> identity() {
        // TODO: IMPLEMENT IDENTITY FUNCTION
        // Should return a function that returns its input unchanged
    }
    
    public static <T, R> Function<T, R> constant(R value) {
        // TODO: IMPLEMENT CONSTANT FUNCTION
        // Should return a function that always returns the given value
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceFunctionalProgramming {
    public static void main(String[] args) {
        System.out.println("=== Functional Programming with Interfaces Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Custom Functional Interfaces
        /*
        System.out.println("\n--- Testing Custom Functional Interfaces ---");
        TriFunction<Integer, Integer, Integer, Integer> addThree = (a, b, c) -> a + b + c;
        QuadFunction<String, String, String, String, String> concatFour = (a, b, c, d) -> a + b + c + d;
        Predicate2<Integer, Integer> isGreater = (a, b) -> a > b;
        
        System.out.println("Add three numbers: " + addThree.apply(1, 2, 3));
        System.out.println("Concat four strings: " + concatFour.apply("A", "B", "C", "D"));
        System.out.println("Is 5 greater than 3: " + isGreater.test(5, 3));
        */
        
        // Test Exercise 2: Lambda Expressions for Math Operations
        /*
        System.out.println("\n--- Testing Math Operations ---");
        BinaryOperator<Integer> add = MathOperations.getAddition();
        BinaryOperator<Integer> multiply = MathOperations.getMultiplication();
        Function<Integer, Integer> square = MathOperations.getSquare();
        Predicate<Integer> isEven = MathOperations.getIsEven();
        
        System.out.println("5 + 3 = " + add.apply(5, 3));
        System.out.println("4 * 6 = " + multiply.apply(4, 6));
        System.out.println("7 squared = " + square.apply(7));
        System.out.println("Is 8 even: " + isEven.test(8));
        */
        
        // Test Exercise 3: Method References for String Processing
        /*
        System.out.println("\n--- Testing String Processing ---");
        Function<String, String> toUpper = StringProcessor.getUpperCase();
        Function<String, Integer> getLength = StringProcessor.getLength();
        Predicate<String> isEmpty = StringProcessor.getIsEmpty();
        
        System.out.println("'hello' to upper: " + toUpper.apply("hello"));
        System.out.println("'world' length: " + getLength.apply("world"));
        System.out.println("Is '' empty: " + isEmpty.test(""));
        */
        
        // Test Exercise 4: Function Composition
        /*
        System.out.println("\n--- Testing Function Composition ---");
        Function<String, String> toUpper = StringProcessor.getUpperCase();
        Function<String, Integer> getLength = StringProcessor.getLength();
        Function<String, Integer> composed = FunctionComposer.compose(toUpper, getLength);
        
        System.out.println("Composed result: " + composed.apply("hello world"));
        
        Predicate<Integer> isPositive = MathOperations.getIsPositive();
        Predicate<Integer> isEven = MathOperations.getIsEven();
        Predicate<Integer> isPositiveAndEven = FunctionComposer.andPredicates(isPositive, isEven);
        
        System.out.println("Is 6 positive and even: " + isPositiveAndEven.test(6));
        */
        
        // Test Exercise 5: Higher-Order Functions
        /*
        System.out.println("\n--- Testing Higher-Order Functions ---");
        Function<Integer, Integer> expensiveFunction = n -> {
            System.out.println("Computing for: " + n);
            return n * n;
        };
        
        Function<Integer, Integer> memoized = HigherOrderFunctions.memoize(expensiveFunction);
        System.out.println("First call: " + memoized.apply(5));
        System.out.println("Second call (should be cached): " + memoized.apply(5));
        
        Function<Integer, Integer> addOne = n -> n + 1;
        Function<Integer, Integer> repeatAddOne = HigherOrderFunctions.repeat(addOne, 3);
        System.out.println("Repeat add one 3 times to 5: " + repeatAddOne.apply(5));
        
        Function<String, String> toUpper = StringProcessor.getUpperCase();
        Function<List<String>, List<String>> mapToUpper = HigherOrderFunctions.map(toUpper);
        List<String> words = Arrays.asList("hello", "world", "java");
        System.out.println("Mapped to upper: " + mapToUpper.apply(words));
        */
        
        System.out.println("\n=== All functional programming exercises completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Custom Functional Interfaces
 * - Use @FunctionalInterface annotation
 * - Define exactly one abstract method
 * - Use descriptive type parameters
 * - Consider common use cases for each interface
 */

/*
 * HINT 2: Lambda Expressions for Math Operations
 * - Use appropriate functional interface types
 * - Handle edge cases (like division by zero)
 * - Return the lambda expression directly
 * - Use clear, descriptive variable names
 */

/*
 * HINT 3: Method References for String Processing
 * - Use ClassName::methodName syntax
 * - Method references are often more readable than lambdas
 * - Consider static vs instance method references
 * - Use constructor references (ClassName::new) for suppliers
 */

/*
 * HINT 4: Function Composition
 * - Compose functions from right to left (f ∘ g = f(g(x)))
 * - Use andThen() or compose() methods when available
 * - Handle empty lists and edge cases
 * - Consider performance implications of composition
 */

/*
 * HINT 5: Higher-Order Functions
 * - Functions that take or return other functions
 * - Use generics for type safety
 * - Consider caching and optimization
 * - Handle edge cases and error conditions
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Monad Implementation
 * 
 * Create a simple Maybe monad using functional interfaces
 * that can handle null values and chain operations safely.
 */

/*
 * ADVANCED CHALLENGE 2: Lazy Evaluation
 * 
 * Implement lazy evaluation using functional interfaces
 * where computations are deferred until needed.
 */

/*
 * ADVANCED CHALLENGE 3: Functional Reactive Programming
 * 
 * Create a simple event stream system using functional
 * interfaces for event processing and transformation.
 */

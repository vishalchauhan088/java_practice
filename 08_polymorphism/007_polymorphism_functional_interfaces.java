/*
 * Functional Interfaces and Lambda Expressions with Polymorphism
 * 
 * This exercise covers:
 * - Functional interfaces (Predicate, Function, Consumer, Supplier)
 * - Lambda expressions and method references
 * - Polymorphic behavior with functional programming
 * - Stream API with polymorphism
 * - Advanced functional patterns
 * - Common pitfalls and debugging
 */

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

// ===== EXERCISE 1: Basic Functional Interfaces =====
@FunctionalInterface
interface MathOperation {
    int operate(int a, int b);
}

@FunctionalInterface
interface StringProcessor {
    String process(String input);
}

@FunctionalInterface
interface NumberValidator {
    boolean isValid(int number);
}

// ===== EXERCISE 2: Polymorphic Functional Behavior =====
class FunctionalPolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("=== Functional Interfaces with Polymorphism ===");
        
        // Different implementations of MathOperation
        MathOperation addition = (a, b) -> a + b;
        MathOperation multiplication = (a, b) -> a * b;
        MathOperation subtraction = (a, b) -> a - b;
        MathOperation division = (a, b) -> b != 0 ? a / b : 0;
        
        // Polymorphic behavior with functional interfaces
        List<MathOperation> operations = Arrays.asList(
            addition, multiplication, subtraction, division
        );
        
        int x = 10, y = 5;
        for (MathOperation op : operations) {
            System.out.println("Result: " + op.operate(x, y));
        }
        
        // ABSURD: Lambda with side effects
        List<Integer> numbers = new ArrayList<>();
        Consumer<Integer> sideEffectConsumer = n -> {
            numbers.add(n);
            System.out.println("Added: " + n);
        };
        
        sideEffectConsumer.accept(42);
        sideEffectConsumer.accept(1337);
        
        System.out.println("Numbers list: " + numbers);
    }
}

// ===== EXERCISE 3: Advanced Functional Patterns =====
class AdvancedFunctionalPatterns {
    
    // Higher-order function that returns a function
    public static Function<Integer, Function<Integer, Integer>> curryAdd() {
        return a -> b -> a + b;
    }
    
    // Function composition
    public static <T, U, V> Function<T, V> compose(Function<T, U> f, Function<U, V> g) {
        return x -> g.apply(f.apply(x));
    }
    
    // Polymorphic function that works with any type
    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
    
    // ABSURD: Recursive functional interface
    @FunctionalInterface
    interface RecursiveFunction<T> {
        T apply(T input, RecursiveFunction<T> self);
        
        default T call(T input) {
            return apply(input, this);
        }
    }
    
    public static void demonstrateAdvancedPatterns() {
        System.out.println("\n=== Advanced Functional Patterns ===");
        
        // Currying
        Function<Integer, Function<Integer, Integer>> curriedAdd = curryAdd();
        Function<Integer, Integer> addFive = curriedAdd.apply(5);
        System.out.println("Curried add 5 to 3: " + addFive.apply(3));
        
        // Function composition
        Function<String, Integer> length = String::length;
        Function<Integer, String> toString = Object::toString;
        Function<String, String> composed = compose(length, toString);
        System.out.println("Composed function: " + composed.apply("Hello"));
        
        // Polymorphic filtering
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");
        
        List<Integer> evenNumbers = filter(numbers, n -> n % 2 == 0);
        List<String> longWords = filter(words, s -> s.length() > 5);
        
        System.out.println("Even numbers: " + evenNumbers);
        System.out.println("Long words: " + longWords);
        
        // ABSURD: Recursive functional interface
        RecursiveFunction<Integer> factorial = (n, self) -> 
            n <= 1 ? 1 : n * self.call(n - 1);
        
        System.out.println("Factorial of 5: " + factorial.call(5));
    }
}

// ===== EXERCISE 4: Stream API with Polymorphism =====
class StreamPolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("\n=== Stream API with Polymorphism ===");
        
        List<Object> mixedList = Arrays.asList(
            "Hello", 42, 3.14, true, "World", 1337, 2.718, false
        );
        
        // Polymorphic stream processing
        mixedList.stream()
            .filter(obj -> obj instanceof String)
            .map(obj -> (String) obj)
            .forEach(System.out::println);
        
        mixedList.stream()
            .filter(obj -> obj instanceof Number)
            .mapToDouble(obj -> ((Number) obj).doubleValue())
            .average()
            .ifPresent(avg -> System.out.println("Average: " + avg));
        
        // ABSURD: Complex stream operations
        List<List<Object>> nestedList = Arrays.asList(
            Arrays.asList(1, "one", 1.1),
            Arrays.asList(2, "two", 2.2),
            Arrays.asList(3, "three", 3.3)
        );
        
        nestedList.stream()
            .flatMap(List::stream)
            .filter(obj -> obj instanceof String)
            .map(Object::toString)
            .mapToInt(String::length)
            .sum();
    }
}

// ===== EXERCISE 5: Custom Functional Interfaces =====
@FunctionalInterface
interface TriFunction<T, U, V, R> {
    R apply(T t, U u, V v);
}

@FunctionalInterface
interface QuadFunction<T, U, V, W, R> {
    R apply(T t, U u, V v, W w);
}

class CustomFunctionalInterfaces {
    public static void demonstrate() {
        System.out.println("\n=== Custom Functional Interfaces ===");
        
        // Three-parameter function
        TriFunction<Integer, Integer, Integer, Integer> volume = 
            (length, width, height) -> length * width * height;
        
        System.out.println("Volume: " + volume.apply(3, 4, 5));
        
        // Four-parameter function
        QuadFunction<String, String, String, String, String> concatenate = 
            (a, b, c, d) -> a + b + c + d;
        
        System.out.println("Concatenated: " + concatenate.apply("A", "B", "C", "D"));
        
        // ABSURD: Self-modifying function
        List<String> mutableList = new ArrayList<>();
        Consumer<String> selfModifying = s -> {
            mutableList.add(s);
            if (mutableList.size() > 3) {
                mutableList.remove(0);
            }
        };
        
        Arrays.asList("A", "B", "C", "D", "E").forEach(selfModifying);
        System.out.println("Self-modified list: " + mutableList);
    }
}

// ===== EXERCISE 6: Method References and Polymorphism =====
class MethodReferenceDemo {
    public static void demonstrate() {
        System.out.println("\n=== Method References with Polymorphism ===");
        
        // Static method references
        Function<String, Integer> parseInt = Integer::parseInt;
        Function<String, String> toUpperCase = String::toUpperCase;
        
        // Instance method references
        List<String> names = Arrays.asList("alice", "bob", "charlie");
        names.stream()
            .map(String::toUpperCase)
            .forEach(System.out::println);
        
        // Constructor references
        Supplier<ArrayList<String>> listSupplier = ArrayList::new;
        Function<String, StringBuilder> stringBuilderFactory = StringBuilder::new;
        
        // ABSURD: Method reference with side effects
        List<String> sideEffectList = new ArrayList<>();
        Consumer<String> sideEffectRef = sideEffectList::add;
        
        sideEffectRef.accept("Side effect!");
        System.out.println("Side effect list: " + sideEffectList);
    }
}

// ===== EXERCISE 7: Functional Programming Patterns =====
class FunctionalProgrammingPatterns {
    
    // Option/Optional pattern
    public static Optional<Integer> safeDivide(int a, int b) {
        return b == 0 ? Optional.empty() : Optional.of(a / b);
    }
    
    // Either pattern (simplified)
    public static class Either<L, R> {
        private final L left;
        private final R right;
        private final boolean isLeft;
        
        private Either(L left, R right, boolean isLeft) {
            this.left = left;
            this.right = right;
            this.isLeft = isLeft;
        }
        
        public static <L, R> Either<L, R> left(L value) {
            return new Either<>(value, null, true);
        }
        
        public static <L, R> Either<L, R> right(R value) {
            return new Either<>(null, value, false);
        }
        
        public <T> T fold(Function<L, T> leftFn, Function<R, T> rightFn) {
            return isLeft ? leftFn.apply(left) : rightFn.apply(right);
        }
    }
    
    public static Either<String, Integer> parseNumber(String input) {
        try {
            return Either.right(Integer.parseInt(input));
        } catch (NumberFormatException e) {
            return Either.left("Invalid number: " + input);
        }
    }
    
    public static void demonstratePatterns() {
        System.out.println("\n=== Functional Programming Patterns ===");
        
        // Optional pattern
        safeDivide(10, 2).ifPresent(result -> 
            System.out.println("Division result: " + result));
        
        safeDivide(10, 0).ifPresentOrElse(
            result -> System.out.println("Result: " + result),
            () -> System.out.println("Division by zero!")
        );
        
        // Either pattern
        Arrays.asList("123", "abc", "456", "def").stream()
            .map(FunctionalProgrammingPatterns::parseNumber)
            .forEach(either -> {
                String result = either.fold(
                    error -> "Error: " + error,
                    number -> "Number: " + number
                );
                System.out.println(result);
            });
    }
}

// ===== DEBUGGING EXERCISES =====

/*
 * DEBUGGING CHALLENGE 1: Lambda Variable Capture
 * 
 * Problem: Lambda expressions capture variables by value, not by reference.
 * What happens when you try to modify a captured variable?
 * 
 * Solution: Use AtomicReference or create a mutable wrapper class
 * to modify captured variables.
 */

/*
 * DEBUGGING CHALLENGE 2: Functional Interface Compatibility
 * 
 * Problem: Two functional interfaces with the same method signature
 * are not automatically compatible. How do you handle this?
 * 
 * Solution: Use method references or create adapter functions
 * to convert between compatible functional interfaces.
 */

/*
 * DEBUGGING CHALLENGE 3: Stream Performance Issues
 * 
 * Problem: Complex stream operations can be inefficient.
 * How do you optimize stream performance?
 * 
 * Solution: Use parallel streams, limit intermediate operations,
 * and consider using traditional loops for simple operations.
 */

// ===== ADVANCED EXERCISES =====

/*
 * ADVANCED EXERCISE 1: Monad Implementation
 * 
 * Implement a simple Maybe monad that can handle
 * null values in functional pipelines.
 */

/*
 * ADVANCED EXERCISE 2: Functional Reactive Programming
 * 
 * Create a simple event stream system using
 * functional interfaces and lambda expressions.
 */

/*
 * ADVANCED EXERCISE 3: Type-Safe Builder Pattern
 * 
 * Implement a type-safe builder pattern using
 * functional interfaces and method chaining.
 */

// ===== ABSURD EXERCISES =====

/*
 * ABSURD EXERCISE 1: Lambda Hell
 * 
 * Create a system with:
 * - Nested lambdas 10 levels deep
 * - Lambdas that capture and modify their own parameters
 * - Infinite recursion through functional interfaces
 * - Self-modifying lambda expressions
 */

/*
 * ABSURD EXERCISE 2: Functional Interface Abuse
 * 
 * Use functional interfaces to:
 * - Create a Turing-complete programming language
 * - Implement a virtual machine
 * - Generate code at runtime
 */

/*
 * ABSURD EXERCISE 3: Stream Metaprogramming
 * 
 * Write code that:
 * - Generates stream operations dynamically
 * - Creates custom collectors from configuration
 * - Optimizes stream pipelines automatically
 */

// ===== PRACTICAL APPLICATIONS =====

/*
 * REAL-WORLD SCENARIO 1: Event Processing System
 * 
 * Design an event processing system where:
 * - Events are processed using functional interfaces
 * - Different event types have different processors
 * - Processors can be composed and chained
 */

/*
 * REAL-WORLD SCENARIO 2: Configuration Management
 * 
 * Create a configuration system where:
 * - Configurations are built using functional builders
 * - Validation is performed using predicates
 * - Transformations are applied using functions
 */

/*
 * REAL-WORLD SCENARIO 3: Data Pipeline
 * 
 * Implement a data processing pipeline where:
 * - Data flows through functional transformations
 * - Error handling uses Either pattern
 * - Performance is optimized with parallel streams
 */

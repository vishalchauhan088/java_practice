/*
 * TASK: Debug Polymorphism Issues - Advanced Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Identify common polymorphism bugs
 * - Fix inheritance and casting issues
 * - Understand dynamic method dispatch problems
 * - Debug interface implementation issues
 * - Practice advanced debugging techniques
 * 
 * EXERCISES TO COMPLETE:
 * 1. Fix the inheritance hierarchy bug in Animal class
 * 2. Debug the casting issue in ShapeProcessor
 * 3. Fix the interface implementation problem in Calculator
 * 4. Resolve the polymorphic method dispatch issue
 * 5. Debug the generic type erasure problem
 * 
 * HINT: Pay attention to method signatures, inheritance relationships, and type safety!
 */

// ===== EXERCISE 1: Fix Inheritance Hierarchy Bug =====
// TASK: The Animal class has a bug in its inheritance hierarchy. Find and fix it.

class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void makeSound() {
        System.out.println("Some animal sound");
    }
    
    // BUG: This method has a problem - can you find it?
    public void eat() {
        System.out.println(name + " is eating");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
    
    // TODO: FIX THE BUG HERE
    // HINT: Look at the method signature in the parent class
    // The method should properly override the parent's eat method
    public void eat(String food) {
        System.out.println(name + " is eating " + food);
    }
}

// ===== EXERCISE 2: Debug Casting Issue =====
// TASK: The ShapeProcessor has a casting bug that causes runtime errors. Fix it.

interface Shape {
    double getArea();
    String getType();
}

class Circle implements Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public String getType() {
        return "Circle";
    }
    
    public double getRadius() {
        return radius;
    }
}

class Rectangle implements Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
    
    @Override
    public String getType() {
        return "Rectangle";
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
}

class ShapeProcessor {
    // BUG: This method has a dangerous casting issue
    // TODO: FIX THE CASTING BUG
    // HINT: Use instanceof to check the type before casting
    public void processShape(Shape shape) {
        // Current buggy code:
        Circle circle = (Circle) shape; // This will crash if shape is not a Circle!
        System.out.println("Circle radius: " + circle.getRadius());
        
        // TODO: Write safe casting code here
        // Your code should:
        // 1. Check if the shape is actually a Circle
        // 2. Handle the case when it's not a Circle
        // 3. Print appropriate messages for different shape types
    }
}

// ===== EXERCISE 3: Fix Interface Implementation Problem =====
// TASK: The Calculator class has an interface implementation bug. Find and fix it.

interface MathOperation {
    int perform(int a, int b);
    String getOperationName();
}

class Addition implements MathOperation {
    @Override
    public int perform(int a, int b) {
        return a + b;
    }
    
    @Override
    public String getOperationName() {
        return "Addition";
    }
}

class Multiplication implements MathOperation {
    @Override
    public int perform(int a, int b) {
        return a * b;
    }
    
    @Override
    public String getOperationName() {
        return "Multiplication";
    }
}

class Calculator {
    private MathOperation operation;
    
    public void setOperation(MathOperation operation) {
        this.operation = operation;
    }
    
    // BUG: This method has a problem with the interface implementation
    // TODO: FIX THE INTERFACE IMPLEMENTATION BUG
    // HINT: Look at the method signature and return type
    public int calculate(int a, int b) {
        // Current buggy code:
        return operation.perform(a, b); // This might not work as expected
        
        // TODO: Write correct implementation here
        // Your code should:
        // 1. Check if operation is not null
        // 2. Call the correct method on the operation
        // 3. Handle the case when operation is null
    }
    
    public String getCurrentOperation() {
        // TODO: FIX THIS METHOD TOO
        // HINT: Similar issue as above
        return operation.getOperationName();
    }
}

// ===== EXERCISE 4: Resolve Polymorphic Method Dispatch Issue =====
// TASK: The polymorphic method dispatch is not working correctly. Fix it.

class BaseClass {
    public void display() {
        System.out.println("BaseClass display");
    }
    
    // BUG: This method has a polymorphic dispatch issue
    // TODO: FIX THE POLYMORPHIC DISPATCH
    // HINT: Think about method overriding and virtual method calls
    public void process() {
        display(); // This should call the overridden method
    }
}

class DerivedClass extends BaseClass {
    @Override
    public void display() {
        System.out.println("DerivedClass display");
    }
    
    // TODO: ADD A METHOD THAT DEMONSTRATES PROPER POLYMORPHIC BEHAVIOR
    // Your method should:
    // 1. Override a method from the parent class
    // 2. Call super.method() to demonstrate proper inheritance
    // 3. Show polymorphic behavior
}

// ===== EXERCISE 5: Debug Generic Type Erasure Problem =====
// TASK: The generic type erasure is causing issues. Fix the type safety problems.

class GenericContainer<T> {
    private T data;
    
    public GenericContainer(T data) {
        this.data = data;
    }
    
    public T getData() {
        return data;
    }
    
    // BUG: This method has a type erasure issue
    // TODO: FIX THE TYPE ERASURE PROBLEM
    // HINT: Use proper type checking and casting
    public void processData() {
        // Current buggy code:
        if (data instanceof String) {
            String str = (String) data;
            System.out.println("String length: " + str.length());
        } else if (data instanceof Integer) {
            Integer num = (Integer) data;
            System.out.println("Number doubled: " + (num * 2));
        }
        // TODO: Add proper type safety checks here
        // Your code should:
        // 1. Use instanceof checks properly
        // 2. Handle all possible types safely
        // 3. Provide meaningful output for each type
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class PolymorphismDebuggingChallenges {
    public static void main(String[] args) {
        System.out.println("=== Polymorphism Debugging Challenges ===");
        
        // TODO: UNCOMMENT AND FIX EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Inheritance Hierarchy
        /*
        System.out.println("\n--- Testing Exercise 1: Inheritance Hierarchy ---");
        Animal animal = new Dog("Buddy");
        animal.eat(); // This should work correctly after your fix
        */
        
        // Test Exercise 2: Casting Issue
        /*
        System.out.println("\n--- Testing Exercise 2: Casting Issue ---");
        ShapeProcessor processor = new ShapeProcessor();
        Shape circle = new Circle(5.0);
        Shape rectangle = new Rectangle(4.0, 6.0);
        
        processor.processShape(circle);     // Should work
        processor.processShape(rectangle);  // Should not crash
        */
        
        // Test Exercise 3: Interface Implementation
        /*
        System.out.println("\n--- Testing Exercise 3: Interface Implementation ---");
        Calculator calc = new Calculator();
        calc.setOperation(new Addition());
        System.out.println("Result: " + calc.calculate(10, 5));
        System.out.println("Operation: " + calc.getCurrentOperation());
        */
        
        // Test Exercise 4: Polymorphic Method Dispatch
        /*
        System.out.println("\n--- Testing Exercise 4: Polymorphic Method Dispatch ---");
        BaseClass base = new DerivedClass();
        base.process(); // Should call DerivedClass.display()
        */
        
        // Test Exercise 5: Generic Type Erasure
        /*
        System.out.println("\n--- Testing Exercise 5: Generic Type Erasure ---");
        GenericContainer<String> stringContainer = new GenericContainer<>("Hello");
        GenericContainer<Integer> intContainer = new GenericContainer<>(42);
        
        stringContainer.processData();
        intContainer.processData();
        */
        
        System.out.println("\n=== All exercises completed! ===");
    }
}

// ===== DEBUGGING HINTS =====

/*
 * HINT 1: Inheritance Hierarchy
 * - Check if method signatures match exactly (including return type)
 * - Remember that @Override annotation helps catch errors
 * - Method overloading vs method overriding are different concepts
 */

/*
 * HINT 2: Casting Issues
 * - Always use instanceof before casting
 * - Consider using pattern matching (Java 16+)
 * - Handle all possible cases, not just the expected ones
 */

/*
 * HINT 3: Interface Implementation
 * - Check if the interface method is being called correctly
 * - Verify that the object is not null before calling methods
 * - Use defensive programming techniques
 */

/*
 * HINT 4: Polymorphic Method Dispatch
 * - Remember that Java uses virtual method calls
 * - The actual type of the object determines which method is called
 * - Static methods are not polymorphic
 */

/*
 * HINT 5: Generic Type Erasure
 * - At runtime, all generic types become Object
 * - Use instanceof checks to determine actual types
 * - Consider using bounded generics for better type safety
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Fix a Complex Inheritance Bug
 * 
 * Create a class hierarchy with multiple levels of inheritance
 * where there's a subtle bug in method resolution. The bug should
 * involve method hiding, not method overriding.
 */

/*
 * ADVANCED CHALLENGE 2: Debug Reflection-Based Polymorphism
 * 
 * Create a system that uses reflection to call methods polymorphically,
 * but has a bug where the wrong method is being called due to
 * parameter type mismatches.
 */

/*
 * ADVANCED CHALLENGE 3: Fix Concurrent Polymorphism Issues
 * 
 * Create a scenario where polymorphic method calls in a multi-threaded
 * environment cause race conditions or inconsistent behavior.
 */

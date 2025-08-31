/*
TASK: Learn and practice inheritance edge cases in Java

LEARNING OBJECTIVES:
- Understand inheritance edge cases and gotchas
- Learn about final classes and methods
- Practice inheritance with private members
- Understand inheritance with static members
- Learn about inheritance with constructors

EXERCISES TO COMPLETE:
1. Handle final classes and methods
2. Work with private members in inheritance
3. Practice static inheritance scenarios
4. Understand constructor inheritance rules
5. Handle inheritance edge cases

HINT: Inheritance has many edge cases that can trip you up!
*/

public class InheritanceEdgeCases {
    public static void main(String[] args) {
        // Basic inheritance edge cases
        System.out.println("=== Basic Inheritance Edge Cases ===");
        
        // Test final class inheritance
        // FinalClass finalObj = new FinalClass(); // This works
        // class SubClass extends FinalClass {} // This won't compile!
        
        // Test final method inheritance
        FinalMethodClass finalMethodObj = new FinalMethodClass();
        finalMethodObj.finalMethod();
        finalMethodObj.regularMethod();
        
        SubClass subObj = new SubClass();
        subObj.regularMethod(); // This works
        // subObj.finalMethod(); // This won't work - can't override final method
        
        // TODO: YOUR TURN! Add your own inheritance edge case practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Final classes and methods
        // System.out.println("=== Final Classes and Methods ===");
        // 
        // // Final class example
        // class FinalVehicle {
        //     String brand;
        //     
        //     FinalVehicle(String brand) {
        //         this.brand = brand;
        //     }
        //     
        //     final void start() {
        //         System.out.println(brand + " is starting");
        //     }
        //     
        //     void stop() {
        //         System.out.println(brand + " is stopping");
        //     }
        // }
        // 
        // // This won't compile:
        // // class Car extends FinalVehicle {
        // //     Car(String brand) {
        // //         super(brand);
        // //     }
        // // }
        // 
        // FinalVehicle vehicle = new FinalVehicle("Toyota");
        // vehicle.start();
        // vehicle.stop();
        
        // Task 2: Private members in inheritance
        // System.out.println("\n=== Private Members in Inheritance ===");
        // 
        // class ParentWithPrivate {
        //     private String privateField = "Private in Parent";
        //     protected String protectedField = "Protected in Parent";
        //     public String publicField = "Public in Parent";
        //     
        //     private void privateMethod() {
        //         System.out.println("Private method in Parent");
        //     }
        //     
        //     protected void protectedMethod() {
        //         System.out.println("Protected method in Parent");
        //         privateMethod(); // Can call private method within same class
        //     }
        //     
        //     public void publicMethod() {
        //         System.out.println("Public method in Parent");
        //         System.out.println("Accessing private field: " + privateField);
        //     }
        // }
        // 
        // class ChildWithPrivate extends ParentWithPrivate {
        //     // Can't access privateField or privateMethod() from parent
        //     // But can access protected and public members
        //     
        //     void testAccess() {
        //         // System.out.println(privateField); // Won't compile
        //         System.out.println("Protected field: " + protectedField);
        //         System.out.println("Public field: " + publicField);
        //         
        //         // privateMethod(); // Won't compile
        //         protectedMethod();
        //         publicMethod();
        //     }
        //     
        //     @Override
        //     protected void protectedMethod() {
        //         System.out.println("Protected method in Child");
        //         super.protectedMethod(); // Can call parent's protected method
        //     }
        // }
        // 
        // ChildWithPrivate child = new ChildWithPrivate();
        // child.testAccess();
        
        // Task 3: Static inheritance scenarios
        // System.out.println("\n=== Static Inheritance Scenarios ===");
        // 
        // class StaticParent {
        //     static String staticField = "Static in Parent";
        //     String instanceField = "Instance in Parent";
        //     
        //     static void staticMethod() {
        //         System.out.println("Static method in Parent");
        //     }
        //     
        //     void instanceMethod() {
        //         System.out.println("Instance method in Parent");
        //     }
        // }
        // 
        // class StaticChild extends StaticParent {
        //     static String staticField = "Static in Child"; // Hides parent's static field
        //     String instanceField = "Instance in Child"; // Hides parent's instance field
        //     
        //     static void staticMethod() {
        //         System.out.println("Static method in Child");
        //         // Can't use super in static method
        //         StaticParent.staticMethod(); // Use class name instead
        //     }
        //     
        //     @Override
        //     void instanceMethod() {
        //         System.out.println("Instance method in Child");
        //         super.instanceMethod();
        //     }
        //     
        //     void testStaticInheritance() {
        //         System.out.println("Child static field: " + staticField);
        //         System.out.println("Parent static field: " + StaticParent.staticField);
        //         System.out.println("Child instance field: " + instanceField);
        //         System.out.println("Parent instance field: " + super.instanceField);
        //     }
        // }
        // 
        // StaticChild staticChild = new StaticChild();
        // staticChild.testStaticInheritance();
        // StaticChild.staticMethod();
        
        // Task 4: Constructor inheritance rules
        // System.out.println("\n=== Constructor Inheritance Rules ===");
        // 
        // class ConstructorParent {
        //     String name;
        //     
        //     ConstructorParent() {
        //         this.name = "Default Parent";
        //         System.out.println("Default parent constructor");
        //     }
        //     
        //     ConstructorParent(String name) {
        //         this.name = name;
        //         System.out.println("Parameterized parent constructor: " + name);
        //     }
        // }
        // 
        // class ConstructorChild extends ConstructorParent {
        //     int age;
        //     
        //     ConstructorChild() {
        //         // Implicitly calls super() - parent's default constructor
        //         this.age = 0;
        //         System.out.println("Default child constructor");
        //     }
        //     
        //     ConstructorChild(String name, int age) {
        //         super(name); // Explicitly call parent constructor
        //         this.age = age;
        //         System.out.println("Parameterized child constructor: " + name + ", " + age);
        //     }
        //     
        //     ConstructorChild(int age) {
        //         // Implicitly calls super() - parent's default constructor
        //         this.age = age;
        //         System.out.println("Child constructor with age: " + age);
        //     }
        // }
        // 
        // ConstructorChild child1 = new ConstructorChild();
        // ConstructorChild child2 = new ConstructorChild("Alice", 25);
        // ConstructorChild child3 = new ConstructorChild(30);
        
        // Task 5: Inheritance with abstract classes
        // System.out.println("\n=== Inheritance with Abstract Classes ===");
        // 
        // abstract class AbstractShape {
        //     String color;
        //     
        //     AbstractShape(String color) {
        //         this.color = color;
        //     }
        //     
        //     abstract double getArea();
        //     abstract double getPerimeter();
        //     
        //     void displayColor() {
        //         System.out.println("Color: " + color);
        //     }
        //     
        //     // Can have concrete methods in abstract class
        //     void displayInfo() {
        //         System.out.println("Area: " + getArea());
        //         System.out.println("Perimeter: " + getPerimeter());
        //     }
        // }
        // 
        // class Circle extends AbstractShape {
        //     double radius;
        //     
        //     Circle(String color, double radius) {
        //         super(color);
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     double getArea() {
        //         return Math.PI * radius * radius;
        //     }
        //     
        //     @Override
        //     double getPerimeter() {
        //         return 2 * Math.PI * radius;
        //     }
        // }
        // 
        // // Can't instantiate abstract class
        // // AbstractShape shape = new AbstractShape("Red"); // Won't compile
        // 
        // Circle circle = new Circle("Blue", 5.0);
        // circle.displayInfo();
        
        // Task 6: Multiple inheritance with interfaces
        // System.out.println("\n=== Multiple Inheritance with Interfaces ===");
        // 
        // interface Flyable {
        //     void fly();
        //     default void land() {
        //         System.out.println("Landing...");
        //     }
        // }
        // 
        // interface Swimmable {
        //     void swim();
        //     default void dive() {
        //         System.out.println("Diving...");
        //     }
        // }
        // 
        // interface Walkable {
        //     void walk();
        //     default void run() {
        //         System.out.println("Running...");
        //     }
        // }
        // 
        // class Duck implements Flyable, Swimmable, Walkable {
        //     @Override
        //     public void fly() {
        //         System.out.println("Duck is flying");
        //     }
        //     
        //     @Override
        //     public void swim() {
        //         System.out.println("Duck is swimming");
        //     }
        //     
        //     @Override
        //     public void walk() {
        //         System.out.println("Duck is walking");
        //     }
        //     
        //     void demonstrateAbilities() {
        //         fly();
        //         land();
        //         swim();
        //         dive();
        //         walk();
        //         run();
        //     }
        // }
        // 
        // Duck duck = new Duck();
        // duck.demonstrateAbilities();
        
        // Task 7: Inheritance with generics
        // System.out.println("\n=== Inheritance with Generics ===");
        // 
        // class GenericParent<T> {
        //     T data;
        //     
        //     GenericParent(T data) {
        //         this.data = data;
        //     }
        //     
        //     T getData() {
        //         return data;
        //     }
        //     
        //     void setData(T data) {
        //         this.data = data;
        //     }
        // }
        // 
        // class GenericChild<T, U> extends GenericParent<T> {
        //     U extraData;
        //     
        //     GenericChild(T data, U extraData) {
        //         super(data);
        //         this.extraData = extraData;
        //     }
        //     
        //     U getExtraData() {
        //         return extraData;
        //     }
        //     
        //     void setExtraData(U extraData) {
        //         this.extraData = extraData;
        //     }
        //     
        //     void displayAll() {
        //         System.out.println("Parent data: " + getData());
        //         System.out.println("Child extra data: " + extraData);
        //     }
        // }
        // 
        // GenericChild<String, Integer> child = new GenericChild<>("Hello", 42);
        // child.displayAll();
        
        // Task 8: Inheritance with nested classes
        // System.out.println("\n=== Inheritance with Nested Classes ===");
        // 
        // class OuterParent {
        //     String outerField = "Outer Parent Field";
        //     
        //     class InnerParent {
        //         String innerField = "Inner Parent Field";
        //         
        //         void innerMethod() {
        //             System.out.println("Inner Parent Method");
        //             System.out.println("Accessing outer field: " + outerField);
        //         }
        //     }
        //     
        //     void outerMethod() {
        //         System.out.println("Outer Parent Method");
        //     }
        // }
        // 
        // class OuterChild extends OuterParent {
        //     String outerField = "Outer Child Field";
        //     
        //     class InnerChild extends InnerParent {
        //         String innerField = "Inner Child Field";
        //         
        //         @Override
        //         void innerMethod() {
        //             System.out.println("Inner Child Method");
        //             System.out.println("Inner child field: " + innerField);
        //             System.out.println("Parent inner field: " + super.innerField);
        //             System.out.println("Outer child field: " + OuterChild.this.outerField);
        //             System.out.println("Outer parent field: " + OuterParent.this.outerField);
        //             super.innerMethod();
        //         }
        //     }
        //     
        //     @Override
        //     void outerMethod() {
        //         System.out.println("Outer Child Method");
        //         super.outerMethod();
        //     }
        // }
        // 
        // OuterChild outerChild = new OuterChild();
        // OuterChild.InnerChild innerChild = outerChild.new InnerChild();
        // innerChild.innerMethod();
        // outerChild.outerMethod();
        
        // Task 9: Create absurd inheritance scenarios
        // System.out.println("\n=== Absurd Inheritance Scenarios ===");
        // 
        // // Circular inheritance attempt (won't compile)
        // // class A extends B {}
        // // class B extends A {}
        // 
        // // Self-inheritance attempt (won't compile)
        // // class SelfInherit extends SelfInherit {}
        // 
        // // Inheritance with same method signature but different return types
        // class ReturnTypeParent {
        //     Number getValue() {
        //         return 42;
        //     }
        // }
        // 
        // class ReturnTypeChild extends ReturnTypeParent {
        //     @Override
        //     Integer getValue() { // Covariant return type - allowed!
        //         return 100;
        //     }
        // }
        // 
        // ReturnTypeChild returnChild = new ReturnTypeChild();
        // Number value = returnChild.getValue();
        // System.out.println("Value: " + value);
        
        // Task 10: Advanced inheritance patterns
        // System.out.println("\n=== Advanced Inheritance Patterns ===");
        // 
        // // Template method pattern
        // abstract class TemplateParent {
        //     // Template method - defines algorithm structure
        //     final void templateMethod() {
        //         step1();
        //         step2();
        //         step3();
        //         hook();
        //     }
        //     
        //     // Concrete steps
        //     private void step1() {
        //         System.out.println("Step 1: Always the same");
        //     }
        //     
        //     // Abstract step - must be implemented
        //     abstract void step2();
        //     
        //     // Concrete step with default implementation
        //     void step3() {
        //         System.out.println("Step 3: Default implementation");
        //     }
        //     
        //     // Hook method - optional override
        //     void hook() {
        //         System.out.println("Hook: Default behavior");
        //     }
        // }
        // 
        // class TemplateChild extends TemplateParent {
        //     @Override
        //     void step2() {
        //         System.out.println("Step 2: Custom implementation");
        //     }
        //     
        //     @Override
        //     void hook() {
        //         System.out.println("Hook: Custom behavior");
        //     }
        // }
        // 
        // TemplateChild templateChild = new TemplateChild();
        // templateChild.templateMethod();
    }
}

// Basic classes for demonstration
final class FinalClass {
    void method() {
        System.out.println("Final class method");
    }
}

class FinalMethodClass {
    final void finalMethod() {
        System.out.println("This is a final method - cannot be overridden");
    }
    
    void regularMethod() {
        System.out.println("This is a regular method - can be overridden");
    }
}

class SubClass extends FinalMethodClass {
    // Can't override final method
    // @Override
    // void finalMethod() {} // This won't compile
    
    @Override
    void regularMethod() {
        System.out.println("Overridden regular method");
    }
}

/*
TASK: Learn and practice dynamic method dispatch in Java

LEARNING OBJECTIVES:
- Understand how dynamic method dispatch works
- Learn about virtual method tables (vtables)
- Practice method resolution at runtime
- Understand the difference between static and dynamic binding
- Learn about performance implications

EXERCISES TO COMPLETE:
1. Understand dynamic method dispatch
2. Practice method resolution scenarios
3. Work with virtual method tables
4. Compare static vs dynamic binding
5. Handle complex dispatch scenarios

HINT: Dynamic method dispatch happens at runtime based on the actual object type!
*/

public class DynamicMethodDispatch {
    public static void main(String[] args) {
        // Basic dynamic method dispatch examples
        System.out.println("=== Basic Dynamic Method Dispatch Examples ===");
        
        // Dynamic dispatch demonstration
        Animal animal1 = new Dog("Buddy", "Golden Retriever");
        Animal animal2 = new Cat("Whiskers", "Persian");
        
        // Same method call, different behavior based on actual object type
        animal1.makeSound(); // Calls Dog's makeSound() at runtime
        animal2.makeSound(); // Calls Cat's makeSound() at runtime
        
        // TODO: YOUR TURN! Add your own dynamic method dispatch practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Basic dynamic dispatch scenarios
        // System.out.println("=== Basic Dynamic Dispatch Scenarios ===");
        // 
        // class Shape {
        //     void draw() {
        //         System.out.println("Drawing a shape");
        //     }
        //     
        //     double getArea() {
        //         return 0.0;
        //     }
        // }
        // 
        // class Circle extends Shape {
        //     double radius;
        //     
        //     Circle(double radius) {
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     void draw() {
        //         System.out.println("Drawing a circle with radius " + radius);
        //     }
        //     
        //     @Override
        //     double getArea() {
        //         return Math.PI * radius * radius;
        //     }
        // }
        // 
        // class Rectangle extends Shape {
        //     double width, height;
        //     
        //     Rectangle(double width, double height) {
        //         this.width = width;
        //         this.height = height;
        //     }
        //     
        //     @Override
        //     void draw() {
        //         System.out.println("Drawing a rectangle " + width + "x" + height);
        //     }
        //     
        //     @Override
        //     double getArea() {
        //         return width * height;
        //     }
        // }
        // 
        // // Dynamic dispatch with different object types
        // Shape[] shapes = {
        //     new Circle(5.0),
        //     new Rectangle(4.0, 6.0),
        //     new Circle(3.0),
        //     new Rectangle(2.0, 8.0)
        // };
        // 
        // for (Shape shape : shapes) {
        //     shape.draw(); // Dynamic dispatch - calls appropriate method at runtime
        //     System.out.println("Area: " + shape.getArea()); // Dynamic dispatch
        //     System.out.println("---");
        // }
        
        // Task 2: Multi-level inheritance dispatch
        // System.out.println("\n=== Multi-level Inheritance Dispatch ===");
        // 
        // class Vehicle {
        //     void start() {
        //         System.out.println("Vehicle starting");
        //     }
        //     
        //     void stop() {
        //         System.out.println("Vehicle stopping");
        //     }
        // }
        // 
        // class Car extends Vehicle {
        //     @Override
        //     void start() {
        //         System.out.println("Car starting with key");
        //     }
        //     
        //     void honk() {
        //         System.out.println("Car honking");
        //     }
        // }
        // 
        // class ElectricCar extends Car {
        //     @Override
        //     void start() {
        //         System.out.println("Electric car starting silently");
        //     }
        //     
        //     @Override
        //     void stop() {
        //         System.out.println("Electric car stopping with regeneration");
        //     }
        // }
        // 
        // Vehicle[] vehicles = {
        //     new Vehicle(),
        //     new Car(),
        //     new ElectricCar()
        // };
        // 
        // for (Vehicle vehicle : vehicles) {
        //     vehicle.start(); // Dynamic dispatch
        //     vehicle.stop();  // Dynamic dispatch
        //     System.out.println("---");
        // }
        
        // Task 3: Interface-based dynamic dispatch
        // System.out.println("\n=== Interface-based Dynamic Dispatch ===");
        // 
        // interface Drawable {
        //     void draw();
        // }
        // 
        // interface Movable {
        //     void move();
        // }
        // 
        // class Circle implements Drawable, Movable {
        //     double radius;
        //     
        //     Circle(double radius) {
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     public void draw() {
        //         System.out.println("Drawing circle with radius " + radius);
        //     }
        //     
        //     @Override
        //     public void move() {
        //         System.out.println("Circle rolling");
        //     }
        // }
        // 
        // class Square implements Drawable, Movable {
        //     double side;
        //     
        //     Square(double side) {
        //         this.side = side;
        //     }
        //     
        //     @Override
        //     public void draw() {
        //         System.out.println("Drawing square with side " + side);
        //     }
        //     
        //     @Override
        //     public void move() {
        //         System.out.println("Square sliding");
        //     }
        // }
        // 
        // Drawable[] drawables = {new Circle(5.0), new Square(4.0)};
        // Movable[] movables = {new Circle(3.0), new Square(6.0)};
        // 
        // for (Drawable drawable : drawables) {
        //     drawable.draw(); // Dynamic dispatch through interface
        // }
        // 
        // for (Movable movable : movables) {
        //     movable.move(); // Dynamic dispatch through interface
        // }
        
        // Task 4: Method chaining with dynamic dispatch
        // System.out.println("\n=== Method Chaining with Dynamic Dispatch ===");
        // 
        // class Builder {
        //     Builder step1() {
        //         System.out.println("Base step1");
        //         return this;
        //     }
        //     
        //     Builder step2() {
        //         System.out.println("Base step2");
        //         return this;
        //     }
        //     
        //     void finish() {
        //         System.out.println("Base finish");
        //     }
        // }
        // 
        // class AdvancedBuilder extends Builder {
        //     @Override
        //     AdvancedBuilder step1() {
        //         System.out.println("Advanced step1");
        //         return this;
        //     }
        //     
        //     @Override
        //     AdvancedBuilder step2() {
        //         System.out.println("Advanced step2");
        //         return this;
        //     }
        //     
        //     @Override
        //     void finish() {
        //         System.out.println("Advanced finish");
        //     }
        //     
        //     void extraStep() {
        //         System.out.println("Extra step");
        //     }
        // }
        // 
        // Builder builder = new AdvancedBuilder();
        // builder.step1().step2().finish(); // Dynamic dispatch in chaining
        // 
        // // Cast to access derived methods
        // ((AdvancedBuilder) builder).step1().step2().extraStep().finish();
        
        // Task 5: Static vs Dynamic binding comparison
        // System.out.println("\n=== Static vs Dynamic Binding Comparison ===");
        // 
        // class Parent {
        //     static void staticMethod() {
        //         System.out.println("Parent static method");
        //     }
        //     
        //     void instanceMethod() {
        //         System.out.println("Parent instance method");
        //     }
        // }
        // 
        // class Child extends Parent {
        //     static void staticMethod() {
        //         System.out.println("Child static method");
        //     }
        //     
        //     @Override
        //     void instanceMethod() {
        //         System.out.println("Child instance method");
        //     }
        // }
        // 
        // Parent parent = new Child();
        // 
        // // Static binding (compile-time)
        // parent.staticMethod(); // Calls Parent's static method
        // Parent.staticMethod(); // Calls Parent's static method
        // Child.staticMethod();  // Calls Child's static method
        // 
        // // Dynamic binding (runtime)
        // parent.instanceMethod(); // Calls Child's instance method
        
        // Task 6: Complex dispatch scenarios
        // System.out.println("\n=== Complex Dispatch Scenarios ===");
        // 
        // class A {
        //     void method() {
        //         System.out.println("A.method()");
        //     }
        // }
        // 
        // class B extends A {
        //     @Override
        //     void method() {
        //         System.out.println("B.method()");
        //     }
        //     
        //     void method2() {
        //         System.out.println("B.method2()");
        //     }
        // }
        // 
        // class C extends B {
        //     @Override
        //     void method() {
        //         System.out.println("C.method()");
        //     }
        //     
        //     @Override
        //     void method2() {
        //         System.out.println("C.method2()");
        //     }
        // }
        // 
        // A a = new C();
        // a.method(); // Dynamic dispatch to C.method()
        // 
        // B b = new C();
        // b.method();  // Dynamic dispatch to C.method()
        // b.method2(); // Dynamic dispatch to C.method2()
        
        // Task 7: Performance implications
        // System.out.println("\n=== Performance Implications ===");
        // 
        // // Demonstrate that dynamic dispatch has minimal overhead
        // long startTime = System.nanoTime();
        // 
        // for (int i = 0; i < 1000000; i++) {
        //     animal1.makeSound(); // Dynamic dispatch
        // }
        // 
        // long endTime = System.nanoTime();
        // System.out.println("Dynamic dispatch time: " + (endTime - startTime) + " ns");
        
        // Task 8: Virtual method table simulation
        // System.out.println("\n=== Virtual Method Table Simulation ===");
        // 
        // // Simulate how vtable works
        // class VTableDemo {
        //     void showVTable() {
        //         System.out.println("Virtual Method Table:");
        //         System.out.println("  makeSound() -> " + this.getClass().getSimpleName() + ".makeSound()");
        //         System.out.println("  getClass() -> Object.getClass()");
        //         System.out.println("  toString() -> Object.toString()");
        //     }
        // }
        // 
        // class DogVTable extends VTableDemo {
        //     @Override
        //     void showVTable() {
        //         System.out.println("Dog's Virtual Method Table:");
        //         System.out.println("  makeSound() -> Dog.makeSound()");
        //         System.out.println("  showVTable() -> Dog.showVTable()");
        //         System.out.println("  getClass() -> Object.getClass()");
        //         System.out.println("  toString() -> Object.toString()");
        //     }
        // }
        // 
        // VTableDemo[] vtableObjects = {new VTableDemo(), new DogVTable()};
        // for (VTableDemo obj : vtableObjects) {
        //     obj.showVTable(); // Dynamic dispatch
        //     System.out.println("---");
        // }
        
        // Task 9: Create absurd dispatch scenarios
        // System.out.println("\n=== Absurd Dispatch Scenarios ===");
        // 
        // // Dispatch through multiple interfaces
        // interface I1 {
        //     default void method() {
        //         System.out.println("I1.method()");
        //     }
        // }
        // 
        // interface I2 {
        //     default void method() {
        //         System.out.println("I2.method()");
        //     }
        // }
        // 
        // class MultiInterface implements I1, I2 {
        //     @Override
        //     public void method() {
        //         System.out.println("MultiInterface.method()");
        //     }
        // }
        // 
        // I1 i1 = new MultiInterface();
        // I2 i2 = new MultiInterface();
        // 
        // i1.method(); // Dynamic dispatch
        // i2.method(); // Dynamic dispatch
        
        // Task 10: Advanced dispatch patterns
        // System.out.println("\n=== Advanced Dispatch Patterns ===");
        // 
        // // Double dispatch pattern
        // interface Visitor {
        //     void visit(Circle circle);
        //     void visit(Rectangle rectangle);
        // }
        // 
        // interface Element {
        //     void accept(Visitor visitor);
        // }
        // 
        // class Circle implements Element {
        //     double radius;
        //     
        //     Circle(double radius) {
        //         this.radius = radius;
        //     }
        //     
        //     @Override
        //     public void accept(Visitor visitor) {
        //         visitor.visit(this); // Dynamic dispatch
        //     }
        // }
        // 
        // class Rectangle implements Element {
        //     double width, height;
        //     
        //     Rectangle(double width, double height) {
        //         this.width = width;
        //         this.height = height;
        //     }
        //     
        //     @Override
        //     public void accept(Visitor visitor) {
        //         visitor.visit(this); // Dynamic dispatch
        //     }
        // }
        // 
        // class AreaVisitor implements Visitor {
        //     @Override
        //     public void visit(Circle circle) {
        //         double area = Math.PI * circle.radius * circle.radius;
        //         System.out.println("Circle area: " + area);
        //     }
        //     
        //     @Override
        //     public void visit(Rectangle rectangle) {
        //         double area = rectangle.width * rectangle.height;
        //         System.out.println("Rectangle area: " + area);
        //     }
        // }
        // 
        // Element[] elements = {new Circle(5.0), new Rectangle(4.0, 6.0)};
        // Visitor visitor = new AreaVisitor();
        // 
        // for (Element element : elements) {
        //     element.accept(visitor); // Double dispatch
        // }
    }
}

// Basic classes for demonstration
class Animal {
    String name;
    
    Animal(String name) {
        this.name = name;
    }
    
    void makeSound() {
        System.out.println("Some animal sound");
    }
}

class Dog extends Animal {
    String breed;
    
    Dog(String name, String breed) {
        super(name);
        this.breed = breed;
    }
    
    @Override
    void makeSound() {
        System.out.println("Woof! Woof!");
    }
}

class Cat extends Animal {
    String breed;
    
    Cat(String name, String breed) {
        super(name);
        this.breed = breed;
    }
    
    @Override
    void makeSound() {
        System.out.println("Meow! Meow!");
    }
}

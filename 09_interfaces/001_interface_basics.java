/*
 * TASK: Learn Interface Basics - Complete Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand interface declaration and implementation
 * - Practice implementing multiple interfaces
 * - Learn about default methods and static methods
 * - Understand interface inheritance
 * - Practice interface design principles
 * 
 * EXERCISES TO COMPLETE:
 * 1. Implement the Drawable interface for different shapes
 * 2. Create a Playable interface with multiple implementations
 * 3. Implement interface inheritance (extending interfaces)
 * 4. Use default methods in interfaces
 * 5. Create a utility interface with static methods
 * 
 * HINT: Remember that interfaces define contracts - classes must implement all abstract methods!
 */

// ===== EXERCISE 1: Basic Interface Implementation =====
// TASK: Implement the Drawable interface for Circle and Rectangle classes

interface Drawable {
    void draw();
    String getColor();
    void setColor(String color);
}

class Circle {
    private double radius;
    private String color;
    
    public Circle(double radius) {
        this.radius = radius;
        this.color = "Black"; // Default color
    }
    
    public double getRadius() {
        return radius;
    }
    
    // TODO: IMPLEMENT THE DRAWABLE INTERFACE
    // HINT: Add "implements Drawable" to the class declaration
    // Then implement all the required methods:
    // - draw(): should print "Drawing a circle with radius " + radius
    // - getColor(): should return the current color
    // - setColor(String color): should set the color field
}

class Rectangle {
    private double width;
    private double height;
    private String color;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        this.color = "Black"; // Default color
    }
    
    public double getArea() {
        return width * height;
    }
    
    // TODO: IMPLEMENT THE DRAWABLE INTERFACE
    // HINT: Same as Circle - implement all Drawable methods
    // - draw(): should print "Drawing a rectangle " + width + "x" + height
    // - getColor(): should return the current color
    // - setColor(String color): should set the color field
}

// ===== EXERCISE 2: Multiple Interface Implementation =====
// TASK: Create a Playable interface and implement it with different game objects

interface Playable {
    void play();
    void pause();
    void stop();
    boolean isPlaying();
}

interface Audible {
    void setVolume(int volume);
    int getVolume();
    void mute();
}

// TODO: CREATE A MUSIC PLAYER CLASS THAT IMPLEMENTS BOTH INTERFACES
// HINT: Use "implements Playable, Audible" in the class declaration
// Implement all methods from both interfaces:
// Playable methods:
// - play(): print "Music is playing"
// - pause(): print "Music is paused"
// - stop(): print "Music is stopped"
// - isPlaying(): return a boolean (you can use a field to track state)
// Audible methods:
// - setVolume(int volume): set volume (0-100)
// - getVolume(): return current volume
// - mute(): set volume to 0

class MusicPlayer {
    // TODO: ADD FIELDS TO TRACK STATE
    // You'll need fields for:
    // - playing state (boolean)
    // - volume (int)
    
    public MusicPlayer() {
        // TODO: INITIALIZE FIELDS
        // Set initial state: not playing, volume 50
    }
    
    // TODO: IMPLEMENT ALL INTERFACE METHODS HERE
}

// ===== EXERCISE 3: Interface Inheritance =====
// TASK: Create interface inheritance hierarchy

interface Animal {
    void eat();
    void sleep();
}

interface Pet extends Animal {
    void playWithOwner();
    String getName();
}

interface GuardDog extends Pet {
    void bark();
    void protect();
}

// TODO: CREATE A DOG CLASS THAT IMPLEMENTS GUARDDOG
// HINT: Since GuardDog extends Pet, and Pet extends Animal,
// you need to implement ALL methods from all three interfaces:
// Animal: eat(), sleep()
// Pet: playWithOwner(), getName() (plus Animal methods)
// GuardDog: bark(), protect() (plus Pet and Animal methods)

class Dog {
    private String name;
    
    public Dog(String name) {
        this.name = name;
    }
    
    // TODO: IMPLEMENT ALL INTERFACE METHODS
    // Animal methods:
    // - eat(): print name + " is eating"
    // - sleep(): print name + " is sleeping"
    // Pet methods:
    // - playWithOwner(): print name + " is playing with owner"
    // - getName(): return the name field
    // GuardDog methods:
    // - bark(): print name + " says: Woof! Woof!"
    // - protect(): print name + " is protecting the house"
}

// ===== EXERCISE 4: Default Methods =====
// TASK: Use default methods in interfaces

interface Logger {
    void log(String message);
    
    // TODO: ADD A DEFAULT METHOD
    // HINT: Use the "default" keyword
    // Add a default method called logError(String error) that calls log() with "ERROR: " prefix
    // Add a default method called logInfo(String info) that calls log() with "INFO: " prefix
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String message) {
        System.out.println("[" + System.currentTimeMillis() + "] " + message);
    }
    
    // TODO: OVERRIDE ONE OF THE DEFAULT METHODS
    // HINT: Override logError to add special formatting for errors
    // Make it print "***ERROR*** " before the message
}

// ===== EXERCISE 5: Static Methods in Interfaces =====
// TASK: Create utility methods in interfaces

interface MathUtils {
    // TODO: ADD STATIC METHODS
    // HINT: Use the "static" keyword
    // Add these static utility methods:
    // - static int add(int a, int b): return a + b
    // - static int multiply(int a, int b): return a * b
    // - static double average(int... numbers): return average of all numbers
    // - static boolean isEven(int number): return true if number is even
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceBasics {
    public static void main(String[] args) {
        System.out.println("=== Interface Basics Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Basic Interface Implementation
        /*
        System.out.println("\n--- Testing Exercise 1: Drawable Interface ---");
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        
        circle.setColor("Red");
        circle.draw();
        System.out.println("Circle color: " + circle.getColor());
        
        rectangle.setColor("Blue");
        rectangle.draw();
        System.out.println("Rectangle color: " + rectangle.getColor());
        */
        
        // Test Exercise 2: Multiple Interface Implementation
        /*
        System.out.println("\n--- Testing Exercise 2: Multiple Interfaces ---");
        MusicPlayer player = new MusicPlayer();
        player.play();
        player.setVolume(75);
        System.out.println("Volume: " + player.getVolume());
        player.pause();
        System.out.println("Is playing: " + player.isPlaying());
        */
        
        // Test Exercise 3: Interface Inheritance
        /*
        System.out.println("\n--- Testing Exercise 3: Interface Inheritance ---");
        Dog dog = new Dog("Buddy");
        dog.eat();
        dog.sleep();
        dog.playWithOwner();
        dog.bark();
        dog.protect();
        System.out.println("Dog name: " + dog.getName());
        */
        
        // Test Exercise 4: Default Methods
        /*
        System.out.println("\n--- Testing Exercise 4: Default Methods ---");
        ConsoleLogger logger = new ConsoleLogger();
        logger.log("Regular message");
        logger.logError("Something went wrong!");
        logger.logInfo("System started successfully");
        */
        
        // Test Exercise 5: Static Methods
        /*
        System.out.println("\n--- Testing Exercise 5: Static Methods ---");
        System.out.println("5 + 3 = " + MathUtils.add(5, 3));
        System.out.println("4 * 7 = " + MathUtils.multiply(4, 7));
        System.out.println("Average of 1,2,3,4,5 = " + MathUtils.average(1,2,3,4,5));
        System.out.println("Is 8 even? " + MathUtils.isEven(8));
        System.out.println("Is 7 even? " + MathUtils.isEven(7));
        */
        
        System.out.println("\n=== All exercises completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Interface Implementation
 * - Use "implements InterfaceName" in class declaration
 * - You must implement ALL abstract methods from the interface
 * - Method signatures must match exactly (including return type)
 * - You can implement multiple interfaces: "implements A, B, C"
 */

/*
 * HINT 2: Interface Inheritance
 * - Interfaces can extend other interfaces using "extends"
 * - A class implementing a child interface must implement ALL methods from the entire hierarchy
 * - Multiple inheritance is allowed for interfaces
 */

/*
 * HINT 3: Default Methods
 * - Use "default" keyword to provide implementation in interface
 * - Default methods can be overridden by implementing classes
 * - They provide backward compatibility and shared functionality
 */

/*
 * HINT 4: Static Methods
 * - Use "static" keyword in interfaces
 * - Static methods belong to the interface, not implementing classes
 * - Call them using InterfaceName.methodName()
 */

/*
 * HINT 5: Interface Design
 * - Keep interfaces focused on a single responsibility
 * - Use descriptive method names
 * - Consider using default methods for common implementations
 * - Static methods are great for utility functions
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Functional Interface
 * 
 * Create a functional interface (with @FunctionalInterface annotation)
 * that has exactly one abstract method. Then create multiple
 * implementations using lambda expressions.
 */

/*
 * ADVANCED CHALLENGE 2: Interface Composition
 * 
 * Create a system where interfaces are composed together
 * to create complex behaviors. For example, create interfaces
 * for Flyable, Swimmable, and Walkable, then combine them
 * to create different types of animals.
 */

/*
 * ADVANCED CHALLENGE 3: Interface with Generics
 * 
 * Create a generic interface that can work with different types.
 * For example, create a Storage<T> interface that can store
 * any type of object, then implement it for different storage
 * mechanisms (array, list, file, etc.).
 */

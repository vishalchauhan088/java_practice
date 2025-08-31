/*
 * TASK: Advanced Interface Patterns - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Implement complex interface-based design patterns
 * - Create interface hierarchies with multiple inheritance
 * - Build interface composition patterns
 * - Understand interface segregation principle
 * - Practice dependency inversion with interfaces
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create interface composition for vehicle system
 * 2. Implement interface segregation for document processing
 * 3. Build dependency inversion with payment system
 * 4. Create interface hierarchy for game entities
 * 5. Implement interface-based plugin system
 * 
 * HINT: Focus on how interfaces enable loose coupling and high cohesion!
 */

import java.util.*;

// ===== EXERCISE 1: Interface Composition Pattern =====
// TASK: Create a vehicle system using interface composition

interface Movable {
    void move();
    double getSpeed();
}

interface Flyable {
    void fly();
    double getAltitude();
}

interface Swimmable {
    void swim();
    double getDepth();
}

interface Drivable {
    void drive();
    void brake();
}

// TODO: CREATE VEHICLE CLASSES USING INTERFACE COMPOSITION
// HINT: Create classes that implement multiple interfaces to compose behavior

class Car implements Movable, Drivable {
    private double speed;
    private String model;
    
    public Car(String model) {
        this.model = model;
        this.speed = 0.0;
    }
    
    @Override
    public void move() {
        // TODO: IMPLEMENT MOVE BEHAVIOR
        // Print car movement and update speed
    }
    
    @Override
    public double getSpeed() {
        return speed;
    }
    
    @Override
    public void drive() {
        // TODO: IMPLEMENT DRIVE BEHAVIOR
        // Increase speed and print driving message
    }
    
    @Override
    public void brake() {
        // TODO: IMPLEMENT BRAKE BEHAVIOR
        // Decrease speed and print braking message
    }
}

class Airplane implements Movable, Flyable {
    private double speed;
    private double altitude;
    private String model;
    
    public Airplane(String model) {
        this.model = model;
        this.speed = 0.0;
        this.altitude = 0.0;
    }
    
    @Override
    public void move() {
        // TODO: IMPLEMENT MOVE BEHAVIOR
        // Print airplane movement on ground
    }
    
    @Override
    public double getSpeed() {
        return speed;
    }
    
    @Override
    public void fly() {
        // TODO: IMPLEMENT FLY BEHAVIOR
        // Increase altitude and speed, print flying message
    }
    
    @Override
    public double getAltitude() {
        return altitude;
    }
}

class Submarine implements Movable, Swimmable {
    private double speed;
    private double depth;
    private String model;
    
    public Submarine(String model) {
        this.model = model;
        this.speed = 0.0;
        this.depth = 0.0;
    }
    
    @Override
    public void move() {
        // TODO: IMPLEMENT MOVE BEHAVIOR
        // Print submarine movement underwater
    }
    
    @Override
    public double getSpeed() {
        return speed;
    }
    
    @Override
    public void swim() {
        // TODO: IMPLEMENT SWIM BEHAVIOR
        // Increase depth and speed, print swimming message
    }
    
    @Override
    public double getDepth() {
        return depth;
    }
}

// ===== EXERCISE 2: Interface Segregation Pattern =====
// TASK: Create document processing system with segregated interfaces

interface Readable {
    String read();
    boolean isReadable();
}

interface Writable {
    void write(String content);
    boolean isWritable();
}

interface Printable {
    void print();
    String getPrintFormat();
}

interface Editable {
    void edit(String newContent);
    void delete();
}

// TODO: CREATE DOCUMENT CLASSES USING INTERFACE SEGREGATION
// HINT: Different document types implement only the interfaces they need

class TextDocument implements Readable, Writable, Editable {
    private String content;
    private boolean isReadOnly;
    
    public TextDocument(String initialContent) {
        this.content = initialContent;
        this.isReadOnly = false;
    }
    
    @Override
    public String read() {
        // TODO: IMPLEMENT READ BEHAVIOR
        // Return the document content
    }
    
    @Override
    public boolean isReadable() {
        return true;
    }
    
    @Override
    public void write(String content) {
        // TODO: IMPLEMENT WRITE BEHAVIOR
        // Replace content if not read-only
    }
    
    @Override
    public boolean isWritable() {
        return !isReadOnly;
    }
    
    @Override
    public void edit(String newContent) {
        // TODO: IMPLEMENT EDIT BEHAVIOR
        // Append new content to existing content
    }
    
    @Override
    public void delete() {
        // TODO: IMPLEMENT DELETE BEHAVIOR
        // Clear the content
    }
}

class PDFDocument implements Readable, Printable {
    private String content;
    private String format;
    
    public PDFDocument(String content) {
        this.content = content;
        this.format = "PDF";
    }
    
    @Override
    public String read() {
        // TODO: IMPLEMENT READ BEHAVIOR
        // Return PDF content (simulated)
    }
    
    @Override
    public boolean isReadable() {
        return true;
    }
    
    @Override
    public void print() {
        // TODO: IMPLEMENT PRINT BEHAVIOR
        // Print PDF document
    }
    
    @Override
    public String getPrintFormat() {
        return format;
    }
}

// ===== EXERCISE 3: Dependency Inversion Pattern =====
// TASK: Create payment system using dependency inversion

interface PaymentMethod {
    boolean processPayment(double amount);
    String getPaymentType();
    double getBalance();
}

interface PaymentProcessor {
    boolean process(PaymentMethod method, double amount);
    String getProcessorName();
}

// TODO: IMPLEMENT PAYMENT SYSTEM WITH DEPENDENCY INVERSION
// HINT: High-level modules should depend on abstractions, not concretions

class CreditCard implements PaymentMethod {
    private String cardNumber;
    private double balance;
    
    public CreditCard(String cardNumber, double balance) {
        this.cardNumber = cardNumber;
        this.balance = balance;
    }
    
    @Override
    public boolean processPayment(double amount) {
        // TODO: IMPLEMENT CREDIT CARD PAYMENT
        // Check if balance is sufficient and process payment
    }
    
    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
    
    @Override
    public double getBalance() {
        return balance;
    }
}

class PayPal implements PaymentMethod {
    private String email;
    private double balance;
    
    public PayPal(String email, double balance) {
        this.email = email;
        this.balance = balance;
    }
    
    @Override
    public boolean processPayment(double amount) {
        // TODO: IMPLEMENT PAYPAL PAYMENT
        // Check if balance is sufficient and process payment
    }
    
    @Override
    public String getPaymentType() {
        return "PayPal";
    }
    
    @Override
    public double getBalance() {
        return balance;
    }
}

class PaymentGateway implements PaymentProcessor {
    private String name;
    
    public PaymentGateway(String name) {
        this.name = name;
    }
    
    @Override
    public boolean process(PaymentMethod method, double amount) {
        // TODO: IMPLEMENT PAYMENT PROCESSING
        // Use the payment method to process the payment
        // Return true if successful, false otherwise
    }
    
    @Override
    public String getProcessorName() {
        return name;
    }
}

class ShoppingCart {
    private PaymentProcessor processor;
    private List<Double> items = new ArrayList<>();
    
    public ShoppingCart(PaymentProcessor processor) {
        this.processor = processor;
    }
    
    public void addItem(double price) {
        items.add(price);
    }
    
    public boolean checkout(PaymentMethod paymentMethod) {
        // TODO: IMPLEMENT CHECKOUT
        // Calculate total and process payment using the processor
    }
    
    public double getTotal() {
        // TODO: IMPLEMENT TOTAL CALCULATION
        // Return sum of all items
    }
}

// ===== EXERCISE 4: Interface Hierarchy for Game Entities =====
// TASK: Create game entity system with interface hierarchy

interface GameObject {
    String getName();
    void update();
    boolean isActive();
}

interface Renderable extends GameObject {
    void render();
    String getRenderType();
}

interface Collidable extends GameObject {
    boolean checkCollision(Collidable other);
    double getX();
    double getY();
}

interface MovableEntity extends GameObject {
    void move(double deltaX, double deltaY);
    double getSpeed();
}

interface Destructible extends GameObject {
    void takeDamage(int damage);
    int getHealth();
    boolean isDestroyed();
}

// TODO: CREATE GAME ENTITIES USING INTERFACE HIERARCHY
// HINT: Create classes that implement multiple interfaces from the hierarchy

class Player implements Renderable, Collidable, MovableEntity, Destructible {
    private String name;
    private double x, y;
    private double speed;
    private int health;
    private boolean active;
    
    public Player(String name, double x, double y) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.speed = 5.0;
        this.health = 100;
        this.active = true;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public void update() {
        // TODO: IMPLEMENT PLAYER UPDATE
        // Update player state, check for destroyed status
    }
    
    @Override
    public boolean isActive() {
        return active;
    }
    
    @Override
    public void render() {
        // TODO: IMPLEMENT PLAYER RENDERING
        // Print player rendering information
    }
    
    @Override
    public String getRenderType() {
        return "Player";
    }
    
    @Override
    public boolean checkCollision(Collidable other) {
        // TODO: IMPLEMENT COLLISION DETECTION
        // Simple distance-based collision detection
    }
    
    @Override
    public double getX() {
        return x;
    }
    
    @Override
    public double getY() {
        return y;
    }
    
    @Override
    public void move(double deltaX, double deltaY) {
        // TODO: IMPLEMENT PLAYER MOVEMENT
        // Update position based on delta values
    }
    
    @Override
    public double getSpeed() {
        return speed;
    }
    
    @Override
    public void takeDamage(int damage) {
        // TODO: IMPLEMENT DAMAGE SYSTEM
        // Reduce health and check if destroyed
    }
    
    @Override
    public int getHealth() {
        return health;
    }
    
    @Override
    public boolean isDestroyed() {
        return health <= 0;
    }
}

// ===== EXERCISE 5: Interface-Based Plugin System =====
// TASK: Create a plugin system using interfaces

interface Plugin {
    String getName();
    String getVersion();
    void initialize();
    void execute();
    void cleanup();
}

interface PluginManager {
    void registerPlugin(Plugin plugin);
    void unregisterPlugin(String pluginName);
    Plugin getPlugin(String pluginName);
    List<Plugin> getAllPlugins();
    void executeAllPlugins();
}

// TODO: IMPLEMENT PLUGIN SYSTEM
// HINT: Create different plugin types and a manager to handle them

class CalculatorPlugin implements Plugin {
    private String name;
    private String version;
    
    public CalculatorPlugin() {
        this.name = "Calculator";
        this.version = "1.0";
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getVersion() {
        return version;
    }
    
    @Override
    public void initialize() {
        // TODO: IMPLEMENT PLUGIN INITIALIZATION
        // Print initialization message
    }
    
    @Override
    public void execute() {
        // TODO: IMPLEMENT PLUGIN EXECUTION
        // Perform some calculation and print result
    }
    
    @Override
    public void cleanup() {
        // TODO: IMPLEMENT PLUGIN CLEANUP
        // Print cleanup message
    }
}

class LoggerPlugin implements Plugin {
    private String name;
    private String version;
    
    public LoggerPlugin() {
        this.name = "Logger";
        this.version = "1.0";
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getVersion() {
        return version;
    }
    
    @Override
    public void initialize() {
        // TODO: IMPLEMENT LOGGER INITIALIZATION
        // Print logger initialization message
    }
    
    @Override
    public void execute() {
        // TODO: IMPLEMENT LOGGER EXECUTION
        // Log some sample messages
    }
    
    @Override
    public void cleanup() {
        // TODO: IMPLEMENT LOGGER CLEANUP
        // Print cleanup message
    }
}

class SimplePluginManager implements PluginManager {
    private Map<String, Plugin> plugins = new HashMap<>();
    
    @Override
    public void registerPlugin(Plugin plugin) {
        // TODO: IMPLEMENT PLUGIN REGISTRATION
        // Add plugin to the map and initialize it
    }
    
    @Override
    public void unregisterPlugin(String pluginName) {
        // TODO: IMPLEMENT PLUGIN UNREGISTRATION
        // Remove plugin from map and cleanup
    }
    
    @Override
    public Plugin getPlugin(String pluginName) {
        return plugins.get(pluginName);
    }
    
    @Override
    public List<Plugin> getAllPlugins() {
        return new ArrayList<>(plugins.values());
    }
    
    @Override
    public void executeAllPlugins() {
        // TODO: IMPLEMENT PLUGIN EXECUTION
        // Execute all registered plugins
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class InterfaceAdvancedPatterns {
    public static void main(String[] args) {
        System.out.println("=== Advanced Interface Patterns Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Interface Composition
        /*
        System.out.println("\n--- Testing Interface Composition ---");
        Car car = new Car("Toyota");
        Airplane plane = new Airplane("Boeing 747");
        Submarine sub = new Submarine("Nautilus");
        
        car.drive();
        car.move();
        System.out.println("Car speed: " + car.getSpeed());
        
        plane.fly();
        plane.move();
        System.out.println("Plane altitude: " + plane.getAltitude());
        
        sub.swim();
        sub.move();
        System.out.println("Submarine depth: " + sub.getDepth());
        */
        
        // Test Exercise 2: Interface Segregation
        /*
        System.out.println("\n--- Testing Interface Segregation ---");
        TextDocument textDoc = new TextDocument("Hello World");
        PDFDocument pdfDoc = new PDFDocument("PDF Content");
        
        System.out.println("Text document readable: " + textDoc.isReadable());
        System.out.println("Text document writable: " + textDoc.isWritable());
        textDoc.write("New content");
        System.out.println("Text content: " + textDoc.read());
        
        System.out.println("PDF document readable: " + pdfDoc.isReadable());
        pdfDoc.print();
        */
        
        // Test Exercise 3: Dependency Inversion
        /*
        System.out.println("\n--- Testing Dependency Inversion ---");
        PaymentGateway gateway = new PaymentGateway("Stripe");
        CreditCard card = new CreditCard("1234-5678-9012-3456", 1000.0);
        PayPal paypal = new PayPal("user@example.com", 500.0);
        
        ShoppingCart cart = new ShoppingCart(gateway);
        cart.addItem(100.0);
        cart.addItem(50.0);
        
        System.out.println("Total: " + cart.getTotal());
        System.out.println("Checkout with card: " + cart.checkout(card));
        System.out.println("Checkout with PayPal: " + cart.checkout(paypal));
        */
        
        // Test Exercise 4: Interface Hierarchy
        /*
        System.out.println("\n--- Testing Interface Hierarchy ---");
        Player player = new Player("Hero", 0.0, 0.0);
        
        player.render();
        player.move(10.0, 5.0);
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        
        player.takeDamage(20);
        System.out.println("Player health: " + player.getHealth());
        System.out.println("Player destroyed: " + player.isDestroyed());
        */
        
        // Test Exercise 5: Plugin System
        /*
        System.out.println("\n--- Testing Plugin System ---");
        SimplePluginManager manager = new SimplePluginManager();
        
        manager.registerPlugin(new CalculatorPlugin());
        manager.registerPlugin(new LoggerPlugin());
        
        System.out.println("Registered plugins: " + manager.getAllPlugins().size());
        manager.executeAllPlugins();
        
        manager.unregisterPlugin("Calculator");
        System.out.println("Remaining plugins: " + manager.getAllPlugins().size());
        */
        
        System.out.println("\n=== All advanced interface patterns completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Interface Composition
 * - Combine multiple interfaces to create complex behaviors
 * - Each interface should have a single responsibility
 * - Classes implement only the interfaces they need
 * - This promotes code reuse and flexibility
 */

/*
 * HINT 2: Interface Segregation
 * - Keep interfaces small and focused
 * - Clients should not depend on methods they don't use
 * - Split large interfaces into smaller, specific ones
 * - This reduces coupling and improves maintainability
 */

/*
 * HINT 3: Dependency Inversion
 * - High-level modules should not depend on low-level modules
 * - Both should depend on abstractions
 * - Abstractions should not depend on details
 * - Use interfaces to define contracts
 */

/*
 * HINT 4: Interface Hierarchy
 * - Use inheritance to create interface hierarchies
 * - Child interfaces can add new methods
 * - Classes can implement multiple interfaces
 * - This provides flexibility in behavior composition
 */

/*
 * HINT 5: Plugin System
 * - Define clear contracts through interfaces
 * - Use a manager to handle plugin lifecycle
 * - Plugins should be loosely coupled
 * - Consider using reflection for dynamic loading
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Interface Proxy Pattern
 * 
 * Create a proxy system that can intercept interface method calls
 * and add cross-cutting concerns like logging, caching, or security.
 */

/*
 * ADVANCED CHALLENGE 2: Interface Adapter Pattern
 * 
 * Implement adapters that allow incompatible interfaces to work together
 * by creating wrapper classes that implement the target interface.
 */

/*
 * ADVANCED CHALLENGE 3: Interface Bridge Pattern
 * 
 * Create a bridge pattern that decouples abstraction from implementation
 * using interfaces, allowing both to vary independently.
 */

/*
 * TASK: Advanced Polymorphism Patterns - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Implement the Strategy pattern with polymorphism
 * - Create Factory pattern using polymorphic behavior
 * - Build Observer pattern with dynamic method dispatch
 * - Understand Command pattern with polymorphic commands
 * - Practice Template Method pattern with inheritance
 * 
 * EXERCISES TO COMPLETE:
 * 1. Implement Strategy pattern for different sorting algorithms
 * 2. Create Factory pattern for creating different types of vehicles
 * 3. Build Observer pattern for a news agency system
 * 4. Implement Command pattern for a simple calculator
 * 5. Create Template Method pattern for document processing
 * 
 * HINT: Focus on how polymorphism enables flexible and extensible design patterns!
 */

import java.util.*;

// ===== EXERCISE 1: Strategy Pattern Implementation =====
// TASK: Implement different sorting strategies using polymorphism

interface SortStrategy {
    void sort(int[] array);
    String getStrategyName();
}

// TODO: IMPLEMENT THREE DIFFERENT SORTING STRATEGIES
// HINT: Create classes that implement SortStrategy interface
// 1. BubbleSortStrategy: implement bubble sort algorithm
// 2. QuickSortStrategy: implement quick sort algorithm  
// 3. SelectionSortStrategy: implement selection sort algorithm

class BubbleSortStrategy implements SortStrategy {
    @Override
    public void sort(int[] array) {
        // TODO: IMPLEMENT BUBBLE SORT
        // HINT: Use nested loops to compare adjacent elements
        // Print "Sorting using Bubble Sort" before sorting
        // After sorting, print "Bubble sort completed"
    }
    
    @Override
    public String getStrategyName() {
        return "Bubble Sort";
    }
}

class QuickSortStrategy implements SortStrategy {
    @Override
    public void sort(int[] array) {
        // TODO: IMPLEMENT QUICK SORT
        // HINT: Use recursive approach with pivot selection
        // Print "Sorting using Quick Sort" before sorting
        // After sorting, print "Quick sort completed"
    }
    
    @Override
    public String getStrategyName() {
        return "Quick Sort";
    }
}

class SelectionSortStrategy implements SortStrategy {
    @Override
    public void sort(int[] array) {
        // TODO: IMPLEMENT SELECTION SORT
        // HINT: Find minimum element and swap with current position
        // Print "Sorting using Selection Sort" before sorting
        // After sorting, print "Selection sort completed"
    }
    
    @Override
    public String getStrategyName() {
        return "Selection Sort";
    }
}

class Sorter {
    private SortStrategy strategy;
    
    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void sortArray(int[] array) {
        if (strategy == null) {
            System.out.println("No strategy set!");
            return;
        }
        strategy.sort(array);
    }
    
    public String getCurrentStrategy() {
        return strategy != null ? strategy.getStrategyName() : "None";
    }
}

// ===== EXERCISE 2: Factory Pattern Implementation =====
// TASK: Create a vehicle factory using polymorphic behavior

interface Vehicle {
    void start();
    void stop();
    void accelerate();
    String getVehicleType();
}

// TODO: IMPLEMENT THREE DIFFERENT VEHICLE TYPES
// HINT: Create classes that implement Vehicle interface
// 1. Car: implement car-specific behavior
// 2. Motorcycle: implement motorcycle-specific behavior
// 3. Truck: implement truck-specific behavior

class Car implements Vehicle {
    @Override
    public void start() {
        // TODO: IMPLEMENT CAR START BEHAVIOR
        // Print "Car engine starting with key ignition"
    }
    
    @Override
    public void stop() {
        // TODO: IMPLEMENT CAR STOP BEHAVIOR
        // Print "Car engine stopping, applying brakes"
    }
    
    @Override
    public void accelerate() {
        // TODO: IMPLEMENT CAR ACCELERATION
        // Print "Car accelerating smoothly"
    }
    
    @Override
    public String getVehicleType() {
        return "Car";
    }
}

class Motorcycle implements Vehicle {
    @Override
    public void start() {
        // TODO: IMPLEMENT MOTORCYCLE START BEHAVIOR
        // Print "Motorcycle starting with kick start"
    }
    
    @Override
    public void stop() {
        // TODO: IMPLEMENT MOTORCYCLE STOP BEHAVIOR
        // Print "Motorcycle stopping, engine cutting off"
    }
    
    @Override
    public void accelerate() {
        // TODO: IMPLEMENT MOTORCYCLE ACCELERATION
        // Print "Motorcycle accelerating with throttle"
    }
    
    @Override
    public String getVehicleType() {
        return "Motorcycle";
    }
}

class Truck implements Vehicle {
    @Override
    public void start() {
        // TODO: IMPLEMENT TRUCK START BEHAVIOR
        // Print "Truck engine starting with air brake release"
    }
    
    @Override
    public void stop() {
        // TODO: IMPLEMENT TRUCK STOP BEHAVIOR
        // Print "Truck stopping, applying air brakes"
    }
    
    @Override
    public void accelerate() {
        // TODO: IMPLEMENT TRUCK ACCELERATION
        // Print "Truck accelerating slowly due to heavy load"
    }
    
    @Override
    public String getVehicleType() {
        return "Truck";
    }
}

class VehicleFactory {
    // TODO: IMPLEMENT FACTORY METHODS
    // HINT: Create static methods that return different vehicle types
    // - createCar(): return new Car()
    // - createMotorcycle(): return new Motorcycle()
    // - createTruck(): return new Truck()
    // - createVehicle(String type): return vehicle based on type string
}

// ===== EXERCISE 3: Observer Pattern Implementation =====
// TASK: Create a news agency system with observers

interface Observer {
    void update(String news);
    String getObserverName();
}

interface Subject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String news);
}

// TODO: IMPLEMENT NEWS AGENCY AND OBSERVERS
// HINT: Create classes that implement Observer and Subject interfaces

class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private String latestNews;
    
    @Override
    public void registerObserver(Observer observer) {
        // TODO: IMPLEMENT OBSERVER REGISTRATION
        // Add observer to the list if not already present
    }
    
    @Override
    public void removeObserver(Observer observer) {
        // TODO: IMPLEMENT OBSERVER REMOVAL
        // Remove observer from the list
    }
    
    @Override
    public void notifyObservers(String news) {
        // TODO: IMPLEMENT OBSERVER NOTIFICATION
        // Update latestNews and notify all observers
    }
    
    public void publishNews(String news) {
        System.out.println("News Agency: Publishing - " + news);
        notifyObservers(news);
    }
}

class NewsChannel implements Observer {
    private String channelName;
    
    public NewsChannel(String channelName) {
        this.channelName = channelName;
    }
    
    @Override
    public void update(String news) {
        // TODO: IMPLEMENT NEWS UPDATE
        // Print channel name and the received news
    }
    
    @Override
    public String getObserverName() {
        return channelName;
    }
}

// ===== EXERCISE 4: Command Pattern Implementation =====
// TASK: Create a calculator using command pattern

interface Command {
    void execute();
    void undo();
    String getCommandName();
}

class Calculator {
    private int result = 0;
    private Stack<Command> commandHistory = new Stack<>();
    
    public void executeCommand(Command command) {
        // TODO: IMPLEMENT COMMAND EXECUTION
        // Execute command and add to history
    }
    
    public void undoLastCommand() {
        // TODO: IMPLEMENT UNDO FUNCTIONALITY
        // Undo last command and remove from history
    }
    
    public int getResult() {
        return result;
    }
    
    public void setResult(int result) {
        this.result = result;
    }
}

// TODO: IMPLEMENT CALCULATOR COMMANDS
// HINT: Create classes that implement Command interface
// 1. AddCommand: adds a number to current result
// 2. SubtractCommand: subtracts a number from current result
// 3. MultiplyCommand: multiplies current result by a number
// 4. DivideCommand: divides current result by a number

class AddCommand implements Command {
    private Calculator calculator;
    private int operand;
    
    public AddCommand(Calculator calculator, int operand) {
        this.calculator = calculator;
        this.operand = operand;
    }
    
    @Override
    public void execute() {
        // TODO: IMPLEMENT ADD EXECUTION
        // Add operand to calculator result
    }
    
    @Override
    public void undo() {
        // TODO: IMPLEMENT ADD UNDO
        // Subtract operand from calculator result
    }
    
    @Override
    public String getCommandName() {
        return "Add " + operand;
    }
}

// ===== EXERCISE 5: Template Method Pattern Implementation =====
// TASK: Create document processing using template method pattern

abstract class DocumentProcessor {
    // Template method - defines the algorithm structure
    public final void processDocument() {
        // TODO: IMPLEMENT TEMPLATE METHOD
        // Call these methods in order:
        // 1. openDocument()
        // 2. readContent()
        // 3. processContent()
        // 4. saveDocument()
        // 5. closeDocument()
    }
    
    // Abstract methods - must be implemented by subclasses
    protected abstract void openDocument();
    protected abstract String readContent();
    protected abstract void processContent();
    protected abstract void saveDocument();
    protected abstract void closeDocument();
    
    // Hook method - can be overridden by subclasses
    protected void validateDocument() {
        System.out.println("Default document validation");
    }
}

// TODO: IMPLEMENT DOCUMENT PROCESSORS
// HINT: Create classes that extend DocumentProcessor
// 1. TextDocumentProcessor: process text documents
// 2. PDFDocumentProcessor: process PDF documents
// 3. ImageDocumentProcessor: process image documents

class TextDocumentProcessor extends DocumentProcessor {
    @Override
    protected void openDocument() {
        // TODO: IMPLEMENT TEXT DOCUMENT OPENING
        // Print "Opening text document"
    }
    
    @Override
    protected String readContent() {
        // TODO: IMPLEMENT TEXT CONTENT READING
        // Print "Reading text content" and return "Sample text content"
    }
    
    @Override
    protected void processContent() {
        // TODO: IMPLEMENT TEXT CONTENT PROCESSING
        // Print "Processing text content - converting to uppercase"
    }
    
    @Override
    protected void saveDocument() {
        // TODO: IMPLEMENT TEXT DOCUMENT SAVING
        // Print "Saving processed text document"
    }
    
    @Override
    protected void closeDocument() {
        // TODO: IMPLEMENT TEXT DOCUMENT CLOSING
        // Print "Closing text document"
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class PolymorphismAdvancedPatterns {
    public static void main(String[] args) {
        System.out.println("=== Advanced Polymorphism Patterns Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: Strategy Pattern
        /*
        System.out.println("\n--- Testing Strategy Pattern ---");
        Sorter sorter = new Sorter();
        int[] array = {64, 34, 25, 12, 22, 11, 90};
        
        sorter.setStrategy(new BubbleSortStrategy());
        sorter.sortArray(array.clone());
        
        sorter.setStrategy(new QuickSortStrategy());
        sorter.sortArray(array.clone());
        
        sorter.setStrategy(new SelectionSortStrategy());
        sorter.sortArray(array.clone());
        */
        
        // Test Exercise 2: Factory Pattern
        /*
        System.out.println("\n--- Testing Factory Pattern ---");
        Vehicle car = VehicleFactory.createCar();
        Vehicle motorcycle = VehicleFactory.createMotorcycle();
        Vehicle truck = VehicleFactory.createTruck();
        
        car.start();
        car.accelerate();
        car.stop();
        
        motorcycle.start();
        motorcycle.accelerate();
        motorcycle.stop();
        
        truck.start();
        truck.accelerate();
        truck.stop();
        */
        
        // Test Exercise 3: Observer Pattern
        /*
        System.out.println("\n--- Testing Observer Pattern ---");
        NewsAgency agency = new NewsAgency();
        NewsChannel channel1 = new NewsChannel("CNN");
        NewsChannel channel2 = new NewsChannel("BBC");
        
        agency.registerObserver(channel1);
        agency.registerObserver(channel2);
        
        agency.publishNews("Breaking: Java programming is awesome!");
        */
        
        // Test Exercise 4: Command Pattern
        /*
        System.out.println("\n--- Testing Command Pattern ---");
        Calculator calc = new Calculator();
        
        calc.executeCommand(new AddCommand(calc, 10));
        calc.executeCommand(new AddCommand(calc, 5));
        System.out.println("Result: " + calc.getResult());
        
        calc.undoLastCommand();
        System.out.println("After undo: " + calc.getResult());
        */
        
        // Test Exercise 5: Template Method Pattern
        /*
        System.out.println("\n--- Testing Template Method Pattern ---");
        DocumentProcessor textProcessor = new TextDocumentProcessor();
        textProcessor.processDocument();
        */
        
        System.out.println("\n=== All advanced patterns completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Strategy Pattern
 * - Define a family of algorithms (strategies)
 * - Make them interchangeable at runtime
 * - Encapsulate what varies
 * - Favor composition over inheritance
 */

/*
 * HINT 2: Factory Pattern
 * - Create objects without specifying exact classes
 * - Use static methods for simple factories
 * - Consider using enums for factory types
 * - Return interface types, not concrete classes
 */

/*
 * HINT 3: Observer Pattern
 * - Define one-to-many dependency between objects
 * - When one object changes, all dependents are notified
 * - Use List to store observers
 * - Notify all observers when state changes
 */

/*
 * HINT 4: Command Pattern
 * - Encapsulate requests as objects
 * - Parameterize clients with different requests
 * - Queue operations and support undo
 * - Store command history for undo functionality
 */

/*
 * HINT 5: Template Method Pattern
 * - Define algorithm skeleton in base class
 * - Let subclasses override specific steps
 * - Use final for template method
 * - Use abstract methods for required steps
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Composite Pattern
 * 
 * Create a file system structure where files and folders
 * can be treated uniformly using polymorphism.
 */

/*
 * ADVANCED CHALLENGE 2: Decorator Pattern
 * 
 * Implement a coffee ordering system where you can add
 * different condiments (milk, sugar, etc.) to coffee
 * using decorator pattern.
 */

/*
 * ADVANCED CHALLENGE 3: State Pattern
 * 
 * Create a vending machine that changes behavior based
 * on its current state (idle, has money, sold, sold out).
 */

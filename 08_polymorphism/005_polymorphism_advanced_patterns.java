/*
TASK: Learn and practice advanced polymorphism patterns in Java

LEARNING OBJECTIVES:
- Understand advanced polymorphism patterns
- Learn about design patterns using polymorphism
- Practice strategy pattern implementation
- Understand factory pattern with polymorphism
- Learn about visitor pattern and double dispatch

EXERCISES TO COMPLETE:
1. Implement strategy pattern
2. Practice factory pattern
3. Work with visitor pattern
4. Understand command pattern
5. Handle observer pattern

HINT: Advanced polymorphism patterns make code more flexible and maintainable!
*/

public class PolymorphismAdvancedPatterns {
    public static void main(String[] args) {
        // Basic advanced polymorphism patterns
        System.out.println("=== Basic Advanced Polymorphism Patterns ===");
        
        // Strategy pattern demonstration
        PaymentStrategy creditCard = new CreditCardPayment("1234567890123456");
        PaymentStrategy paypal = new PayPalPayment("user@example.com");
        
        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(creditCard);
        cart.checkout(100.0);
        
        cart.setPaymentStrategy(paypal);
        cart.checkout(50.0);
        
        // TODO: YOUR TURN! Add your own advanced polymorphism pattern practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Strategy Pattern
        // System.out.println("=== Strategy Pattern ===");
        // 
        // interface SortStrategy {
        //     void sort(int[] array);
        // }
        // 
        // class BubbleSort implements SortStrategy {
        //     @Override
        //     public void sort(int[] array) {
        //         System.out.println("Sorting using Bubble Sort");
        //         // Implementation here
        //     }
        // }
        // 
        // class QuickSort implements SortStrategy {
        //     @Override
        //     public void sort(int[] array) {
        //         System.out.println("Sorting using Quick Sort");
        //         // Implementation here
        //     }
        // }
        // 
        // class Sorter {
        //     private SortStrategy strategy;
        //     
        //     void setStrategy(SortStrategy strategy) {
        //         this.strategy = strategy;
        //     }
        //     
        //     void sort(int[] array) {
        //         strategy.sort(array);
        //     }
        // }
        // 
        // Sorter sorter = new Sorter();
        // int[] array = {5, 2, 8, 1, 9};
        // 
        // sorter.setStrategy(new BubbleSort());
        // sorter.sort(array);
        // 
        // sorter.setStrategy(new QuickSort());
        // sorter.sort(array);
        
        // Task 2: Factory Pattern
        // System.out.println("\n=== Factory Pattern ===");
        // 
        // interface Animal {
        //     void makeSound();
        // }
        // 
        // class Dog implements Animal {
        //     @Override
        //     public void makeSound() {
        //         System.out.println("Woof!");
        //     }
        // }
        // 
        // class Cat implements Animal {
        //     @Override
        //     public void makeSound() {
        //         System.out.println("Meow!");
        //     }
        // }
        // 
        // class AnimalFactory {
        //     static Animal createAnimal(String type) {
        //         switch (type.toLowerCase()) {
        //             case "dog":
        //                 return new Dog();
        //             case "cat":
        //                 return new Cat();
        //             default:
        //                 throw new IllegalArgumentException("Unknown animal type: " + type);
        //         }
        //     }
        // }
        // 
        // Animal dog = AnimalFactory.createAnimal("dog");
        // Animal cat = AnimalFactory.createAnimal("cat");
        // 
        // dog.makeSound();
        // cat.makeSound();
        
        // Task 3: Visitor Pattern
        // System.out.println("\n=== Visitor Pattern ===");
        // 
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
        //         visitor.visit(this);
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
        //         visitor.visit(this);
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
        //     element.accept(visitor);
        // }
        
        // Task 4: Command Pattern
        // System.out.println("\n=== Command Pattern ===");
        // 
        // interface Command {
        //     void execute();
        // }
        // 
        // class Light {
        //     void turnOn() {
        //         System.out.println("Light is ON");
        //     }
        //     
        //     void turnOff() {
        //         System.out.println("Light is OFF");
        //     }
        // }
        // 
        // class LightOnCommand implements Command {
        //     private Light light;
        //     
        //     LightOnCommand(Light light) {
        //         this.light = light;
        //     }
        //     
        //     @Override
        //     public void execute() {
        //         light.turnOn();
        //     }
        // }
        // 
        // class LightOffCommand implements Command {
        //     private Light light;
        //     
        //     LightOffCommand(Light light) {
        //         this.light = light;
        //     }
        //     
        //     @Override
        //     public void execute() {
        //         light.turnOff();
        //     }
        // }
        // 
        // class RemoteControl {
        //     private Command command;
        //     
        //     void setCommand(Command command) {
        //         this.command = command;
        //     }
        //     
        //     void pressButton() {
        //         command.execute();
        //     }
        // }
        // 
        // Light light = new Light();
        // RemoteControl remote = new RemoteControl();
        // 
        // remote.setCommand(new LightOnCommand(light));
        // remote.pressButton();
        // 
        // remote.setCommand(new LightOffCommand(light));
        // remote.pressButton();
        
        // Task 5: Observer Pattern
        // System.out.println("\n=== Observer Pattern ===");
        // 
        // interface Observer {
        //     void update(String message);
        // }
        // 
        // interface Subject {
        //     void registerObserver(Observer observer);
        //     void removeObserver(Observer observer);
        //     void notifyObservers(String message);
        // }
        // 
        // class NewsAgency implements Subject {
        //     private java.util.List<Observer> observers = new java.util.ArrayList<>();
        //     
        //     @Override
        //     public void registerObserver(Observer observer) {
        //         observers.add(observer);
        //     }
        //     
        //     @Override
        //     public void removeObserver(Observer observer) {
        //         observers.remove(observer);
        //     }
        //     
        //     @Override
        //     public void notifyObservers(String message) {
        //         for (Observer observer : observers) {
        //             observer.update(message);
        //         }
        //     }
        //     
        //     void publishNews(String news) {
        //         System.out.println("News Agency: " + news);
        //         notifyObservers(news);
        //     }
        // }
        // 
        // class NewsChannel implements Observer {
        //     private String name;
        //     
        //     NewsChannel(String name) {
        //         this.name = name;
        //     }
        //     
        //     @Override
        //     public void update(String message) {
        //         System.out.println(name + " received: " + message);
        //     }
        // }
        // 
        // NewsAgency agency = new NewsAgency();
        // NewsChannel channel1 = new NewsChannel("CNN");
        // NewsChannel channel2 = new NewsChannel("BBC");
        // 
        // agency.registerObserver(channel1);
        // agency.registerObserver(channel2);
        // 
        // agency.publishNews("Breaking news!");
        
        // Task 6: Template Method Pattern
        // System.out.println("\n=== Template Method Pattern ===");
        // 
        // abstract class Beverage {
        //     final void prepareBeverage() {
        //         boilWater();
        //         brew();
        //         pourInCup();
        //         addCondiments();
        //     }
        //     
        //     void boilWater() {
        //         System.out.println("Boiling water");
        //     }
        //     
        //     abstract void brew();
        //     
        //     void pourInCup() {
        //         System.out.println("Pouring into cup");
        //     }
        //     
        //     abstract void addCondiments();
        // }
        // 
        // class Coffee extends Beverage {
        //     @Override
        //     void brew() {
        //         System.out.println("Brewing coffee");
        //     }
        //     
        //     @Override
        //     void addCondiments() {
        //         System.out.println("Adding sugar and milk");
        //     }
        // }
        // 
        // class Tea extends Beverage {
        //     @Override
        //     void brew() {
        //         System.out.println("Steeping tea");
        //     }
        //     
        //     @Override
        //     void addCondiments() {
        //         System.out.println("Adding lemon");
        //     }
        // }
        // 
        // Beverage coffee = new Coffee();
        // Beverage tea = new Tea();
        // 
        // coffee.prepareBeverage();
        // System.out.println("---");
        // tea.prepareBeverage();
        
        // Task 7: State Pattern
        // System.out.println("\n=== State Pattern ===");
        // 
        // interface State {
        //     void handle(Context context);
        // }
        // 
        // class Context {
        //     private State state;
        //     
        //     Context(State state) {
        //         this.state = state;
        //     }
        //     
        //     void setState(State state) {
        //         this.state = state;
        //     }
        //     
        //     void request() {
        //         state.handle(this);
        //     }
        // }
        // 
        // class ConcreteStateA implements State {
        //     @Override
        //     public void handle(Context context) {
        //         System.out.println("Handling in State A");
        //         context.setState(new ConcreteStateB());
        //     }
        // }
        // 
        // class ConcreteStateB implements State {
        //     @Override
        //     public void handle(Context context) {
        //         System.out.println("Handling in State B");
        //         context.setState(new ConcreteStateA());
        //     }
        // }
        // 
        // Context context = new Context(new ConcreteStateA());
        // context.request();
        // context.request();
        // context.request();
        
        // Task 8: Chain of Responsibility Pattern
        // System.out.println("\n=== Chain of Responsibility Pattern ===");
        // 
        // abstract class Handler {
        //     protected Handler successor;
        //     
        //     void setSuccessor(Handler successor) {
        //         this.successor = successor;
        //     }
        //     
        //     abstract void handleRequest(int request);
        // }
        // 
        // class ConcreteHandlerA extends Handler {
        //     @Override
        //     void handleRequest(int request) {
        //         if (request >= 0 && request < 10) {
        //             System.out.println("Handler A handled request " + request);
        //         } else if (successor != null) {
        //             successor.handleRequest(request);
        //         }
        //     }
        // }
        // 
        // class ConcreteHandlerB extends Handler {
        //     @Override
        //     void handleRequest(int request) {
        //         if (request >= 10 && request < 20) {
        //             System.out.println("Handler B handled request " + request);
        //         } else if (successor != null) {
        //             successor.handleRequest(request);
        //         }
        //     }
        // }
        // 
        // Handler handlerA = new ConcreteHandlerA();
        // Handler handlerB = new ConcreteHandlerB();
        // handlerA.setSuccessor(handlerB);
        // 
        // handlerA.handleRequest(5);
        // handlerA.handleRequest(15);
        
        // Task 9: Decorator Pattern
        // System.out.println("\n=== Decorator Pattern ===");
        // 
        // interface Component {
        //     void operation();
        // }
        // 
        // class ConcreteComponent implements Component {
        //     @Override
        //     public void operation() {
        //         System.out.println("Concrete Component operation");
        //     }
        // }
        // 
        // abstract class Decorator implements Component {
        //     protected Component component;
        //     
        //     Decorator(Component component) {
        //         this.component = component;
        //     }
        //     
        //     @Override
        //     public void operation() {
        //         component.operation();
        //     }
        // }
        // 
        // class ConcreteDecoratorA extends Decorator {
        //     ConcreteDecoratorA(Component component) {
        //         super(component);
        //     }
        //     
        //     @Override
        //     public void operation() {
        //         super.operation();
        //         System.out.println("Decorator A added behavior");
        //     }
        // }
        // 
        // class ConcreteDecoratorB extends Decorator {
        //     ConcreteDecoratorB(Component component) {
        //         super(component);
        //     }
        //     
        //     @Override
        //     public void operation() {
        //         super.operation();
        //         System.out.println("Decorator B added behavior");
        //     }
        // }
        // 
        // Component component = new ConcreteComponent();
        // Component decoratedA = new ConcreteDecoratorA(component);
        // Component decoratedB = new ConcreteDecoratorB(decoratedA);
        // 
        // decoratedB.operation();
        
        // Task 10: Composite Pattern
        // System.out.println("\n=== Composite Pattern ===");
        // 
        // abstract class FileSystemComponent {
        //     protected String name;
        //     
        //     FileSystemComponent(String name) {
        //         this.name = name;
        //     }
        //     
        //     abstract void display(int depth);
        // }
        // 
        // class File extends FileSystemComponent {
        //     File(String name) {
        //         super(name);
        //     }
        //     
        //     @Override
        //     void display(int depth) {
        //         System.out.println("  ".repeat(depth) + "File: " + name);
        //     }
        // }
        // 
        // class Directory extends FileSystemComponent {
        //     private java.util.List<FileSystemComponent> children = new java.util.ArrayList<>();
        //     
        //     Directory(String name) {
        //         super(name);
        //     }
        //     
        //     void add(FileSystemComponent component) {
        //         children.add(component);
        //     }
        //     
        //     void remove(FileSystemComponent component) {
        //         children.remove(component);
        //     }
        //     
        //     @Override
        //     void display(int depth) {
        //         System.out.println("  ".repeat(depth) + "Directory: " + name);
        //         for (FileSystemComponent child : children) {
        //             child.display(depth + 1);
        //         }
        //     }
        // }
        // 
        // Directory root = new Directory("Root");
        // Directory documents = new Directory("Documents");
        // File file1 = new File("file1.txt");
        // File file2 = new File("file2.txt");
        // 
        // root.add(documents);
        // documents.add(file1);
        // documents.add(file2);
        // 
        // root.display(0);
    }
}

// Basic classes for demonstration
interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    
    CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using credit card ending in " + 
                          cardNumber.substring(cardNumber.length() - 4));
    }
}

class PayPalPayment implements PaymentStrategy {
    private String email;
    
    PayPalPayment(String email) {
        this.email = email;
    }
    
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using PayPal account " + email);
    }
}

class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    
    void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    
    void checkout(double total) {
        if (paymentStrategy != null) {
            paymentStrategy.pay(total);
        } else {
            System.out.println("No payment method selected");
        }
    }
}

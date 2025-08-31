/*
TASK: Learn and practice runtime polymorphism in Java

LEARNING OBJECTIVES:
- Understand what runtime polymorphism is
- Learn about method overriding and dynamic dispatch
- Practice polymorphic method calls
- Understand the difference between compile-time and runtime binding
- Learn about polymorphic collections

EXERCISES TO COMPLETE:
1. Create polymorphic method calls
2. Practice method overriding scenarios
3. Work with polymorphic collections
4. Understand dynamic method dispatch
5. Handle polymorphic edge cases

HINT: Runtime polymorphism allows the same method call to behave differently based on the actual object type!
*/

public class RuntimePolymorphism {
    public static void main(String[] args) {
        // Basic runtime polymorphism examples
        System.out.println("=== Basic Runtime Polymorphism Examples ===");
        
        // Create objects of different types
        Animal animal = new Animal("Generic Animal");
        Dog dog = new Dog("Buddy", "Golden Retriever");
        Cat cat = new Cat("Whiskers", "Persian");
        
        // Polymorphic method calls
        System.out.println("Animal sound:");
        animal.makeSound();
        
        System.out.println("Dog sound:");
        dog.makeSound();
        
        System.out.println("Cat sound:");
        cat.makeSound();
        
        // Polymorphic reference
        Animal polymorphicAnimal = new Dog("Rex", "German Shepherd");
        System.out.println("Polymorphic animal sound:");
        polymorphicAnimal.makeSound(); // Calls Dog's makeSound() at runtime
        
        // TODO: YOUR TURN! Add your own runtime polymorphism practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Basic polymorphic method calls
        // System.out.println("=== Basic Polymorphic Method Calls ===");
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
        // // Polymorphic references
        // Shape shape1 = new Circle(5.0);
        // Shape shape2 = new Rectangle(4.0, 6.0);
        // 
        // shape1.draw(); // Calls Circle's draw()
        // System.out.println("Area: " + shape1.getArea());
        // 
        // shape2.draw(); // Calls Rectangle's draw()
        // System.out.println("Area: " + shape2.getArea());
        
        // Task 2: Polymorphic collections
        // System.out.println("\n=== Polymorphic Collections ===");
        // 
        // java.util.List<Shape> shapes = new java.util.ArrayList<>();
        // shapes.add(new Circle(3.0));
        // shapes.add(new Rectangle(2.0, 4.0));
        // shapes.add(new Circle(7.0));
        // shapes.add(new Rectangle(5.0, 5.0));
        // 
        // System.out.println("Drawing all shapes:");
        // for (Shape shape : shapes) {
        //     shape.draw();
        //     System.out.println("Area: " + shape.getArea());
        //     System.out.println("---");
        // }
        // 
        // // Calculate total area
        // double totalArea = 0;
        // for (Shape shape : shapes) {
        //     totalArea += shape.getArea();
        // }
        // System.out.println("Total area: " + totalArea);
        
        // Task 3: Method overriding with different scenarios
        // System.out.println("\n=== Method Overriding Scenarios ===");
        // 
        // class Vehicle {
        //     String brand;
        //     
        //     Vehicle(String brand) {
        //         this.brand = brand;
        //     }
        //     
        //     void start() {
        //         System.out.println(brand + " vehicle is starting");
        //     }
        //     
        //     void stop() {
        //         System.out.println(brand + " vehicle is stopping");
        //     }
        //     
        //     void accelerate() {
        //         System.out.println(brand + " vehicle is accelerating");
        //     }
        // }
        // 
        // class Car extends Vehicle {
        //     String model;
        //     
        //     Car(String brand, String model) {
        //         super(brand);
        //         this.model = model;
        //     }
        //     
        //     @Override
        //     void start() {
        //         System.out.println(brand + " " + model + " car is starting with key");
        //     }
        //     
        //     @Override
        //     void accelerate() {
        //         System.out.println(brand + " " + model + " car is accelerating on road");
        //     }
        // }
        // 
        // class Motorcycle extends Vehicle {
        //     int engineCC;
        //     
        //     Motorcycle(String brand, int engineCC) {
        //         super(brand);
        //         this.engineCC = engineCC;
        //     }
        //     
        //     @Override
        //     void start() {
        //         System.out.println(brand + " motorcycle (" + engineCC + "cc) is starting with kick");
        //     }
        //     
        //     @Override
        //     void accelerate() {
        //         System.out.println(brand + " motorcycle is accelerating with high speed");
        //     }
        // }
        // 
        // Vehicle[] vehicles = {
        //     new Car("Toyota", "Camry"),
        //     new Motorcycle("Honda", 150),
        //     new Car("BMW", "X5"),
        //     new Motorcycle("Yamaha", 250)
        // };
        // 
        // for (Vehicle vehicle : vehicles) {
        //     vehicle.start();
        //     vehicle.accelerate();
        //     vehicle.stop();
        //     System.out.println("---");
        // }
        
        // Task 4: Polymorphism with constructors and methods
        // System.out.println("\n=== Polymorphism with Constructors and Methods ===");
        // 
        // class Employee {
        //     String name;
        //     double salary;
        //     
        //     Employee(String name, double salary) {
        //         this.name = name;
        //         this.salary = salary;
        //     }
        //     
        //     void work() {
        //         System.out.println(name + " is working");
        //     }
        //     
        //     void getPaid() {
        //         System.out.println(name + " gets paid $" + salary);
        //     }
        //     
        //     void displayInfo() {
        //         System.out.println("Employee: " + name + ", Salary: $" + salary);
        //     }
        // }
        // 
        // class Manager extends Employee {
        //     String department;
        //     
        //     Manager(String name, double salary, String department) {
        //         super(name, salary);
        //         this.department = department;
        //     }
        //     
        //     @Override
        //     void work() {
        //         System.out.println(name + " is managing " + department + " department");
        //     }
        //     
        //     @Override
        //     void displayInfo() {
        //         super.displayInfo();
        //         System.out.println("Department: " + department);
        //     }
        // }
        // 
        // class Developer extends Employee {
        //     String programmingLanguage;
        //     
        //     Developer(String name, double salary, String programmingLanguage) {
        //         super(name, salary);
        //         this.programmingLanguage = programmingLanguage;
        //     }
        //     
        //     @Override
        //     void work() {
        //         System.out.println(name + " is coding in " + programmingLanguage);
        //     }
        //     
        //     @Override
        //     void displayInfo() {
        //         super.displayInfo();
        //         System.out.println("Language: " + programmingLanguage);
        //     }
        // }
        // 
        // Employee[] employees = {
        //     new Manager("Alice", 80000, "Engineering"),
        //     new Developer("Bob", 70000, "Java"),
        //     new Developer("Charlie", 75000, "Python"),
        //     new Manager("Diana", 85000, "Marketing")
        // };
        // 
        // for (Employee emp : employees) {
        //     emp.displayInfo();
        //     emp.work();
        //     emp.getPaid();
        //     System.out.println("---");
        // }
        
        // Task 5: Polymorphism with abstract classes
        // System.out.println("\n=== Polymorphism with Abstract Classes ===");
        // 
        // abstract class BankAccount {
        //     String accountNumber;
        //     double balance;
        //     
        //     BankAccount(String accountNumber, double balance) {
        //         this.accountNumber = accountNumber;
        //         this.balance = balance;
        //     }
        //     
        //     abstract void deposit(double amount);
        //     abstract void withdraw(double amount);
        //     abstract double getInterestRate();
        //     
        //     void displayBalance() {
        //         System.out.println("Account: " + accountNumber + ", Balance: $" + balance);
        //     }
        // }
        // 
        // class SavingsAccount extends BankAccount {
        //     double interestRate;
        //     
        //     SavingsAccount(String accountNumber, double balance, double interestRate) {
        //         super(accountNumber, balance);
        //         this.interestRate = interestRate;
        //     }
        //     
        //     @Override
        //     void deposit(double amount) {
        //         balance += amount;
        //         System.out.println("Deposited $" + amount + " to savings account");
        //     }
        //     
        //     @Override
        //     void withdraw(double amount) {
        //         if (balance >= amount) {
        //             balance -= amount;
        //             System.out.println("Withdrew $" + amount + " from savings account");
        //         } else {
        //             System.out.println("Insufficient funds in savings account");
        //         }
        //     }
        //     
        //     @Override
        //     double getInterestRate() {
        //         return interestRate;
        //     }
        // }
        // 
        // class CheckingAccount extends BankAccount {
        //     double overdraftLimit;
        //     
        //     CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        //         super(accountNumber, balance);
        //         this.overdraftLimit = overdraftLimit;
        //     }
        //     
        //     @Override
        //     void deposit(double amount) {
        //         balance += amount;
        //         System.out.println("Deposited $" + amount + " to checking account");
        //     }
        //     
        //     @Override
        //     void withdraw(double amount) {
        //         if (balance + overdraftLimit >= amount) {
        //             balance -= amount;
        //             System.out.println("Withdrew $" + amount + " from checking account");
        //         } else {
        //             System.out.println("Exceeds overdraft limit in checking account");
        //         }
        //     }
        //     
        //     @Override
        //     double getInterestRate() {
        //         return 0.0; // No interest on checking accounts
        //     }
        // }
        // 
        // BankAccount[] accounts = {
        //     new SavingsAccount("SA001", 5000, 0.05),
        //     new CheckingAccount("CA001", 2000, 1000),
        //     new SavingsAccount("SA002", 10000, 0.06),
        //     new CheckingAccount("CA002", 1500, 500)
        // };
        // 
        // for (BankAccount account : accounts) {
        //     account.displayBalance();
        //     account.deposit(1000);
        //     account.withdraw(500);
        //     System.out.println("Interest rate: " + (account.getInterestRate() * 100) + "%");
        //     account.displayBalance();
        //     System.out.println("---");
        // }
        
        // Task 6: Polymorphism with interfaces
        // System.out.println("\n=== Polymorphism with Interfaces ===");
        // 
        // interface Playable {
        //     void play();
        //     void pause();
        //     void stop();
        // }
        // 
        // interface Recordable {
        //     void record();
        //     void delete();
        // }
        // 
        // class MusicPlayer implements Playable {
        //     String currentSong;
        //     
        //     MusicPlayer(String currentSong) {
        //         this.currentSong = currentSong;
        //     }
        //     
        //     @Override
        //     public void play() {
        //         System.out.println("Playing music: " + currentSong);
        //     }
        //     
        //     @Override
        //     public void pause() {
        //         System.out.println("Music paused: " + currentSong);
        //     }
        //     
        //     @Override
        //     public void stop() {
        //         System.out.println("Music stopped: " + currentSong);
        //     }
        // }
        // 
        // class VideoPlayer implements Playable, Recordable {
        //     String currentVideo;
        //     
        //     VideoPlayer(String currentVideo) {
        //         this.currentVideo = currentVideo;
        //     }
        //     
        //     @Override
        //     public void play() {
        //         System.out.println("Playing video: " + currentVideo);
        //     }
        //     
        //     @Override
        //     public void pause() {
        //         System.out.println("Video paused: " + currentVideo);
        //     }
        //     
        //     @Override
        //     public void stop() {
        //         System.out.println("Video stopped: " + currentVideo);
        //     }
        //     
        //     @Override
        //     public void record() {
        //         System.out.println("Recording video: " + currentVideo);
        //     }
        //     
        //     @Override
        //     public void delete() {
        //         System.out.println("Deleting video: " + currentVideo);
        //     }
        // }
        // 
        // Playable[] players = {
        //     new MusicPlayer("Bohemian Rhapsody"),
        //     new VideoPlayer("Tutorial Video"),
        //     new MusicPlayer("Stairway to Heaven"),
        //     new VideoPlayer("Movie Clip")
        // };
        // 
        // for (Playable player : players) {
        //     player.play();
        //     player.pause();
        //     player.stop();
        //     
        //     // Check if it's recordable
        //     if (player instanceof Recordable) {
        //         Recordable recordable = (Recordable) player;
        //         recordable.record();
        //         recordable.delete();
        //     }
        //     System.out.println("---");
        // }
        
        // Task 7: Polymorphism with method overloading and overriding
        // System.out.println("\n=== Polymorphism with Overloading and Overriding ===");
        // 
        // class Calculator {
        //     // Method overloading (compile-time polymorphism)
        //     int add(int a, int b) {
        //         System.out.println("Adding two integers: " + a + " + " + b);
        //         return a + b;
        //     }
        //     
        //     double add(double a, double b) {
        //         System.out.println("Adding two doubles: " + a + " + " + b);
        //         return a + b;
        //     }
        //     
        //     int add(int a, int b, int c) {
        //         System.out.println("Adding three integers: " + a + " + " + b + " + " + c);
        //         return a + b + c;
        //     }
        //     
        //     // Method that can be overridden (runtime polymorphism)
        //     void calculate() {
        //         System.out.println("Basic calculation");
        //     }
        // }
        // 
        // class ScientificCalculator extends Calculator {
        //     @Override
        //     void calculate() {
        //         System.out.println("Scientific calculation");
        //     }
        //     
        //     // Additional method
        //     double power(double base, double exponent) {
        //         return Math.pow(base, exponent);
        //     }
        // }
        // 
        // Calculator calc = new Calculator();
        // ScientificCalculator sciCalc = new ScientificCalculator();
        // 
        // // Compile-time polymorphism (overloading)
        // System.out.println("Result: " + calc.add(5, 3));
        // System.out.println("Result: " + calc.add(5.5, 3.2));
        // System.out.println("Result: " + calc.add(5, 3, 2));
        // 
        // // Runtime polymorphism (overriding)
        // calc.calculate();
        // sciCalc.calculate();
        // 
        // // Polymorphic reference
        // Calculator polyCalc = new ScientificCalculator();
        // polyCalc.calculate(); // Calls ScientificCalculator's calculate()
        
        // Task 8: Create absurd polymorphic scenarios
        // System.out.println("\n=== Absurd Polymorphic Scenarios ===");
        // 
        // // Polymorphism with chained method calls
        // class ChainBase {
        //     ChainBase method1() {
        //         System.out.println("Base method1");
        //         return this;
        //     }
        //     
        //     ChainBase method2() {
        //         System.out.println("Base method2");
        //         return this;
        //     }
        // }
        // 
        // class ChainDerived extends ChainBase {
        //     @Override
        //     ChainDerived method1() {
        //         System.out.println("Derived method1");
        //         return this;
        //     }
        //     
        //     @Override
        //     ChainDerived method2() {
        //         System.out.println("Derived method2");
        //         return this;
        //     }
        //     
        //     void method3() {
        //         System.out.println("Derived method3");
        //     }
        // }
        // 
        // ChainBase chain = new ChainDerived();
        // // chain.method1().method2().method3(); // Won't compile - method3() not in base class
        // 
        // // Cast to access derived methods
        // ((ChainDerived) chain).method1().method2().method3();
        
        // Task 9: Advanced polymorphic patterns
        // System.out.println("\n=== Advanced Polymorphic Patterns ===");
        // 
        // // Strategy pattern with polymorphism
        // interface PaymentStrategy {
        //     void pay(double amount);
        // }
        // 
        // class CreditCardPayment implements PaymentStrategy {
        //     String cardNumber;
        //     
        //     CreditCardPayment(String cardNumber) {
        //         this.cardNumber = cardNumber;
        //     }
        //     
        //     @Override
        //     public void pay(double amount) {
        //         System.out.println("Paid $" + amount + " using credit card ending in " + 
        //                           cardNumber.substring(cardNumber.length() - 4));
        //     }
        // }
        // 
        // class PayPalPayment implements PaymentStrategy {
        //     String email;
        //     
        //     PayPalPayment(String email) {
        //         this.email = email;
        //     }
        //     
        //     @Override
        //     public void pay(double amount) {
        //         System.out.println("Paid $" + amount + " using PayPal account " + email);
        //     }
        // }
        // 
        // class ShoppingCart {
        //     private PaymentStrategy paymentStrategy;
        //     
        //     void setPaymentStrategy(PaymentStrategy strategy) {
        //         this.paymentStrategy = strategy;
        //     }
        //     
        //     void checkout(double total) {
        //         if (paymentStrategy != null) {
        //             paymentStrategy.pay(total);
        //         } else {
        //             System.out.println("No payment method selected");
        //         }
        //     }
        // }
        // 
        // ShoppingCart cart = new ShoppingCart();
        // cart.setPaymentStrategy(new CreditCardPayment("1234567890123456"));
        // cart.checkout(99.99);
        // 
        // cart.setPaymentStrategy(new PayPalPayment("user@example.com"));
        // cart.checkout(149.99);
        
        // Task 10: Polymorphism with generics
        // System.out.println("\n=== Polymorphism with Generics ===");
        // 
        // class Box<T> {
        //     private T content;
        //     
        //     Box(T content) {
        //         this.content = content;
        //     }
        //     
        //     T getContent() {
        //         return content;
        //     }
        //     
        //     void setContent(T content) {
        //         this.content = content;
        //     }
        //     
        //     void display() {
        //         System.out.println("Box contains: " + content);
        //     }
        // }
        // 
        // class NumberBox<T extends Number> extends Box<T> {
        //     NumberBox(T content) {
        //         super(content);
        //     }
        //     
        //     double getDoubleValue() {
        //         return getContent().doubleValue();
        //     }
        //     
        //     @Override
        //     void display() {
        //         System.out.println("NumberBox contains: " + getContent() + " (value: " + getDoubleValue() + ")");
        //     }
        // }
        // 
        // Box<String> stringBox = new Box<>("Hello");
        // Box<Integer> intBox = new NumberBox<>(42);
        // Box<Double> doubleBox = new NumberBox<>(3.14);
        // 
        // stringBox.display();
        // intBox.display();
        // doubleBox.display();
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

/*
TASK: Learn and practice basic inheritance in Java

LEARNING OBJECTIVES:
- Understand the 'extends' keyword
- Learn about superclass and subclass relationships
- Practice method overriding with @Override annotation
- Understand constructor inheritance
- Learn about the 'super' keyword

EXERCISES TO COMPLETE:
1. Create the Animal and Dog classes as shown in the commented solution
2. Add more subclasses (Cat, Bird, etc.)
3. Override methods in different ways
4. Use the 'super' keyword to call parent methods
5. Add constructors with parameters
6. Create a method that demonstrates polymorphism

HINT: Inheritance allows classes to inherit properties and methods from other classes!
*/

public class BasicInheritance {
    public static void main(String[] args) {
        System.out.println("=== Basic Inheritance Example ===");
        
        // TODO: YOUR TURN! Implement the classes below
        
        // Task 1: Create the Animal class (uncomment and implement)
        /*
        class Animal {
            String name = "Animal";
            int age = 0;
            
            void speak() { 
                System.out.println("Animal speaks"); 
            }
            
            void eat() {
                System.out.println("Animal eats");
            }
            
            // Constructor
            Animal(String name) {
                this.name = name;
            }
        }
        */
        
        // Task 2: Create the Dog subclass (uncomment and implement)
        /*
        class Dog extends Animal {
            String breed = "Unknown";
            
            Dog() { 
                super("Dog"); // Call parent constructor
            }
            
            Dog(String name, String breed) {
                super(name);
                this.breed = breed;
            }
            
            @Override
            void speak() { 
                System.out.println("Dog barks"); 
            }
            
            void wagTail() {
                System.out.println("Dog wags tail");
            }
        }
        */
        
        // Task 3: Create additional subclasses (uncomment and implement)
        /*
        class Cat extends Animal {
            Cat() {
                super("Cat");
            }
            
            @Override
            void speak() {
                System.out.println("Cat meows");
            }
            
            void purr() {
                System.out.println("Cat purrs");
            }
        }
        
        class Bird extends Animal {
            boolean canFly = true;
            
            Bird(String name, boolean canFly) {
                super(name);
                this.canFly = canFly;
            }
            
            @Override
            void speak() {
                System.out.println("Bird chirps");
            }
            
            void fly() {
                if (canFly) {
                    System.out.println("Bird flies");
                } else {
                    System.out.println("Bird cannot fly");
                }
            }
        }
        */
        
        // Task 4: Test your inheritance implementation (uncomment when ready)
        /*
        Dog dog = new Dog();
        Cat cat = new Cat();
        Bird bird = new Bird("Sparrow", true);
        
        System.out.println("Dog name: " + dog.name);
        dog.speak();
        dog.eat(); // Inherited method
        dog.wagTail();
        
        System.out.println("\nCat name: " + cat.name);
        cat.speak();
        cat.purr();
        
        System.out.println("\nBird name: " + bird.name);
        bird.speak();
        bird.fly();
        */
        
        // Task 5: Demonstrate polymorphism (uncomment when ready)
        /*
        Animal[] animals = {new Dog(), new Cat(), new Bird("Eagle", true)};
        
        System.out.println("\n=== Polymorphism Example ===");
        for (Animal animal : animals) {
            System.out.print(animal.name + ": ");
            animal.speak(); // Each calls its own version
        }
        */
        
        // Task 6: Use super keyword (uncomment when ready)
        /*
        class SmartDog extends Dog {
            @Override
            void speak() {
                super.speak(); // Call parent's speak method
                System.out.println("And also says 'Hello'");
            }
        }
        
        SmartDog smartDog = new SmartDog();
        smartDog.speak();
        */
    }
}
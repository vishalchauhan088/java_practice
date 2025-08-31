/*
TASK: Learn and practice default constructors in Java

LEARNING OBJECTIVES:
- Understand what a constructor is and its purpose
- Learn about default constructors vs parameterized constructors
- Practice creating and using constructors
- Understand constructor initialization

EXERCISES TO COMPLETE:
1. Create different types of constructors
2. Practice constructor overloading
3. Understand constructor chaining
4. Test constructor initialization
5. Create classes with multiple constructors

HINT: Constructors initialize objects when they are created!
*/

public class ConstructorDefault {
    // Instance variables
    int x;
    String name;
    boolean isActive;
    
    // Default constructor (no parameters)
    public ConstructorDefault() {
        x = 100;
        name = "Default";
        isActive = true;
        System.out.println("Default constructor called!");
    }

    public static void main(String[] args) {
        System.out.println("=== Default Constructor Example ===");
        ConstructorDefault obj = new ConstructorDefault();
        System.out.println("x: " + obj.x);
        System.out.println("name: " + obj.name);
        System.out.println("isActive: " + obj.isActive);
        
        // TODO: YOUR TURN! Add your own constructor practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Create a parameterized constructor (uncomment and add to class)
        // public ConstructorDefault(int x, String name) {
        //     this.x = x;
        //     this.name = name;
        //     this.isActive = true;
        //     System.out.println("Parameterized constructor called!");
        // }
        
        // Task 2: Create a constructor that takes all parameters
        // public ConstructorDefault(int x, String name, boolean isActive) {
        //     this.x = x;
        //     this.name = name;
        //     this.isActive = isActive;
        //     System.out.println("Full parameterized constructor called!");
        // }
        
        // Task 3: Create a copy constructor
        // public ConstructorDefault(ConstructorDefault other) {
        //     this.x = other.x;
        //     this.name = other.name;
        //     this.isActive = other.isActive;
        //     System.out.println("Copy constructor called!");
        // }
        
        // Task 4: Test your constructors (uncomment when ready)
        // System.out.println("=== Testing Different Constructors ===");
        // ConstructorDefault obj1 = new ConstructorDefault(50, "Custom");
        // System.out.println("obj1 - x: " + obj1.x + ", name: " + obj1.name);
        // 
        // ConstructorDefault obj2 = new ConstructorDefault(200, "Full", false);
        // System.out.println("obj2 - x: " + obj2.x + ", name: " + obj2.name + ", isActive: " + obj2.isActive);
        // 
        // ConstructorDefault obj3 = new ConstructorDefault(obj2); // Copy constructor
        // System.out.println("obj3 (copy) - x: " + obj3.x + ", name: " + obj3.name);
        
        // Task 5: Create a class with constructor overloading
        // System.out.println("\n=== Constructor Overloading Example ===");
        // class Student {
        //     String name;
        //     int age;
        //     String major;
        //     
        //     // Default constructor
        //     Student() {
        //         this.name = "Unknown";
        //         this.age = 18;
        //         this.major = "Undecided";
        //     }
        //     
        //     // Constructor with name only
        //     Student(String name) {
        //         this.name = name;
        //         this.age = 18;
        //         this.major = "Undecided";
        //     }
        //     
        //     // Constructor with name and age
        //     Student(String name, int age) {
        //         this.name = name;
        //         this.age = age;
        //         this.major = "Undecided";
        //     }
        //     
        //     // Full constructor
        //     Student(String name, int age, String major) {
        //         this.name = name;
        //         this.age = age;
        //         this.major = major;
        //     }
        //     
        //     void display() {
        //         System.out.println("Name: " + name + ", Age: " + age + ", Major: " + major);
        //     }
        // }
        // 
        // Student s1 = new Student();
        // Student s2 = new Student("Alice");
        // Student s3 = new Student("Bob", 20);
        // Student s4 = new Student("Charlie", 22, "Computer Science");
        // 
        // s1.display();
        // s2.display();
        // s3.display();
        // s4.display();
        
        // Task 6: Test constructor chaining
        // System.out.println("\n=== Constructor Chaining ===");
        // class Rectangle {
        //     int width, height;
        //     
        //     Rectangle() {
        //         this(1, 1); // Call parameterized constructor
        //     }
        //     
        //     Rectangle(int size) {
        //         this(size, size); // Call parameterized constructor
        //     }
        //     
        //     Rectangle(int width, int height) {
        //         this.width = width;
        //         this.height = height;
        //         System.out.println("Rectangle created: " + width + "x" + height);
        //     }
        // }
        // 
        // Rectangle r1 = new Rectangle();
        // Rectangle r2 = new Rectangle(5);
        // Rectangle r3 = new Rectangle(3, 4);
    }
}
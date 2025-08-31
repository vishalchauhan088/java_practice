/*
TASK: Learn and practice basic class definitions in Java

LEARNING OBJECTIVES:
- Understand class structure and syntax
- Learn about fields (instance variables)
- Practice creating methods within classes
- Understand object instantiation
- Learn about access modifiers

EXERCISES TO COMPLETE:
1. Add your own fields to the class
2. Create additional methods
3. Try different access modifiers (public, private)
4. Create multiple objects of the same class
5. Add a constructor to initialize fields

HINT: Classes are blueprints for creating objects with properties and behaviors!
*/

public class ClassDefinitionBasic {
    // Instance variables (fields)
    int x = 10;
    String name = "Java";
    
    // Instance method
    public void printInfo() {
        System.out.println("x: " + x + ", name: " + name);
    }
    
    // Method to update values
    public void updateValues(int newX, String newName) {
        x = newX;
        name = newName;
    }

    public static void main(String[] args) {
        System.out.println("=== Basic Class Example ===");
        ClassDefinitionBasic obj = new ClassDefinitionBasic();
        obj.printInfo();
        
        // TODO: YOUR TURN! Enhance the class below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Add your own fields to the class (uncomment and modify)
        // Add these fields to the class:
        // private double price = 99.99;
        // public boolean isAvailable = true;
        // String description = "A programming language";
        
        // Task 2: Create additional methods (uncomment and add to class)
        // public void displayPrice() {
        //     System.out.println("Price: $" + price);
        // }
        
        // public boolean checkAvailability() {
        //     return isAvailable;
        // }
        
        // public void setDescription(String desc) {
        //     description = desc;
        // }
        
        // Task 3: Create multiple objects
        // ClassDefinitionBasic obj1 = new ClassDefinitionBasic();
        // ClassDefinitionBasic obj2 = new ClassDefinitionBasic();
        // obj1.updateValues(20, "Python");
        // obj2.updateValues(30, "JavaScript");
        // obj1.printInfo();
        // obj2.printInfo();
        
        // Task 4: Add a constructor (uncomment and add to class)
        // public ClassDefinitionBasic(int x, String name) {
        //     this.x = x;
        //     this.name = name;
        // }
        
        // Task 5: Create a method that returns information
        // public String getInfo() {
        //     return "Object with x=" + x + " and name=" + name;
        // }
        
        // Task 6: Create a static method
        // public static void classInfo() {
        //     System.out.println("This is the ClassDefinitionBasic class");
        // }
        
        // Call your new methods here:
        // obj.displayPrice();
        // System.out.println("Available: " + obj.checkAvailability());
        // obj.setDescription("Updated description");
        // System.out.println(obj.getInfo());
        // ClassDefinitionBasic.classInfo();
    }
}
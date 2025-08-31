/*
TASK: Learn and practice method definitions in Java

LEARNING OBJECTIVES:
- Understand method syntax and structure
- Learn about access modifiers (public, private)
- Practice static vs instance methods
- Understand method parameters and return types

EXERCISES TO COMPLETE:
1. Create your own method that prints a custom message
2. Add a method with parameters
3. Create a method that returns a value
4. Try different access modifiers
5. Create both static and instance methods

HINT: Methods are reusable blocks of code that perform specific tasks!
*/

public class MethodDefinition {
    // Example method - no parameters, no return value
    public static void sayHello() {
        System.out.println("Hello, Java!");
    }
    
    // Example method with parameters
    public static void greetPerson(String name) {
        System.out.println("Hello, " + name + "!");
    }
    
    // Example method that returns a value
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println("=== Method Examples ===");
        sayHello();
        greetPerson("Alice");
        int result = addNumbers(5, 3);
        System.out.println("5 + 3 = " + result);
        
        // TODO: YOUR TURN! Add your own methods below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Create a method that prints your favorite programming language
        // public static void printFavoriteLanguage() {
        //     System.out.println("My favorite language is Java!");
        // }
        
        // Task 2: Create a method that takes a number and prints its square
        // public static void printSquare(int number) {
        //     System.out.println("Square of " + number + " is " + (number * number));
        // }
        
        // Task 3: Create a method that returns the maximum of two numbers
        // public static int findMax(int a, int b) {
        //     return (a > b) ? a : b;
        // }
        
        // Task 4: Create a method that checks if a number is positive
        // public static boolean isPositive(int number) {
        //     return number > 0;
        // }
        
        // Task 5: Create a method that prints a multiplication table
        // public static void printMultiplicationTable(int number) {
        //     for (int i = 1; i <= 10; i++) {
        //         System.out.println(number + " x " + i + " = " + (number * i));
        //     }
        // }
        
        // Call your methods here:
        // printFavoriteLanguage();
        // printSquare(7);
        // System.out.println("Max of 10 and 15: " + findMax(10, 15));
        // System.out.println("Is 5 positive? " + isPositive(5));
        // printMultiplicationTable(5);
    }
}
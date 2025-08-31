/*
TASK: Learn and practice method overloading in Java

LEARNING OBJECTIVES:
- Understand method overloading vs method overriding
- Learn about different ways to overload methods
- Practice with different parameter types and counts
- Understand automatic type conversion in overloading
- Learn about constructor overloading

EXERCISES TO COMPLETE:
1. Create different overloaded methods
2. Practice with different parameter combinations
3. Understand type conversion and method selection
4. Create overloaded constructors
5. Test method resolution rules

HINT: Method overloading allows multiple methods with the same name but different parameters!
*/

public class MethodOverloading {
    // Basic method overloading examples
    public static void print(int x) {
        System.out.println("int: " + x);
    }
    
    public static void print(double x) {
        System.out.println("double: " + x);
    }
    
    public static void print(String x) {
        System.out.println("String: " + x);
    }

    public static void main(String[] args) {
        System.out.println("=== Basic Method Overloading ===");
        print(10);
        print(3.14);
        print("Java");
        
        // TODO: YOUR TURN! Add your own method overloading practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Create overloaded add methods
        // public static int add(int a, int b) {
        //     return a + b;
        // }
        // 
        // public static double add(double a, double b) {
        //     return a + b;
        // }
        // 
        // public static int add(int a, int b, int c) {
        //     return a + b + c;
        // }
        // 
        // System.out.println("add(5, 3): " + add(5, 3));
        // System.out.println("add(5.5, 3.2): " + add(5.5, 3.2));
        // System.out.println("add(1, 2, 3): " + add(1, 2, 3));
        
        // Task 2: Create overloaded max methods
        // public static int max(int a, int b) {
        //     return (a > b) ? a : b;
        // }
        // 
        // public static double max(double a, double b) {
        //     return (a > b) ? a : b;
        // }
        // 
        // public static int max(int a, int b, int c) {
        //     return max(max(a, b), c);
        // }
        // 
        // System.out.println("max(10, 20): " + max(10, 20));
        // System.out.println("max(10.5, 20.3): " + max(10.5, 20.3));
        // System.out.println("max(10, 20, 30): " + max(10, 20, 30));
        
        // Task 3: Create overloaded area calculation methods
        // public static double area(double radius) {
        //     return Math.PI * radius * radius; // Circle
        // }
        // 
        // public static double area(double length, double width) {
        //     return length * width; // Rectangle
        // }
        // 
        // public static double area(double base, double height, String shape) {
        //     if (shape.equalsIgnoreCase("triangle")) {
        //         return 0.5 * base * height;
        //     }
        //     return 0;
        // }
        // 
        // System.out.println("Circle area (radius 5): " + area(5));
        // System.out.println("Rectangle area (3x4): " + area(3, 4));
        // System.out.println("Triangle area (base 6, height 8): " + area(6, 8, "triangle"));
        
        // Task 4: Test automatic type conversion
        // System.out.println("\n=== Type Conversion Test ===");
        // print(5);      // int
        // print(5.0);    // double
        // print(5L);     // long -> int
        // print('A');    // char -> int
        // print(5.5f);   // float -> double
        
        // Task 5: Create overloaded constructor example
        // System.out.println("\n=== Constructor Overloading ===");
        // class Rectangle {
        //     int width, height;
        //     
        //     Rectangle() {
        //         this.width = 1;
        //         this.height = 1;
        //     }
        //     
        //     Rectangle(int size) {
        //         this.width = size;
        //         this.height = size;
        //     }
        //     
        //     Rectangle(int width, int height) {
        //         this.width = width;
        //         this.height = height;
        //     }
        //     
        //     void display() {
        //         System.out.println("Rectangle: " + width + "x" + height);
        //     }
        // }
        // 
        // Rectangle r1 = new Rectangle();
        // Rectangle r2 = new Rectangle(5);
        // Rectangle r3 = new Rectangle(3, 4);
        // 
        // r1.display();
        // r2.display();
        // r3.display();
        
        // Task 6: Create overloaded string manipulation methods
        // public static String repeat(String str, int times) {
        //     StringBuilder result = new StringBuilder();
        //     for (int i = 0; i < times; i++) {
        //         result.append(str);
        //     }
        //     return result.toString();
        // }
        // 
        // public static String repeat(char ch, int times) {
        //     StringBuilder result = new StringBuilder();
        //     for (int i = 0; i < times; i++) {
        //         result.append(ch);
        //     }
        //     return result.toString();
        // }
        // 
        // System.out.println("repeat(\"Java\", 3): " + repeat("Java", 3));
        // System.out.println("repeat('*', 5): " + repeat('*', 5));
        
        // Task 7: Create overloaded array methods
        // public static void printArray(int[] arr) {
        //     System.out.print("int array: ");
        //     for (int num : arr) {
        //         System.out.print(num + " ");
        //     }
        //     System.out.println();
        // }
        // 
        // public static void printArray(String[] arr) {
        //     System.out.print("String array: ");
        //     for (String str : arr) {
        //         System.out.print(str + " ");
        //     }
        //     System.out.println();
        // }
        // 
        // int[] numbers = {1, 2, 3, 4, 5};
        // String[] words = {"Hello", "World", "Java"};
        // 
        // printArray(numbers);
        // printArray(words);
        
        // Task 8: Test ambiguous method calls
        // System.out.println("\n=== Ambiguous Method Calls ===");
        // // Uncomment the line below to see compilation error
        // // print(5); // This could call print(int) or print(double)
        // 
        // // To resolve ambiguity, use explicit casting:
        // print((int) 5);
        // print((double) 5);
    }
}
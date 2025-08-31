/*
TASK: Learn and practice basic arithmetic operators in Java

LEARNING OBJECTIVES:
- Understand +, -, *, /, % operators
- Practice with different data types
- Learn about integer division vs floating-point division

EXERCISES TO COMPLETE:
1. Add your own calculations using the variables x and y
2. Try different data types (int, double, float)
3. Experiment with the modulo operator (%)
4. Add a calculation that demonstrates operator precedence

HINT: Remember that integer division truncates decimal parts!
*/

public class ArithmeticOperatorsBasic {
    public static void main(String[] args) {
        // Basic arithmetic operations
        int a = 10, b = 3;
        System.out.println("=== Basic Arithmetic Operations ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));  // Integer division
        System.out.println("a % b = " + (a % b));  // Modulo (remainder)
        
        // TODO: YOUR TURN! Add your own calculations below
        System.out.println("\n=== Your Practice Section ===");
        int x = 15, y = 4;
        
        // Task 1: Add your own arithmetic operations here
        // System.out.println("x + y = " + (x + y));
        // System.out.println("x - y = " + (x - y));
        // System.out.println("x * y = " + (x * y));
        // System.out.println("x / y = " + (x / y));
        // System.out.println("x % y = " + (x % y));
        
        // Task 2: Try with different data types
        double d1 = 10.5, d2 = 3.2;
        // System.out.println("d1 / d2 = " + (d1 / d2));  // Floating-point division
        
        // Task 3: Experiment with operator precedence
        // System.out.println("2 + 3 * 4 = " + (2 + 3 * 4));
        // System.out.println("(2 + 3) * 4 = " + ((2 + 3) * 4));
        
        // Task 4: Try negative numbers
        int neg = -5;
        // System.out.println("neg % 3 = " + (neg % 3));
    }
}
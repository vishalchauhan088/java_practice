/*
Debugging: Find and fix the bug in the calculation.
*/

public class DebuggingOperatorTrap {
    public static void main(String[] args) {
        int a = 10, b = 0;
        // Fix: Check for division by zero
        if (b != 0) {
            System.out.println("a / b = " + (a / b));
        } else {
            System.out.println("Cannot divide by zero.");
        }
    }
}
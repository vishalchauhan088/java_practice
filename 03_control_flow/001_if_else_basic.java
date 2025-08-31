/*
TASK: Learn and practice basic if-else statements in Java

LEARNING OBJECTIVES:
- Understand conditional logic with if-else
- Practice with different comparison operators
- Learn about boolean expressions
- Understand code blocks and scope

EXERCISES TO COMPLETE:
1. Add your own if-else conditions using variables a and b
2. Try different comparison operators (==, !=, <, <=, >, >=)
3. Create a condition that checks for even/odd numbers
4. Add a condition that uses logical operators (&&, ||)

HINT: Remember that == compares values, = assigns values!
*/

public class IfElseBasic {
    public static void main(String[] args) {
        // Basic if-else example
        int x = 10;
        System.out.println("=== Basic If-Else Example ===");
        if (x > 5) {
            System.out.println("x is greater than 5");
        } else {
            System.out.println("x is not greater than 5");
        }
        
        // TODO: YOUR TURN! Add your own if-else conditions below
        System.out.println("\n=== Your Practice Section ===");
        int a = 15, b = 8;
        
        // Task 1: Add your own if-else conditions here
        // if (a > b) {
        //     System.out.println("a is greater than b");
        // } else {
        //     System.out.println("b is greater than or equal to a");
        // }
        
        // Task 2: Try different comparison operators
        // if (a == b) {
        //     System.out.println("a equals b");
        // } else if (a != b) {
        //     System.out.println("a is not equal to b");
        // }
        
        // Task 3: Check for even/odd numbers
        // if (a % 2 == 0) {
        //     System.out.println("a is even");
        // } else {
        //     System.out.println("a is odd");
        // }
        
        // Task 4: Use logical operators
        // if (a > 10 && b < 10) {
        //     System.out.println("a is greater than 10 AND b is less than 10");
        // }
        
        // Task 5: Create a grade checker
        int score = 85;
        // if (score >= 90) {
        //     System.out.println("Grade: A");
        // } else if (score >= 80) {
        //     System.out.println("Grade: B");
        // } else if (score >= 70) {
        //     System.out.println("Grade: C");
        // } else {
        //     System.out.println("Grade: F");
        // }
    }
}
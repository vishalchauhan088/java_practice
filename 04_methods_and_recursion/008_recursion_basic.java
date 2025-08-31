/*
TASK: Learn and practice basic recursion in Java

LEARNING OBJECTIVES:
- Understand the concept of recursion (function calling itself)
- Learn about base case and recursive case
- Practice implementing recursive functions
- Understand the call stack and recursion depth

EXERCISES TO COMPLETE:
1. Implement different recursive functions
2. Practice with factorial, fibonacci, and sum calculations
3. Understand base cases and termination conditions
4. Create recursive functions for counting and printing
5. Experiment with recursion depth and stack overflow

HINT: Every recursive function needs a base case to stop the recursion!
*/

public class RecursionBasic {
    // Basic factorial recursion
    public static int factorial(int n) {
        if (n <= 1) return 1;  // Base case
        return n * factorial(n - 1);  // Recursive case
    }

    public static void main(String[] args) {
        System.out.println("=== Basic Recursion Examples ===");
        System.out.println("Factorial 5: " + factorial(5));
        
        // TODO: YOUR TURN! Add your own recursive functions below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Implement recursive sum from 1 to n
        // public static int sum(int n) {
        //     if (n <= 1) return 1;  // Base case
        //     return n + sum(n - 1);  // Recursive case
        // }
        // System.out.println("Sum from 1 to 10: " + sum(10));
        
        // Task 2: Implement recursive fibonacci sequence
        // public static int fibonacci(int n) {
        //     if (n <= 1) return n;  // Base case
        //     return fibonacci(n - 1) + fibonacci(n - 2);  // Recursive case
        // }
        // System.out.println("Fibonacci(7): " + fibonacci(7));
        
        // Task 3: Implement recursive countdown
        // public static void countdown(int n) {
        //     if (n <= 0) {
        //         System.out.println("Blast off!");
        //         return;  // Base case
        //     }
        //     System.out.println(n);
        //     countdown(n - 1);  // Recursive case
        // }
        // System.out.println("=== Countdown ===");
        // countdown(5);
        
        // Task 4: Implement recursive power function
        // public static int power(int base, int exponent) {
        //     if (exponent == 0) return 1;  // Base case
        //     return base * power(base, exponent - 1);  // Recursive case
        // }
        // System.out.println("2^5 = " + power(2, 5));
        
        // Task 5: Implement recursive digit sum
        // public static int digitSum(int n) {
        //     if (n < 10) return n;  // Base case
        //     return (n % 10) + digitSum(n / 10);  // Recursive case
        // }
        // System.out.println("Digit sum of 12345: " + digitSum(12345));
        
        // Task 6: Implement recursive reverse string
        // public static String reverse(String str) {
        //     if (str.length() <= 1) return str;  // Base case
        //     return str.charAt(str.length() - 1) + reverse(str.substring(0, str.length() - 1));
        // }
        // System.out.println("Reverse of 'hello': " + reverse("hello"));
        
        // Task 7: Implement recursive greatest common divisor (GCD)
        // public static int gcd(int a, int b) {
        //     if (b == 0) return a;  // Base case
        //     return gcd(b, a % b);  // Recursive case
        // }
        // System.out.println("GCD of 48 and 18: " + gcd(48, 18));
        
        // Task 8: Implement recursive array sum
        // public static int arraySum(int[] arr, int index) {
        //     if (index <= 0) return arr[0];  // Base case
        //     return arr[index] + arraySum(arr, index - 1);  // Recursive case
        // }
        // int[] numbers = {1, 2, 3, 4, 5};
        // System.out.println("Array sum: " + arraySum(numbers, numbers.length - 1));
        
        // Call your functions here:
        // System.out.println("Sum from 1 to 10: " + sum(10));
        // System.out.println("Fibonacci(7): " + fibonacci(7));
        // countdown(5);
        // System.out.println("2^5 = " + power(2, 5));
        // System.out.println("Digit sum of 12345: " + digitSum(12345));
        // System.out.println("Reverse of 'hello': " + reverse("hello"));
        // System.out.println("GCD of 48 and 18: " + gcd(48, 18));
        // int[] numbers = {1, 2, 3, 4, 5};
        // System.out.println("Array sum: " + arraySum(numbers, numbers.length - 1));
    }
}
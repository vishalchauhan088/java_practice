/*
Debugging: Find and fix the bug in recursive sum.
Generalized concept: Always update the recursive argument and check base case.
*/

public class DebuggingRecursionTrap {
    public static int sum(int n) {
        if (n <= 0) return 0;
        return n + sum(n - 1); // Fix: decrement n
    }

    public static void main(String[] args) {
        System.out.println("Sum 5: " + sum(5));
    }
}
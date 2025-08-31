/*
Edge cases: recursion with negative input, stack overflow.
Generalized concept: Always define a base case to prevent infinite recursion.
*/

public class RecursionEdgeCases {
    public static int factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Negative input");
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        try {
            System.out.println(factorial(-5));
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
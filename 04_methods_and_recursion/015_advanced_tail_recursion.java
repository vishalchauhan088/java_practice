/*
Advanced: Implement tail-recursive factorial and explain why Java does not optimize tail recursion.
Generalized concept: Tail recursion can be optimized by some languages, but Java does not perform tail call optimization.
*/

public class AdvancedTailRecursion {
    public static int factorialTail(int n, int acc) {
        if (n <= 1) return acc;
        return factorialTail(n - 1, n * acc);
    }

    public static void main(String[] args) {
        System.out.println("Tail-recursive factorial 5: " + factorialTail(5, 1));
        System.out.println("Note: Java does not optimize tail recursion, so stack overflow is still possible for large n.");
    }
}
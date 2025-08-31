/*
Advanced: Implement memoized recursion for Fibonacci.
Generalized concept: Memoization avoids redundant recursive calls and improves performance.
*/

import java.util.HashMap;
import java.util.Map;

public class AdvancedRecursionMemoization {
    static Map<Integer, Integer> memo = new HashMap<>();

    public static int fib(int n) {
        if (n <= 1) return n;
        if (memo.containsKey(n)) return memo.get(n);
        int result = fib(n - 1) + fib(n - 2);
        memo.put(n, result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Memoized Fibonacci 30: " + fib(30));
    }
}
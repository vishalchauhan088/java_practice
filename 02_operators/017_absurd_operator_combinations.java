/*
Absurd: Combine multiple operators in one expression.
*/

public class AbsurdOperatorCombinations {
    public static void main(String[] args) {
        int a = 2, b = 3, c = 4;
        int result = a++ * --b + c-- / ++a;
        System.out.println("Result: " + result);
        System.out.println("a: " + a + ", b: " + b + ", c: " + c);
    }
}
/*
Absurd: Chained assignment and operator precedence confusion.
*/

public class AbsurdChainedAssignment {
    public static void main(String[] args) {
        int a, b, c;
        a = b = c = 5 + 2 * 3;
        System.out.println("a: " + a + ", b: " + b + ", c: " + c);
    }
}
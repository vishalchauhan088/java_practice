/*
Absurd: Deeply nested ternary operators for maximum confusion.
*/

public class AbsurdNestedTernaryTrap {
    public static void main(String[] args) {
        int a = 1, b = 2, c = 3;
        String result = a > b ? (b > c ? "b>c" : (a > c ? "a>c" : "c largest")) : (c > a ? "c>a" : "a>=c");
        System.out.println("Result: " + result);
    }
}
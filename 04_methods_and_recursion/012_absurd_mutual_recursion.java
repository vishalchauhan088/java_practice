/*
Absurd: Mutual recursion between two methods.
Generalized concept: Mutual recursion can be used for alternating logic, but must have a base case.
*/

public class AbsurdMutualRecursion {
    public static void a(int n) {
        if (n <= 0) return;
        System.out.println("a: " + n);
        b(n - 1);
    }
    public static void b(int n) {
        if (n <= 0) return;
        System.out.println("b: " + n);
        a(n - 1);
    }
    public static void main(String[] args) {
        a(3);
    }
}
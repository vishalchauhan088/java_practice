/*
Absurd: Unreachable code after return or break.
Generalized concept: Java compiler detects unreachable code, which is a common source of compile-time errors.
*/

public class AbsurdUnreachableCode {
    public static void main(String[] args) {
        if (true) {
            return;
            // System.out.println("Unreachable code"); // Uncommenting causes compile error
        }
    }
}
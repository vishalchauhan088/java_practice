/*
Show short-circuit behavior of logical operators.
*/

public class LogicalShortCircuit {
    public static boolean test(String label) {
        System.out.println(label);
        return false;
    }

    public static void main(String[] args) {
        if (false && test("Should not print")) {
            System.out.println("This won't execute.");
        }
        if (true || test("Should not print")) {
            System.out.println("Short-circuit OR.");
        }
    }
}
/*
Absurd: Use bitwise operators on boolean values.
*/

public class AbsurdBitwiseOnBoolean {
    public static void main(String[] args) {
        boolean a = true, b = false;
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        // Uncommenting below will cause compilation error
        // boolean c = ~a;
    }
}
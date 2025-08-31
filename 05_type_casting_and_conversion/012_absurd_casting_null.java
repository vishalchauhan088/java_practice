/*
Absurd: Cast null to reference types and primitives.
Generalized concept: Casting null to reference is allowed, but casting to primitive throws NullPointerException.
*/

public class AbsurdCastingNull {
    public static void main(String[] args) {
        String s = (String) null;
        Integer i = (Integer) null;
        System.out.println("Casting null to String: " + s);
        System.out.println("Casting null to Integer: " + i);

        // Uncommenting below will cause NullPointerException
        // int x = (int) null;
    }
}
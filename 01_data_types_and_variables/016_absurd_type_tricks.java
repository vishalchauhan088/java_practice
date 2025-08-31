/*
Absurd: Assign null to reference, cast primitives to objects, and try to cast null to primitive (should fail).
*/

public class AbsurdTypeTricks {
    public static void main(String[] args) {
        String s = (String) null;
        Integer i = (Integer) null;
        System.out.println("Casting null to String: " + s);
        System.out.println("Casting null to Integer: " + i);

        // Uncommenting below will cause NullPointerException
        // int x = (int) null;
    }
}
/*
Absurd: Assign integer to boolean using casting (should fail), and use boolean in arithmetic (should fail).
*/

public class AbsurdBooleanAssignment {
    public static void main(String[] args) {
        // Uncommenting below will cause compilation error
        // boolean b = (boolean) 1;
        // int x = true + false;
        System.out.println("You cannot cast int to boolean or use boolean in arithmetic in Java.");
    }
}
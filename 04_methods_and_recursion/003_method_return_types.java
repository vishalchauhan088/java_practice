/*
Demonstrate methods with different return types.
*/

public class MethodReturnTypes {
    public static int getInt() { return 42; }
    public static double getDouble() { return 3.14; }
    public static String getString() { return "Java"; }

    public static void main(String[] args) {
        System.out.println(getInt());
        System.out.println(getDouble());
        System.out.println(getString());
    }
}
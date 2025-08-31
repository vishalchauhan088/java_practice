/*
Show difference between == and .equals() for objects.
*/

public class ObjectEqualityVsEquals {
    public static void main(String[] args) {
        String a = new String("Java");
        String b = new String("Java");
        System.out.println("a == b: " + (a == b));
        System.out.println("a.equals(b): " + a.equals(b));
    }
}
/*
Show that local variables must be initialized before use.
*/

public class DefaultValuesLocal {
    public static void main(String[] args) {
        int localInt;
        // Uncommenting below will cause compilation error
        // System.out.println(localInt);
        System.out.println("Local variables must be initialized before use.");
    }
}
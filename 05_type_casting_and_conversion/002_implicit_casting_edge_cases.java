/*
Edge case: Implicit casting with char and int, boolean cannot be cast.
*/

public class ImplicitCastingEdgeCases {
    public static void main(String[] args) {
        char c = 'A';
        int i = c; // char to int
        System.out.println("char 'A' to int: " + i);

        // Uncommenting below will cause compilation error
        // boolean b = 1;
    }
}
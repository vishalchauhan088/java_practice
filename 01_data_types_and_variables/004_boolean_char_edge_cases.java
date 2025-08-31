/*
Show edge cases for boolean and char types.
*/

public class BooleanCharEdgeCases {
    public static void main(String[] args) {
        boolean bool = false;
        char c = '\u0000'; // null char

        System.out.println("Default boolean: " + bool);
        System.out.println("Default char (as int): " + (int)c);
        System.out.println("Is char == 0? " + (c == 0));
        System.out.println("Char as string: '" + c + "'");
    }
}
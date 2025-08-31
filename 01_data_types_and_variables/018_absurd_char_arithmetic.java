/*
Absurd: Use char in arithmetic and print results, including overflow.
*/

public class AbsurdCharArithmetic {
    public static void main(String[] args) {
        char c = 'A';
        int result = c + 5;
        System.out.println("char 'A' + 5 = " + result + " (char: " + (char)result + ")");

        char maxChar = Character.MAX_VALUE;
        System.out.println("Max char: " + (int)maxChar);
        System.out.println("Max char + 1: " + (int)(maxChar + 1));
    }
}
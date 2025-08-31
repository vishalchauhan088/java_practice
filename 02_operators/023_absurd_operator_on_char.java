/*
Absurd: Use arithmetic and bitwise operators on char type.
*/

public class AbsurdOperatorOnChar {
    public static void main(String[] args) {
        char c = 'A';
        char d = (char)(c + 5);
        System.out.println("c + 5 = " + d);

        char e = (char)(c ^ 32);
        System.out.println("c ^ 32 = " + e);
    }
}
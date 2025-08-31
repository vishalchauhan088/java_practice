/*
Convert number to String using concatenation and valueOf.
*/

public class TypeConversionNumberToString {
    public static void main(String[] args) {
        int i = 456;
        String s1 = "" + i;
        String s2 = String.valueOf(i);
        System.out.println("Number to String: " + s1 + ", " + s2);
    }
}
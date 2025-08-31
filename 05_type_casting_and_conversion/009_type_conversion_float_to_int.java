/*
Convert float/double to int and show truncation.
*/

public class TypeConversionFloatToInt {
    public static void main(String[] args) {
        double d = 123.987;
        int i = (int) d;
        System.out.println("double: " + d + ", int after casting: " + i);
    }
}
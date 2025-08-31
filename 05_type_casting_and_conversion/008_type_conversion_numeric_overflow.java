/*
Numeric overflow during type conversion.
*/

public class TypeConversionNumericOverflow {
    public static void main(String[] args) {
        int i = Integer.MAX_VALUE;
        byte b = (byte) i;
        System.out.println("int: " + i + ", byte after casting: " + b);
    }
}
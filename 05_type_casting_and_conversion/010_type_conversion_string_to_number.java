/*
Convert String to number using parsing.
*/

public class TypeConversionStringToNumber {
    public static void main(String[] args) {
        String s = "123";
        int i = Integer.parseInt(s);
        double d = Double.parseDouble("45.67");
        System.out.println("String to int: " + i + ", String to double: " + d);
    }
}
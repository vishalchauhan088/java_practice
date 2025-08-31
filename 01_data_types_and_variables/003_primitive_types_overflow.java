/*
Demonstrate overflow and underflow for int and byte.
*/

public class PrimitiveTypesOverflow {
    public static void main(String[] args) {
        int maxInt = Integer.MAX_VALUE;
        int minInt = Integer.MIN_VALUE;
        System.out.println("Int overflow: " + (maxInt + 1));
        System.out.println("Int underflow: " + (minInt - 1));

        byte maxByte = Byte.MAX_VALUE;
        byte minByte = Byte.MIN_VALUE;
        System.out.println("Byte overflow: " + (byte)(maxByte + 1));
        System.out.println("Byte underflow: " + (byte)(minByte - 1));
    }
}
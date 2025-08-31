/*
Swap two variables using bitwise XOR.
*/

public class BitwiseSwapTrick {
    public static void main(String[] args) {
        int a = 7, b = 12;
        System.out.println("Before swap: a = " + a + ", b = " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swap: a = " + a + ", b = " + b);
    }
}
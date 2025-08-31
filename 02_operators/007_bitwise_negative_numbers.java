/*
Show bitwise operations on negative numbers.
*/

public class BitwiseNegativeNumbers {
    public static void main(String[] args) {
        int a = -5;
        System.out.println("a = " + a);
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("a >>> 1 = " + (a >>> 1));
        System.out.println("~a = " + (~a));
    }
}
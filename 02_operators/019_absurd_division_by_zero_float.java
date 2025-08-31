/*
Absurd: Divide by zero using float and double, and compare with int division by zero.
*/

public class AbsurdDivisionByZeroFloat {
    public static void main(String[] args) {
        float f = 1.0f / 0;
        double d = 1.0 / 0;
        System.out.println("float division by zero: " + f); // Infinity
        System.out.println("double division by zero: " + d); // Infinity

        try {
            int i = 1 / 0;
        } catch (ArithmeticException e) {
            System.out.println("int division by zero throws ArithmeticException");
        }
    }
}
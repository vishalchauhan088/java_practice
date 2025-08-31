/*
Advanced: Pass method references to another method.
Generalized concept: Method references allow you to treat methods as first-class citizens in Java (since Java 8).
*/

import java.util.function.IntUnaryOperator;

public class AdvancedMethodReference {
    public static int apply(IntUnaryOperator op, int x) {
        return op.applyAsInt(x);
    }

    public static int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {
        System.out.println("Square using method reference: " + apply(AdvancedMethodReference::square, 7));
    }
}
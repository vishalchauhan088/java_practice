/*
Advanced: Overload methods with varargs and regular parameters, and show ambiguity.
Generalized concept: Overloading with varargs can cause ambiguous calls; Java resolves based on most specific signature.
*/

public class AdvancedVarargsWithOverloading {
    public static void print(int x, int... nums) {
        System.out.println("int + varargs: " + x + ", " + java.util.Arrays.toString(nums));
    }
    public static void print(int... nums) {
        System.out.println("Only varargs: " + java.util.Arrays.toString(nums));
    }

    public static void main(String[] args) {
        print(1, 2, 3); // int + varargs
        print(4);       // int + varargs
        print();        // only varargs
    }
}
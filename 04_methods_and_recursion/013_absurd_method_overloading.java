/*
Absurd: Overload methods with confusing signatures.
Generalized concept: Overloading can lead to ambiguity if not used carefully.
*/

public class AbsurdMethodOverloading {
    public static void print(int x) { System.out.println("int: " + x); }
    public static void print(Integer x) { System.out.println("Integer: " + x); }
    public static void print(int... x) { System.out.println("varargs: " + java.util.Arrays.toString(x)); }

    public static void main(String[] args) {
        print(5); // int
        print(Integer.valueOf(5)); // Integer
        print(1, 2, 3); // varargs
    }
}
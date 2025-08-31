/*
Show tricky usage of pre/post increment and decrement.
*/

public class IncrementDecrementTraps {
    public static void main(String[] args) {
        int a = 5;
        System.out.println("a++: " + a++);
        System.out.println("++a: " + ++a);
        int b = a++ + ++a;
        System.out.println("b = a++ + ++a: " + b);
        System.out.println("Final a: " + a);
    }
}
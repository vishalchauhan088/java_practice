/*
Nested if-else usage.
*/

public class IfElseNested {
    public static void main(String[] args) {
        int x = 10;
        if (x > 0) {
            if (x % 2 == 0) {
                System.out.println("x is positive and even");
            } else {
                System.out.println("x is positive and odd");
            }
        } else {
            System.out.println("x is not positive");
        }
    }
}
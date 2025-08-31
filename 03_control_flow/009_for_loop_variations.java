/*
For loop variations: decrement, multiple variables, no body.
*/

public class ForLoopVariations {
    public static void main(String[] args) {
        for (int i = 5; i > 0; i--) {
            System.out.println("Decrement: " + i);
        }

        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("i: " + i + ", j: " + j);
        }

        for (int i = 0; i < 3; i++);
        System.out.println("No body for loop");
    }
}
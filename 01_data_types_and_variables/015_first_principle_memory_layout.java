/*
Print memory layout basics for primitive and reference types.
*/

public class FirstPrincipleMemoryLayout {
    public static void main(String[] args) {
        int i = 10;
        int[] arr = {1, 2, 3};
        String str = "Java";

        System.out.println("Primitive int stored directly: " + i);
        System.out.println("Reference to array: " + arr);
        System.out.println("Reference to string: " + str);
    }
}
/*
Basic usage of varargs.
*/

public class VarargsBasic {
    public static void printNumbers(int... nums) {
        for (int n : nums) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printNumbers(1, 2, 3, 4);
        printNumbers();
    }
}
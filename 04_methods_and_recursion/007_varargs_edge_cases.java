/*
Edge cases for varargs: null, mixing with other parameters.
*/

public class VarargsEdgeCases {
    public static void printMixed(String label, int... nums) {
        System.out.print(label + ": ");
        if (nums == null) {
            System.out.println("null varargs");
        } else {
            for (int n : nums) System.out.print(n + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        printMixed("Test", 1, 2);
        printMixed("Empty");
        printMixed("Null", null);
    }
}
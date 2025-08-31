/*
Absurd: Try to set array length (should fail), and use negative size (should throw exception).
*/

public class AbsurdArrayLengthTrick {
    public static void main(String[] args) {
        int[] arr = new int[5];
        // Uncommenting below will cause compilation error
        // arr.length = 10;

        try {
            int[] badArr = new int[-1];
        } catch (NegativeArraySizeException e) {
            System.out.println("NegativeArraySizeException thrown for negative array size.");
        }
    }
}
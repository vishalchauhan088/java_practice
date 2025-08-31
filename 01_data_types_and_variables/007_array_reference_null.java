/*
Demonstrate null reference for arrays and accessing elements.
*/

public class ArrayReferenceNull {
    public static void main(String[] args) {
        int[] arr = null;
        try {
            arr[0] = 10;
        } catch (NullPointerException e) {
            System.out.println("NullPointerException when accessing null array");
        }
    }
}
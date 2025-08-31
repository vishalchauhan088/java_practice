/*
Show what happens when reference types are null.
*/

public class ReferenceTypesNullHandling {
    public static void main(String[] args) {
        String str = null;
        int[] arr = null;

        try {
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException for String");
        }

        try {
            System.out.println(arr.length);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException for Array");
        }
    }
}
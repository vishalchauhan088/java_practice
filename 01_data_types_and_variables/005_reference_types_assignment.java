/*
Assign and print reference types (String, array, custom object).
*/

class CustomType {
    int value = 42;
}

public class ReferenceTypesAssignment {
    public static void main(String[] args) {
        String str = "Hello";
        int[] arr = {1, 2, 3};
        CustomType obj = new CustomType();

        System.out.println("String: " + str);
        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("CustomType value: " + obj.value);
    }
}
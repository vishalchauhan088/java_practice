/*
Demonstrate autoboxing and unboxing.
*/

public class AutoboxingUnboxingBasic {
    public static void main(String[] args) {
        Integer i = 10; // autoboxing
        int j = i;      // unboxing
        System.out.println("Integer: " + i + ", int: " + j);
    }
}
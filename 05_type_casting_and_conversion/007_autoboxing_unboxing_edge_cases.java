/*
Edge case: Unboxing null throws NullPointerException.
*/

public class AutoboxingUnboxingEdgeCases {
    public static void main(String[] args) {
        Integer i = null;
        try {
            int j = i; // Throws NullPointerException
        } catch (NullPointerException e) {
            System.out.println("NullPointerException thrown when unboxing null.");
        }
    }
}
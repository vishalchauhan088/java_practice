/*
Absurd: Try casting between incompatible reference types.
Generalized concept: Java allows casting at compile time, but runtime checks type compatibility.
*/

public class AbsurdCastingIncompatible {
    public static void main(String[] args) {
        Object obj = "Java";
        try {
            Integer i = (Integer) obj; // Throws ClassCastException
        } catch (ClassCastException e) {
            System.out.println("ClassCastException for incompatible cast.");
        }
    }
}
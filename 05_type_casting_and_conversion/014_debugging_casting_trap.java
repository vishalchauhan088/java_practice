/*
Debugging: Find and fix the bug in casting logic.
Generalized concept: Always check type before casting using instanceof.
*/

public class DebuggingCastingTrap {
    public static void main(String[] args) {
        Object obj = "Java";
        if (obj instanceof Integer) {
            Integer i = (Integer) obj;
            System.out.println(i);
        } else {
            System.out.println("obj is not an Integer, safe to avoid cast.");
        }
    }
}
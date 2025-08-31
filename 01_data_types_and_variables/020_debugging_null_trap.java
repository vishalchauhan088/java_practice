/*
Debugging: Find and fix the NullPointerException in the code below.
*/

public class DebuggingNullTrap {
    public static void main(String[] args) {
        String s = null;
        // Fix: Check for null before calling length
        if (s != null) {
            System.out.println(s.length());
        } else {
            System.out.println("String is null, cannot call length.");
        }
    }
}
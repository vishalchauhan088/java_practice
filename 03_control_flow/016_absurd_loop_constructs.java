/*
Absurd: For loop with all parts empty, and loop with assignment in condition.
Generalized concept: Java allows flexible loop constructs; understanding them helps in writing concise or obfuscated code.
*/

public class AbsurdLoopConstructs {
    public static void main(String[] args) {
        int count = 0;
        for (;;) { // Infinite loop
            count++;
            if (count == 3) break;
            System.out.println("Absurd for loop, count: " + count);
        }

        int i = 0;
        for (; (i = i + 1) < 3;) {
            System.out.println("Assignment in condition, i: " + i);
        }
    }
}
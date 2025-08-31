/*
Nested loops with break and continue.
*/

public class NestedLoopsBreakContinue {
    public static void main(String[] args) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (j == 1) continue;
                if (i == 2) break;
                System.out.println("i: " + i + ", j: " + j);
            }
        }
    }
}
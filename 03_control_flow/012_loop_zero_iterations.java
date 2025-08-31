/*
Edge case: loop with zero iterations.
*/

public class LoopZeroIterations {
    public static void main(String[] args) {
        for (int i = 5; i < 5; i++) {
            System.out.println("This will not print.");
        }
    }
}
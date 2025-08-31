/*
Debugging: Find and fix the bug in loop control.
Generalized concept: Off-by-one errors and misplaced break/continue are common bugs in control flow.
*/

public class DebuggingControlFlowTrap {
    public static void main(String[] args) {
        for (int i = 0; i <= 5; i++) { // Fix: Use <= for 6 iterations
            if (i == 3) continue;
            System.out.println("i = " + i);
        }
    }
}
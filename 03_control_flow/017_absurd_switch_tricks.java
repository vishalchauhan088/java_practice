/*
Absurd: Switch with fall-through, multiple cases, and using final variables.
Generalized concept: Switch statements can be manipulated for control flow tricks, but clarity is preferred.
*/

public class AbsurdSwitchTricks {
    public static void main(String[] args) {
        final int A = 1, B = 2;
        int x = 1;
        switch (x) {
            case A:
            case B:
                System.out.println("Matched A or B");
                break;
            default:
                System.out.println("Default");
        }
    }
}
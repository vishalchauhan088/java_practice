/*
Edge cases: empty blocks, unreachable code.
*/

public class IfElseEdgeCases {
    public static void main(String[] args) {
        int x = 5;
        if (x < 0) {
            // Empty block
        } else {
            System.out.println("x is not negative");
        }

        // Unreachable code example
        if (true) {
            System.out.println("Always executes");
        } else {
            // This block is unreachable
        }
    }
}
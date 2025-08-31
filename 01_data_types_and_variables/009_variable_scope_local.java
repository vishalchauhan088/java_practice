/*
Demonstrate local variable scope inside a method and a block.
*/

public class VariableScopeLocal {
    public static void main(String[] args) {
        int x = 10;
        {
            int y = 20;
            System.out.println("Inside block: x = " + x + ", y = " + y);
        }
        System.out.println("Outside block: x = " + x);
        // Uncommenting below will cause compilation error
        // System.out.println(y);
    }
}
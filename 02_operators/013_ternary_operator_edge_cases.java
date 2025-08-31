/*
Edge case: Ternary operator with different types.
*/

public class TernaryOperatorEdgeCases {
    public static void main(String[] args) {
        boolean flag = true;
        Object result = flag ? "String" : 123;
        System.out.println("Result: " + result + " (type: " + result.getClass().getSimpleName() + ")");
    }
}
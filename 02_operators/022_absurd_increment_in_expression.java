/*
Absurd: Use multiple increments in a single expression.
*/

public class AbsurdIncrementInExpression {
    public static void main(String[] args) {
        int x = 1;
        int y = x++ + ++x + x++;
        System.out.println("y = x++ + ++x + x++: " + y);
        System.out.println("Final x: " + x);
    }
}
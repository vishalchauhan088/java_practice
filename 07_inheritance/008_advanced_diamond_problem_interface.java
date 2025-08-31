/*
TASK: Create two interfaces IA and IB, both with default method foo().
Create a class Diamond that implements both and resolves the ambiguity.
Call foo() and explain the output.

Hint: Use IA.super.foo() and IB.super.foo() in Diamond.
*/

// Uncomment below for a sample solution:
/*
interface IA { default void foo() { System.out.println("IA foo"); } }
interface IB { default void foo() { System.out.println("IB foo"); } }

class Diamond implements IA, IB {
    @Override
    public void foo() {
        IA.super.foo();
        IB.super.foo();
        System.out.println("Diamond foo");
    }
}

public class AdvancedDiamondProblemInterface {
    public static void main(String[] args) {
        new Diamond().foo();
    }
}
*/
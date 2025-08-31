/*
Show private constructor and static factory method.
Generalized concept: Private constructors are used for singleton or factory patterns.
*/

public class ConstructorPrivate {
    private ConstructorPrivate() {}

    public static ConstructorPrivate create() {
        return new ConstructorPrivate();
    }

    public static void main(String[] args) {
        ConstructorPrivate obj = ConstructorPrivate.create();
        System.out.println("Created via static factory.");
    }
}
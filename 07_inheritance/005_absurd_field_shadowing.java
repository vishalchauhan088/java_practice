/*
TASK: Create a Parent class with field 'x = 1'.
Create a Child class with field 'x = 2'.
Print both values using Child reference and Parent reference.

Hint: Fields are shadowed, not overridden.
*/

// Uncomment below for a sample solution:
/*
class Parent {
    int x = 1;
}

class Child extends Parent {
    int x = 2;
}

public class AbsurdFieldShadowing {
    public static void main(String[] args) {
        Child c = new Child();
        System.out.println("Child.x: " + c.x);
        System.out.println("((Parent)c).x: " + ((Parent)c).x);
    }
}
*/
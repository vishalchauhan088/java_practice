/*
TASK: Create a Parent class with an int field 'value' and a method 'show' that prints it.
Create a Child class that shadows 'value' and overrides 'show' to print both its own and parent's value using 'super'.

Hint: Use 'super.value' and 'super.show()'.
*/

// Uncomment below for a sample solution:
/*
class Parent {
    int value = 10;
    void show() { System.out.println("Parent value: " + value); }
}

class Child extends Parent {
    int value = 20;
    @Override
    void show() {
        System.out.println("Child value: " + value);
        System.out.println("Parent value: " + super.value);
        super.show();
    }
}

public class InheritanceAccessSuper {
    public static void main(String[] args) {
        new Child().show();
    }
}
*/
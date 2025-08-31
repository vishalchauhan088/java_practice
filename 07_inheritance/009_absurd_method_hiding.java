/*
TASK: Create a ParentStatic class with static method show().
Create a ChildStatic class that hides show().
Call both methods and explain the output.

Hint: Static methods are hidden, not overridden.
*/

// Uncomment below for a sample solution:
/*
class ParentStatic {
    static void show() { System.out.println("ParentStatic show"); }
}

class ChildStatic extends ParentStatic {
    static void show() { System.out.println("ChildStatic show"); }
}

public class AbsurdMethodHiding {
    public static void main(String[] args) {
        ParentStatic.show();
        ChildStatic.show();
    }
}
*/
/*
Demonstrate static variable scope and sharing between objects.
*/

public class VariableScopeStatic {
    static int staticVar;

    public static void main(String[] args) {
        VariableScopeStatic obj1 = new VariableScopeStatic();
        VariableScopeStatic obj2 = new VariableScopeStatic();

        obj1.staticVar = 50;
        System.out.println("obj1.staticVar: " + obj1.staticVar);
        System.out.println("obj2.staticVar: " + obj2.staticVar);

        obj2.staticVar = 200;
        System.out.println("After obj2 changes staticVar:");
        System.out.println("obj1.staticVar: " + obj1.staticVar);
        System.out.println("obj2.staticVar: " + obj2.staticVar);
    }
}
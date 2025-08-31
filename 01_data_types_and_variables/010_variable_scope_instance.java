/*
Show instance variable scope and default values.
*/

public class VariableScopeInstance {
    int instanceVar;

    public static void main(String[] args) {
        VariableScopeInstance obj = new VariableScopeInstance();
        System.out.println("Default value: " + obj.instanceVar);
        obj.instanceVar = 100;
        System.out.println("After assignment: " + obj.instanceVar);
    }
}
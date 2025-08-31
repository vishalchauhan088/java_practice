/*
Show parameterized constructor usage.
*/

public class ConstructorParameterized {
    int x;
    String name;

    public ConstructorParameterized(int x, String name) {
        this.x = x;
        this.name = name;
    }

    public static void main(String[] args) {
        ConstructorParameterized obj = new ConstructorParameterized(42, "Alice");
        System.out.println("x: " + obj.x + ", name: " + obj.name);
    }
}
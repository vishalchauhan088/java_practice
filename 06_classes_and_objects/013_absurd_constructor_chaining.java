/*
Absurd: Constructor chaining with multiple constructors.
Generalized concept: Constructor chaining allows reuse of initialization logic.
*/

public class AbsurdConstructorChaining {
    int x;
    String name;

    public AbsurdConstructorChaining() {
        this(0, "Default");
    }

    public AbsurdConstructorChaining(int x) {
        this(x, "Number");
    }

    public AbsurdConstructorChaining(int x, String name) {
        this.x = x;
        this.name = name;
    }

    public static void main(String[] args) {
        AbsurdConstructorChaining obj = new AbsurdConstructorChaining();
        System.out.println(obj.x + ", " + obj.name);
    }
}
/*
Demonstrate constructor overloading.
*/

public class ConstructorOverloading {
    int x;
    String name;

    public ConstructorOverloading() {
        this.x = 0;
        this.name = "Default";
    }

    public ConstructorOverloading(int x) {
        this.x = x;
        this.name = "Number";
    }

    public ConstructorOverloading(String name) {
        this.x = -1;
        this.name = name;
    }

    public static void main(String[] args) {
        ConstructorOverloading obj1 = new ConstructorOverloading();
        ConstructorOverloading obj2 = new ConstructorOverloading(99);
        ConstructorOverloading obj3 = new ConstructorOverloading("Java");
        System.out.println(obj1.x + ", " + obj1.name);
        System.out.println(obj2.x + ", " + obj2.name);
        System.out.println(obj3.x + ", " + obj3.name);
    }
}
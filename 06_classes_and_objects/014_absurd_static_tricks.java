/*
Absurd: Change static field via instance and show effect.
Generalized concept: Static fields belong to the class, not instances.
*/

public class AbsurdStaticTricks {
    static int count = 0;

    public void increment() {
        count++;
    }

    public static void main(String[] args) {
        AbsurdStaticTricks a = new AbsurdStaticTricks();
        AbsurdStaticTricks b = new AbsurdStaticTricks();
        a.increment();
        b.increment();
        System.out.println("Static count: " + AbsurdStaticTricks.count);
    }
}
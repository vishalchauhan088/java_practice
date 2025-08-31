/*
Show static block execution order.
Generalized concept: Static blocks run once when class is loaded.
*/

public class StaticBlockDemo {
    static {
        System.out.println("Static block executed.");
    }

    public StaticBlockDemo() {
        System.out.println("Constructor executed.");
    }

    public static void main(String[] args) {
        new StaticBlockDemo();
        new StaticBlockDemo();
    }
}
/*
Advanced: Use anonymous objects for one-time method calls.
Generalized concept: Anonymous objects are useful for quick, disposable operations.
*/

public class AdvancedAnonymousObject {
    public void show() {
        System.out.println("Anonymous object method called.");
    }

    public static void main(String[] args) {
        new AdvancedAnonymousObject().show();
    }
}
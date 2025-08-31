/*
Demonstrate variable shadowing in Java.
*/

public class VariableShadowing {
    int x = 5;

    public void show() {
        int x = 10;
        System.out.println("Local x: " + x);
        System.out.println("Instance x: " + this.x);
    }

    public static void main(String[] args) {
        new VariableShadowing().show();
    }
}
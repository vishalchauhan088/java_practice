/*
Explicit casting between reference types (upcasting and downcasting).
*/

class Animal { }
class Dog extends Animal { }

public class ExplicitCastingReference {
    public static void main(String[] args) {
        Animal a = new Dog(); // Upcasting
        Dog d = (Dog) a;      // Downcasting
        System.out.println("Upcasting and downcasting successful.");
    }
}
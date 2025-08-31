/*
Edge case: Downcasting to incompatible type throws ClassCastException.
*/

class Cat extends Animal { }

public class ExplicitCastingEdgeCases {
    public static void main(String[] args) {
        Animal a = new Dog();
        try {
            Cat c = (Cat) a; // Will throw ClassCastException
        } catch (ClassCastException e) {
            System.out.println("ClassCastException thrown for incompatible downcast.");
        }
    }
}
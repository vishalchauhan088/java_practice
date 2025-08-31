/*
TASK: Learn and practice polymorphism edge cases in Java

LEARNING OBJECTIVES:
- Understand polymorphism edge cases and gotchas
- Learn about method hiding vs overriding
- Practice polymorphic behavior with static methods
- Understand polymorphic behavior with final methods
- Learn about polymorphic edge cases

EXERCISES TO COMPLETE:
1. Handle method hiding scenarios
2. Work with static methods in polymorphism
3. Practice final method behavior
4. Understand polymorphic edge cases
5. Handle complex polymorphic scenarios

HINT: Polymorphism has many edge cases that can trip you up!
*/

public class PolymorphismEdgeCases {
    public static void main(String[] args) {
        // Basic polymorphism edge cases
        System.out.println("=== Basic Polymorphism Edge Cases ===");
        
        // Method hiding vs overriding
        Parent parent = new Child();
        parent.staticMethod(); // Method hiding - calls Parent's static method
        parent.instanceMethod(); // Method overriding - calls Child's instance method
        
        // TODO: YOUR TURN! Add your own polymorphism edge case practice below
        System.out.println("\n=== Your Practice Section ===");
        
        // Task 1: Method hiding vs overriding
        // System.out.println("=== Method Hiding vs Overriding ===");
        // 
        // class Base {
        //     static void staticMethod() {
        //         System.out.println("Base static method");
        //     }
        //     
        //     void instanceMethod() {
        //         System.out.println("Base instance method");
        //     }
        // }
        // 
        // class Derived extends Base {
        //     static void staticMethod() {
        //         System.out.println("Derived static method");
        //     }
        //     
        //     @Override
        //     void instanceMethod() {
        //         System.out.println("Derived instance method");
        //     }
        // }
        // 
        // Base base = new Derived();
        // base.staticMethod(); // Method hiding - calls Base's static method
        // base.instanceMethod(); // Method overriding - calls Derived's instance method
        
        // Task 2: Final methods and polymorphism
        // System.out.println("\n=== Final Methods and Polymorphism ===");
        // 
        // class FinalParent {
        //     final void finalMethod() {
        //         System.out.println("Final method in parent");
        //     }
        //     
        //     void regularMethod() {
        //         System.out.println("Regular method in parent");
        //     }
        // }
        // 
        // class FinalChild extends FinalParent {
        //     // Can't override final method
        //     // @Override
        //     // void finalMethod() {} // Won't compile
        //     
        //     @Override
        //     void regularMethod() {
        //         System.out.println("Regular method in child");
        //     }
        // }
        // 
        // FinalParent finalParent = new FinalChild();
        // finalParent.finalMethod(); // Calls parent's final method
        // finalParent.regularMethod(); // Calls child's overridden method
        
        // Task 3: Private methods and polymorphism
        // System.out.println("\n=== Private Methods and Polymorphism ===");
        // 
        // class PrivateParent {
        //     private void privateMethod() {
        //         System.out.println("Private method in parent");
        //     }
        //     
        //     public void publicMethod() {
        //         privateMethod(); // Calls parent's private method
        //     }
        // }
        // 
        // class PrivateChild extends PrivateParent {
        //     private void privateMethod() {
        //         System.out.println("Private method in child");
        //     }
        //     
        //     @Override
        //     public void publicMethod() {
        //         privateMethod(); // Calls child's private method
        //     }
        // }
        // 
        // PrivateParent privateParent = new PrivateChild();
        // privateParent.publicMethod(); // Calls child's publicMethod()
        
        // Task 4: Polymorphism with constructors
        // System.out.println("\n=== Polymorphism with Constructors ===");
        // 
        // class ConstructorParent {
        //     ConstructorParent() {
        //         System.out.println("Parent constructor");
        //         method(); // Calls overridden method if any
        //     }
        //     
        //     void method() {
        //         System.out.println("Parent method");
        //     }
        // }
        // 
        // class ConstructorChild extends ConstructorParent {
        //     ConstructorChild() {
        //         System.out.println("Child constructor");
        //     }
        //     
        //     @Override
        //     void method() {
        //         System.out.println("Child method");
        //     }
        // }
        // 
        // ConstructorChild child = new ConstructorChild();
        
        // Task 5: Polymorphism with abstract methods
        // System.out.println("\n=== Polymorphism with Abstract Methods ===");
        // 
        // abstract class AbstractParent {
        //     abstract void abstractMethod();
        //     
        //     void concreteMethod() {
        //         System.out.println("Concrete method in parent");
        //         abstractMethod(); // Calls implemented method
        //     }
        // }
        // 
        // class AbstractChild extends AbstractParent {
        //     @Override
        //     void abstractMethod() {
        //         System.out.println("Abstract method implemented in child");
        //     }
        // }
        // 
        // AbstractParent abstractParent = new AbstractChild();
        // abstractParent.concreteMethod();
        
        // Task 6: Polymorphism with interfaces
        // System.out.println("\n=== Polymorphism with Interfaces ===");
        // 
        // interface InterfaceA {
        //     default void defaultMethod() {
        //         System.out.println("Default method in InterfaceA");
        //     }
        // }
        // 
        // interface InterfaceB {
        //     default void defaultMethod() {
        //         System.out.println("Default method in InterfaceB");
        //     }
        // }
        // 
        // class InterfaceChild implements InterfaceA, InterfaceB {
        //     @Override
        //     public void defaultMethod() {
        //         System.out.println("Default method in InterfaceChild");
        //         InterfaceA.super.defaultMethod();
        //         InterfaceB.super.defaultMethod();
        //     }
        // }
        // 
        // InterfaceA a = new InterfaceChild();
        // InterfaceB b = new InterfaceChild();
        // 
        // a.defaultMethod(); // Calls child's implementation
        // b.defaultMethod(); // Calls child's implementation
        
        // Task 7: Polymorphism with generics
        // System.out.println("\n=== Polymorphism with Generics ===");
        // 
        // class GenericParent<T> {
        //     T data;
        //     
        //     GenericParent(T data) {
        //         this.data = data;
        //     }
        //     
        //     void display() {
        //         System.out.println("Parent data: " + data);
        //     }
        // }
        // 
        // class GenericChild<T> extends GenericParent<T> {
        //     GenericChild(T data) {
        //         super(data);
        //     }
        //     
        //     @Override
        //     void display() {
        //         System.out.println("Child data: " + data);
        //     }
        // }
        // 
        // GenericParent<String> parent = new GenericChild<>("Hello");
        // parent.display(); // Calls child's display method
        
        // Task 8: Polymorphism with arrays
        // System.out.println("\n=== Polymorphism with Arrays ===");
        // 
        // class ArrayParent {
        //     void method() {
        //         System.out.println("Parent method");
        //     }
        // }
        // 
        // class ArrayChild extends ArrayParent {
        //     @Override
        //     void method() {
        //         System.out.println("Child method");
        //     }
        // }
        // 
        // ArrayParent[] array = new ArrayChild[5];
        // for (int i = 0; i < array.length; i++) {
        //     array[i] = new ArrayChild();
        // }
        // 
        // for (ArrayParent parent : array) {
        //     parent.method(); // Calls child's method
        // }
        
        // Task 9: Polymorphism with null values
        // System.out.println("\n=== Polymorphism with Null Values ===");
        // 
        // class NullParent {
        //     void method() {
        //         System.out.println("Parent method");
        //     }
        // }
        // 
        // class NullChild extends NullParent {
        //     @Override
        //     void method() {
        //         System.out.println("Child method");
        //     }
        // }
        // 
        // NullParent nullParent = null;
        // // nullParent.method(); // NullPointerException
        
        // NullParent[] nullArray = new NullParent[3];
        // nullArray[0] = new NullChild();
        // nullArray[1] = null;
        // nullArray[2] = new NullChild();
        // 
        // for (NullParent parent : nullArray) {
        //     if (parent != null) {
        //         parent.method(); // Calls child's method
        //     } else {
        //         System.out.println("Null parent");
        //     }
        // }
        
        // Task 10: Advanced polymorphic patterns
        // System.out.println("\n=== Advanced Polymorphic Patterns ===");
        // 
        // // Template method pattern
        // abstract class TemplateParent {
        //     final void templateMethod() {
        //         step1();
        //         step2();
        //         step3();
        //     }
        //     
        //     private void step1() {
        //         System.out.println("Step 1: Always the same");
        //     }
        //     
        //     abstract void step2();
        //     
        //     void step3() {
        //         System.out.println("Step 3: Default implementation");
        //     }
        // }
        // 
        // class TemplateChild extends TemplateParent {
        //     @Override
        //     void step2() {
        //         System.out.println("Step 2: Custom implementation");
        //     }
        // }
        // 
        // TemplateParent template = new TemplateChild();
        // template.templateMethod();
    }
}

// Basic classes for demonstration
class Parent {
    static void staticMethod() {
        System.out.println("Parent static method");
    }
    
    void instanceMethod() {
        System.out.println("Parent instance method");
    }
}

class Child extends Parent {
    static void staticMethod() {
        System.out.println("Child static method");
    }
    
    @Override
    void instanceMethod() {
        System.out.println("Child instance method");
    }
}

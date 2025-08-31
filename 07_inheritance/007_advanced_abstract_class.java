/*
TASK: Create an abstract class Shape with abstract method area().
Create a subclass Rectangle that implements area().
Instantiate Rectangle and print its area.

Hint: Abstract classes cannot be instantiated directly.
*/

// Uncomment below for a sample solution:
/*
abstract class Shape {
    abstract double area();
}

class Rectangle extends Shape {
    double w, h;
    Rectangle(double w, double h) { this.w = w; this.h = h; }
    double area() { return w * h; }
}

public class AdvancedAbstractClass {
    public static void main(String[] args) {
        Shape s = new Rectangle(3, 4);
        System.out.println("Area: " + s.area());
    }
}
*/
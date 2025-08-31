/*
 * Visitor Pattern with Polymorphism - Advanced Exercise
 * 
 * This exercise covers:
 * - Visitor pattern implementation
 * - Double dispatch mechanism
 * - Polymorphic behavior with visitors
 * - Advanced type checking
 * - Common pitfalls and debugging
 */

// ===== EXERCISE 1: Basic Visitor Pattern =====
interface Shape {
    void accept(ShapeVisitor visitor);
    String getType();
}

class Circle implements Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
    
    @Override
    public String getType() {
        return "Circle";
    }
}

class Rectangle implements Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    public double getWidth() {
        return width;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
    
    @Override
    public String getType() {
        return "Rectangle";
    }
}

class Triangle implements Shape {
    private double base;
    private double height;
    
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }
    
    public double getBase() {
        return base;
    }
    
    public double getHeight() {
        return height;
    }
    
    @Override
    public void accept(ShapeVisitor visitor) {
        visitor.visit(this);
    }
    
    @Override
    public String getType() {
        return "Triangle";
    }
}

// ===== EXERCISE 2: Visitor Interface =====
interface ShapeVisitor {
    void visit(Circle circle);
    void visit(Rectangle rectangle);
    void visit(Triangle triangle);
}

// ===== EXERCISE 3: Concrete Visitors =====
class AreaCalculator implements ShapeVisitor {
    @Override
    public void visit(Circle circle) {
        double area = Math.PI * circle.getRadius() * circle.getRadius();
        System.out.println("Circle area: " + area);
    }
    
    @Override
    public void visit(Rectangle rectangle) {
        double area = rectangle.getWidth() * rectangle.getHeight();
        System.out.println("Rectangle area: " + area);
    }
    
    @Override
    public void visit(Triangle triangle) {
        double area = 0.5 * triangle.getBase() * triangle.getHeight();
        System.out.println("Triangle area: " + area);
    }
}

class PerimeterCalculator implements ShapeVisitor {
    @Override
    public void visit(Circle circle) {
        double perimeter = 2 * Math.PI * circle.getRadius();
        System.out.println("Circle perimeter: " + perimeter);
    }
    
    @Override
    public void visit(Rectangle rectangle) {
        double perimeter = 2 * (rectangle.getWidth() + rectangle.getHeight());
        System.out.println("Rectangle perimeter: " + perimeter);
    }
    
    @Override
    public void visit(Triangle triangle) {
        // ABSURD: This calculation is wrong! Can you fix it?
        double perimeter = triangle.getBase() + triangle.getHeight(); // Wrong!
        System.out.println("Triangle perimeter: " + perimeter);
    }
}

// ===== EXERCISE 4: Advanced Visitor with State =====
class ShapeAnalyzer implements ShapeVisitor {
    private int totalShapes = 0;
    private double totalArea = 0.0;
    
    @Override
    public void visit(Circle circle) {
        totalShapes++;
        totalArea += Math.PI * circle.getRadius() * circle.getRadius();
        System.out.println("Analyzed Circle #" + totalShapes);
    }
    
    @Override
    public void visit(Rectangle rectangle) {
        totalShapes++;
        totalArea += rectangle.getWidth() * rectangle.getHeight();
        System.out.println("Analyzed Rectangle #" + totalShapes);
    }
    
    @Override
    public void visit(Triangle triangle) {
        totalShapes++;
        totalArea += 0.5 * triangle.getBase() * triangle.getHeight();
        System.out.println("Analyzed Triangle #" + totalShapes);
    }
    
    public void printSummary() {
        System.out.println("Total shapes analyzed: " + totalShapes);
        System.out.println("Total area: " + totalArea);
    }
}

// ===== EXERCISE 5: Polymorphic Shape Collection =====
class ShapeCollection {
    private Shape[] shapes;
    private int size;
    
    public ShapeCollection(int capacity) {
        shapes = new Shape[capacity];
        size = 0;
    }
    
    public void addShape(Shape shape) {
        if (size < shapes.length) {
            shapes[size++] = shape;
        }
    }
    
    public void acceptVisitor(ShapeVisitor visitor) {
        for (int i = 0; i < size; i++) {
            shapes[i].accept(visitor);
        }
    }
    
    // ABSURD: This method has a potential bug - can you find it?
    public Shape getShape(int index) {
        return shapes[index]; // No bounds checking!
    }
}

// ===== EXERCISE 6: Advanced Polymorphic Behavior =====
class PolymorphicVisitorDemo {
    public static void main(String[] args) {
        System.out.println("=== Visitor Pattern with Polymorphism ===");
        
        // Create shapes
        Circle circle = new Circle(5.0);
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        Triangle triangle = new Triangle(3.0, 4.0);
        
        // Create visitors
        AreaCalculator areaCalc = new AreaCalculator();
        PerimeterCalculator perimeterCalc = new PerimeterCalculator();
        ShapeAnalyzer analyzer = new ShapeAnalyzer();
        
        // Demonstrate polymorphic behavior
        Shape[] shapes = {circle, rectangle, triangle};
        
        System.out.println("\n--- Area Calculation ---");
        for (Shape shape : shapes) {
            shape.accept(areaCalc);
        }
        
        System.out.println("\n--- Perimeter Calculation ---");
        for (Shape shape : shapes) {
            shape.accept(perimeterCalc);
        }
        
        System.out.println("\n--- Shape Analysis ---");
        for (Shape shape : shapes) {
            shape.accept(analyzer);
        }
        analyzer.printSummary();
        
        // ABSURD: Try to break the visitor pattern
        System.out.println("\n--- Breaking the Pattern ---");
        try {
            // This will cause issues - why?
            ShapeCollection collection = new ShapeCollection(10);
            collection.addShape(circle);
            collection.addShape(rectangle);
            collection.addShape(triangle);
            
            // Access shape without visitor
            Shape shape = collection.getShape(0);
            System.out.println("Direct access: " + shape.getType());
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}

// ===== DEBUGGING EXERCISES =====

/*
 * DEBUGGING CHALLENGE 1: Visitor Pattern Issues
 * 
 * Problem: Adding a new shape type requires modifying all visitors.
 * How can you make the visitor pattern more extensible?
 * 
 * Solution: Use reflection or a registry pattern to handle
 * new shape types dynamically.
 */

/*
 * DEBUGGING CHALLENGE 2: Double Dispatch Confusion
 * 
 * Problem: Why does the visitor pattern use double dispatch?
 * What happens if you don't implement it correctly?
 * 
 * Solution: Double dispatch ensures the correct visit method
 * is called based on both the visitor type and the shape type.
 */

/*
 * DEBUGGING CHALLENGE 3: State Management in Visitors
 * 
 * Problem: Visitors with state can cause issues in concurrent
 * environments. How do you handle this?
 * 
 * Solution: Use thread-local storage or create new visitor
 * instances for each operation.
 */

// ===== ADVANCED EXERCISES =====

/*
 * ADVANCED EXERCISE 1: Generic Visitor Pattern
 * 
 * Implement a generic visitor pattern that can work with
 * any type hierarchy, not just shapes.
 */

/*
 * ADVANCED EXERCISE 2: Composite Visitor
 * 
 * Create a visitor that can handle composite shapes
 * (shapes made up of other shapes).
 */

/*
 * ADVANCED EXERCISE 3: Lazy Visitor
 * 
 * Implement a visitor that only processes shapes when
 * explicitly requested, not during the accept() call.
 */

// ===== ABSURD EXERCISES =====

/*
 * ABSURD EXERCISE 1: Visitor Hell
 * 
 * Create a visitor system with:
 * - Circular dependencies between visitors
 * - Visitors that modify the shapes they visit
 * - Visitors that create new visitors
 * - Infinite recursion possibilities
 */

/*
 * ABSURD EXERCISE 2: Reflection-Based Visitor
 * 
 * Use reflection to:
 * - Automatically generate visitor methods
 * - Dynamically add new shape types
 * - Bypass the visitor pattern entirely
 */

/*
 * ABSURD EXERCISE 3: Visitor Metaprogramming
 * 
 * Write code that:
 * - Generates visitor interfaces at runtime
 * - Creates visitors from configuration files
 * - Merges multiple visitors into one
 */

// ===== PRACTICAL APPLICATIONS =====

/*
 * REAL-WORLD SCENARIO 1: Document Processing
 * 
 * Design a document processing system where:
 * - Different document types (PDF, Word, HTML) are shapes
 * - Visitors perform operations (extract text, count words, etc.)
 * - New document types can be added easily
 */

/*
 * REAL-WORLD SCENARIO 2: Compiler Design
 * 
 * Create a simple compiler where:
 * - AST nodes are shapes
 * - Visitors perform different passes (type checking, optimization, code generation)
 * - Each pass can be applied independently
 */

/*
 * REAL-WORLD SCENARIO 3: Game Engine
 * 
 * Implement a game engine where:
 * - Game objects are shapes
 * - Visitors handle different systems (physics, rendering, AI)
 * - Systems can be enabled/disabled dynamically
 */

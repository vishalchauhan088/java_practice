/*
Override equals() for custom object.
Generalized concept: Overriding equals() allows logical equality comparison.
*/

class Point {
    int x, y;
    public Point(int x, int y) { this.x = x; this.y = y; }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Point)) return false;
        Point p = (Point) obj;
        return x == p.x && y == p.y;
    }
}

public class ObjectEqualsOverride {
    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(1, 2);
        System.out.println("p1.equals(p2): " + p1.equals(p2));
    }
}
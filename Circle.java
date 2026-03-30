// =============================================================================
// Circle.java
// Concrete subclass of Shape. Also implements Drawable and Resizable.
// Demonstrates: Inheritance, Method Overriding, Interface implementation
// =============================================================================

public class Circle extends Shape implements Drawable, Resizable {

    // --- Encapsulated field specific to Circle ---
    private double radius;

    // --- Constructor calls super() to initialise parent fields ---
    public Circle(String color, double radius) {
        super("Circle", color);   // calls Shape(name, color)
        this.radius = radius;
    }

    // --- Getter and Setter for radius (Encapsulation) ---
    public double getRadius() { return radius; }
    public void   setRadius(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.radius = radius;
    }

    // --- Method Overriding: providing Circle-specific implementations ---
    // @Override annotation tells the compiler we are intentionally overriding
    @Override
    public double area() {
        return Math.PI * radius * radius;   // π × r²
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;        // 2πr (circumference)
    }

    // --- Implementing Drawable interface ---
    @Override
    public void draw() {
        System.out.println("  Drawing a " + getColor() + " Circle with radius=" + radius);
        // ASCII art representation
        System.out.println("      ***    ");
        System.out.println("   *     *   ");
        System.out.println("  *       *  ");
        System.out.println("   *     *   ");
        System.out.println("      ***    ");
    }

    // --- Implementing Resizable interface ---
    @Override
    public void resize(double factor) {
        System.out.printf("  Resizing Circle: radius %.2f → %.2f%n",
                radius, radius * factor);
        this.radius = radius * factor;
    }

    // --- Method Overriding: toString from Shape (which overrode Object) ---
    @Override
    public String toString() {
        return super.toString() + ", radius=" + radius;
    }
}

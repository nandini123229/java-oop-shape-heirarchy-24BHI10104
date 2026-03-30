
public class Rectangle extends Shape implements Drawable, Resizable {

    // --- Encapsulated fields specific to Rectangle ---
    private double width;
    private double height;

    // --- Constructor ---
    public Rectangle(String color, double width, double height) {
        super("Rectangle", color);
        this.width  = width;
        this.height = height;
    }

    // --- Getters and Setters ---
    public double getWidth()  { return width; }
    public double getHeight() { return height; }

    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("Width must be positive.");
        this.width = width;
    }

    public void setHeight(double height) {
        if (height <= 0) throw new IllegalArgumentException("Height must be positive.");
        this.height = height;
    }

    // --- Method Overriding: Rectangle-specific area and perimeter ---
    @Override
    public double area() {
        return width * height;           // length × breadth
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);     // 2(l + b)
    }

    // --- Check if this Rectangle is actually a Square ---
    public boolean isSquare() {
        return width == height;
    }

    // --- Implementing Drawable ---
    @Override
    public void draw() {
        System.out.println("  Drawing a " + getColor() +
                " Rectangle [" + width + " x " + height + "]");
        System.out.println("  +----------+");
        System.out.println("  |          |");
        System.out.println("  |          |");
        System.out.println("  +----------+");
    }

    // --- Implementing Resizable ---
    @Override
    public void resize(double factor) {
        System.out.printf("  Resizing Rectangle: [%.2f x %.2f] → [%.2f x %.2f]%n",
                width, height, width * factor, height * factor);
        this.width  = width  * factor;
        this.height = height * factor;
    }

    @Override
    public String toString() {
        return super.toString() + ", width=" + width + ", height=" + height;
    }
}


public class ShapeUtils {

    // --- Polymorphism: this method accepts ANY Shape subclass ---
    // At runtime, Java calls the correct area()/perimeter() for each shape
    public static void printSummary(Shape shape) {
        System.out.println("  " + shape.toString());
    }

    // --- Method Overloading: findLargest with different argument types ---
    // Overload 1: compare two shapes
    public static Shape findLargest(Shape a, Shape b) {
        return (a.area() >= b.area()) ? a : b;
    }

    // Overload 2: find largest from an array of shapes
    public static Shape findLargest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape largest = shapes[0];
        for (Shape s : shapes) {
            if (s.area() > largest.area()) {
                largest = s;
            }
        }
        return largest;
    }

    // --- Polymorphic method: calculate total area of any Shape array ---
    public static double totalArea(Shape[] shapes) {
        double total = 0;
        for (Shape s : shapes) {
            total += s.area();   // calls the correct area() at runtime
        }
        return total;
    }

    // --- Polymorphic method: draw all Drawable shapes ---
    // Uses instanceof to check if the shape implements Drawable
    public static void drawAll(Shape[] shapes) {
        System.out.println("=== Drawing All Shapes ===");
        for (Shape s : shapes) {
            if (s instanceof Drawable) {
                ((Drawable) s).draw();   // downcast to Drawable and call draw()
            }
        }
    }

    // --- Sort shapes by area (ascending) using Bubble Sort ---
    public static void sortByArea(Shape[] shapes) {
        int n = shapes.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (shapes[j].area() > shapes[j + 1].area()) {
                    // Swap
                    Shape temp   = shapes[j];
                    shapes[j]    = shapes[j + 1];
                    shapes[j + 1] = temp;
                }
            }
        }
    }
}

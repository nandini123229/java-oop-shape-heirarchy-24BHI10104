
public class Main {

    public static void main(String[] args) {

        System.out.println("==================================================");
        System.out.println("   JAVA OOP PROJECT — SHAPE HIERARCHY");
        System.out.println("   Concepts: Inheritance | Polymorphism |");
        System.out.println("   Abstract Classes | Interfaces | Encapsulation |");
        System.out.println("   Method Overriding & Overloading");
        System.out.println("==================================================");

        // ---------------------------------------------------------------
        // 1. CREATING OBJECTS (Inheritance + Encapsulation)
        // Each subclass inherits from Shape and adds its own fields
        // ---------------------------------------------------------------
        System.out.println("\n--- 1. Creating Shape Objects ---");

        Circle    c = new Circle("Red", 7.0);
        Rectangle r = new Rectangle("Blue", 10.0, 5.0);
        Triangle  t = new Triangle("Green", 6.0, 8.0, 10.0);

        // Polymorphic array — Shape[] holds Circle, Rectangle, Triangle
        // This works because all three extend Shape
        Shape[] shapes = { c, r, t };

        // ---------------------------------------------------------------
        // 2. POLYMORPHISM — calling displayInfo() on each shape
        // Java decides at RUNTIME which area()/perimeter() to call
        // ---------------------------------------------------------------
        System.out.println("\n--- 2. Polymorphism: displayInfo() on each shape ---");
        for (Shape s : shapes) {
            s.displayInfo();   // same method call, different behaviour
        }

        // ---------------------------------------------------------------
        // 3. METHOD OVERRIDING — toString() customised per class
        // ---------------------------------------------------------------
        System.out.println("\n--- 3. Method Overriding: toString() ---");
        for (Shape s : shapes) {
            System.out.println("  " + s);  // calls each class's toString()
        }

        // ---------------------------------------------------------------
        // 4. METHOD OVERLOADING — describe() with different signatures
        // ---------------------------------------------------------------
        System.out.println("\n--- 4. Method Overloading: describe() ---");
        c.describe();                          // no args
        c.describe(true);                      // boolean arg
        c.describe("Favourite shape!");        // String arg

        // ---------------------------------------------------------------
        // 5. INTERFACES — Drawable and Resizable
        // ---------------------------------------------------------------
        System.out.println("\n--- 5. Interfaces: Drawable ---");
        c.draw();
        r.draw();
        t.draw();

        System.out.println("\n--- 5b. Interface default method: drawWithBorder() ---");
        c.drawWithBorder();   // uses Drawable's default method

        System.out.println("\n--- 5c. Resizable interface: resize() ---");
        c.resize(2.0);        // double the circle's radius
        System.out.printf("  New Circle area after resize: %.2f%n", c.area());

        // ---------------------------------------------------------------
        // 6. ENCAPSULATION — using getters/setters
        // ---------------------------------------------------------------
        System.out.println("\n--- 6. Encapsulation: getters & setters ---");
        System.out.println("  Rectangle color (getter): " + r.getColor());
        r.setColor("Purple");   // setter
        System.out.println("  Rectangle color after setColor: " + r.getColor());
        System.out.println("  Is rectangle a square? " + r.isSquare());
        System.out.println("  Triangle type: " + t.classify());

        // ---------------------------------------------------------------
        // 7. UTILITY CLASS — Polymorphic static methods
        // ---------------------------------------------------------------
        System.out.println("\n--- 7. ShapeUtils: Polymorphic utility methods ---");

        // Reset shapes array (c was resized above)
        Shape[] freshShapes = {
            new Circle("Orange", 5.0),
            new Rectangle("Yellow", 4.0, 6.0),
            new Triangle("Pink", 3.0, 4.0, 5.0)
        };

        System.out.printf("  Total area of all shapes: %.2f%n",
                ShapeUtils.totalArea(freshShapes));

        Shape biggest = ShapeUtils.findLargest(freshShapes);   // overload 2
        System.out.println("  Largest shape: " + biggest.getName()
                + " (area=" + String.format("%.2f", biggest.area()) + ")");

        // Overload 1: compare just two shapes
        Shape larger = ShapeUtils.findLargest(freshShapes[0], freshShapes[1]);
        System.out.println("  Larger of Circle vs Rectangle: " + larger.getName());

        // Sort and display
        System.out.println("\n--- 8. Shapes sorted by area (ascending) ---");
        ShapeUtils.sortByArea(freshShapes);
        for (Shape s : freshShapes) {
            ShapeUtils.printSummary(s);
        }

        // ---------------------------------------------------------------
        // 8. instanceof — runtime type checking
        // ---------------------------------------------------------------
        System.out.println("\n--- 9. instanceof checks ---");
        for (Shape s : freshShapes) {
            System.out.println("  " + s.getName()
                    + " instanceof Drawable  : " + (s instanceof Drawable)
                    + " | instanceof Resizable: " + (s instanceof Resizable));
        }

        System.out.println("\n==================================================");
        System.out.println("  All OOP concepts demonstrated successfully.");
        System.out.println("==================================================");
    }
}


public abstract class Shape {

    // --- Encapsulated fields (private — accessed only via getters/setters) ---
    private String color;
    private String name;

    // --- Constructor ---
    public Shape(String name, String color) {
        this.name  = name;
        this.color = color;
    }

    // --- Getters and Setters (Encapsulation) ---
    public String getColor() { return color; }
    public void   setColor(String color) { this.color = color; }

    public String getName() { return name; }
    public void   setName(String name) { this.name = name; }

    // --- Abstract methods — every subclass MUST implement these ---
    // Polymorphism: each shape calculates area and perimeter differently
    public abstract double area();
    public abstract double perimeter();

    // --- Concrete method shared by all shapes ---
    public void displayInfo() {
        System.out.println("--------------------------------------------------");
        System.out.println("  Shape     : " + getName());
        System.out.println("  Color     : " + getColor());
        System.out.printf ("  Area      : %.2f%n", area());
        System.out.printf ("  Perimeter : %.2f%n", perimeter());
    }

    // --- Method Overloading: describe() with different signatures ---
    // Same method name, different parameters — resolved at compile time
    public void describe() {
        System.out.println("I am a " + color + " " + name + ".");
    }

    public void describe(boolean showMeasurements) {
        System.out.println("I am a " + color + " " + name + ".");
        if (showMeasurements) {
            System.out.printf("  Area=%.2f, Perimeter=%.2f%n", area(), perimeter());
        }
    }

    public void describe(String extraNote) {
        System.out.println("I am a " + color + " " + name + ". Note: " + extraNote);
    }

    // --- toString override for clean printing ---
    @Override
    public String toString() {
        return String.format("%s [color=%s, area=%.2f, perimeter=%.2f]",
                name, color, area(), perimeter());
    }
}

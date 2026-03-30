

public class Triangle extends Shape implements Drawable, Resizable {

    // --- Encapsulated fields: three sides of the triangle ---
    private double sideA;
    private double sideB;
    private double sideC;

    // --- Constructor ---
    public Triangle(String color, double sideA, double sideB, double sideC) {
        super("Triangle", color);
        if (!isValidTriangle(sideA, sideB, sideC)) {
            throw new IllegalArgumentException(
                "Invalid triangle: sum of any two sides must exceed the third.");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    // --- Getters ---
    public double getSideA() { return sideA; }
    public double getSideB() { return sideB; }
    public double getSideC() { return sideC; }

    // --- Validate triangle inequality theorem ---
    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (b + c > a) && (a + c > b);
    }

    // --- Method Overriding: area using Heron's formula ---
    // s = semi-perimeter; area = sqrt(s(s-a)(s-b)(s-c))
    @Override
    public double area() {
        double s = perimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double perimeter() {
        return sideA + sideB + sideC;
    }

    // --- Classify the triangle by sides ---
    public String classify() {
        if (sideA == sideB && sideB == sideC) return "Equilateral";
        if (sideA == sideB || sideB == sideC || sideA == sideC) return "Isosceles";
        return "Scalene";
    }

    // --- Implementing Drawable ---
    @Override
    public void draw() {
        System.out.println("  Drawing a " + getColor() + " Triangle ("
                + classify() + ")");
        System.out.println("       /\\      ");
        System.out.println("      /  \\     ");
        System.out.println("     /    \\    ");
        System.out.println("    /______\\   ");
    }

    // --- Implementing Resizable ---
    @Override
    public void resize(double factor) {
        System.out.printf(
            "  Resizing Triangle sides: [%.2f, %.2f, %.2f] → [%.2f, %.2f, %.2f]%n",
            sideA, sideB, sideC,
            sideA * factor, sideB * factor, sideC * factor);
        this.sideA = sideA * factor;
        this.sideB = sideB * factor;
        this.sideC = sideC * factor;
    }

    @Override
    public String toString() {
        return super.toString() + ", sides=[" + sideA + "," + sideB + "," + sideC
                + "], type=" + classify();
    }
}

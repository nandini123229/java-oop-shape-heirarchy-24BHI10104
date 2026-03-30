
public interface Drawable {

    // Interface method — no body, must be implemented by the class
    void draw();

    // Default method (Java 8+) — provides a base implementation
    // Classes can override this or use it as-is
    default void drawWithBorder() {
        System.out.println("  [Drawing with border]");
        draw();
        System.out.println("  [Border complete]");
    }
}

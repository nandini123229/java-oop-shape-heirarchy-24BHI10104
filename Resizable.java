

public interface Resizable {

    // Scale the shape by a given factor (e.g., 2.0 = double the size)
    void resize(double factor);

    // Returns a label describing the size category
    default String sizeCategory(double area) {
        if (area < 50)        return "Small";
        else if (area < 200)  return "Medium";
        else                  return "Large";
    }
}

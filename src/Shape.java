/**
 * Represents a geometric shape.
 * All shapes must be able to compute their area and perimeter,
 * and provide a human-readable description.
 */
public interface Shape {

    /**
     * Calculates the area of the shape.
     *
     * @return the area as a double
     */
    double area();

    /**
     * Calculates the perimeter of the shape.
     *
     * @return the perimeter as a double
     */
    double perimeter();

    /**
     * Returns a human-readable description of the shape.
     *
     * @return a descriptive string
     */
    String describe();
}

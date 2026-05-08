/**
 * Represents a circle shape defined by its radius.
 * Implements the {@link Shape} interface.
 */
public class Circle implements Shape {

    private final double radius;

    /**
     * Constructs a Circle with the given radius.
     *
     * @param radius the radius of the circle (must be positive)
     * @throws IllegalArgumentException if radius is not positive
     */
    public Circle(double radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive, got: " + radius);
        }
        this.radius = radius;
    }

    /**
     * Returns the radius of this circle.
     *
     * @return the radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Calculates the area of the circle (π × radius²).
     *
     * @return the area
     */
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    /**
     * Calculates the perimeter (circumference) of the circle (2 × π × radius).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    /**
     * Returns a human-readable description of this circle.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format("Circle [radius=%.2f, area=%.2f, perimeter=%.2f]", radius, area(), perimeter());
    }
}

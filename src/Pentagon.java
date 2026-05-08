/**
 * Represents a regular pentagon — a five-sided polygon with all sides and
 * interior angles equal. Implements the {@link Shape} interface.
 */
public class Pentagon implements Shape {

    private final double side;

    /**
     * Constructs a regular Pentagon with the given side length.
     *
     * @param side the length of each side (must be positive)
     * @throws IllegalArgumentException if side is not positive
     */
    public Pentagon(final double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side length must be positive, got: " + side);
        }
        this.side = side;
    }

    /**
     * Returns the side length of this pentagon.
     *
     * @return the side length
     */
    public double getSide() {
        return side;
    }

    /**
     * Calculates the area of the regular pentagon.
     *
     * <p>Formula: (side² × √(25 + 10√5)) / 4
     *
     * @return the area
     */
    @Override
    public double area() {
        return (side * side * Math.sqrt(25 + 10 * Math.sqrt(5))) / 4.0;
    }

    /**
     * Calculates the perimeter of the regular pentagon (5 × side).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return 5 * side;
    }

    /**
     * Returns a human-readable description of this pentagon.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format("Pentagon [side=%.2f, area=%.2f, perimeter=%.2f]", side, area(), perimeter());
    }
}

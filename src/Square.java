/**
 * Represents a square shape with equal sides.
 * Implements the {@link Shape} interface.
 */
public class Square implements Shape {

    private final double side;

    /**
     * Constructs a Square with the given side length.
     *
     * @param side the length of each side (must be positive)
     * @throws IllegalArgumentException if side is not positive
     */
    public Square(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Side length must be positive, got: " + side);
        }
        this.side = side;
    }

    /**
     * Returns the side length of this square.
     *
     * @return the side length
     */
    public double getSide() {
        return side;
    }

    /**
     * Calculates the area of the square (side²).
     *
     * @return the area
     */
    @Override
    public double area() {
        return side * side;
    }

    /**
     * Calculates the perimeter of the square (4 × side).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return 4 * side;
    }

    /**
     * Returns a human-readable description of this square.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format("Square [side=%.2f, area=%.2f, perimeter=%.2f]", side, area(), perimeter());
    }
}

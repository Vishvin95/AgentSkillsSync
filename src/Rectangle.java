/**
 * Represents a rectangle defined by its width and height.
 * Implements the {@link Shape} interface.
 */
public class Rectangle implements Shape {

    private final double width;
    private final double height;

    /**
     * Constructs a Rectangle with the given width and height.
     *
     * @param width  the width of the rectangle (must be positive)
     * @param height the height of the rectangle (must be positive)
     * @throws IllegalArgumentException if width or height is not positive
     */
    public Rectangle(final double width, final double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException(
                    String.format("Width and height must be positive, got: width=%.2f, height=%.2f",
                            width, height));
        }
        this.width = width;
        this.height = height;
    }

    /**
     * Returns the width of this rectangle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Returns the height of this rectangle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Calculates the area of the rectangle (width × height).
     *
     * @return the area
     */
    @Override
    public double area() {
        return width * height;
    }

    /**
     * Calculates the perimeter of the rectangle (2 × (width + height)).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    /**
     * Returns a human-readable description of this rectangle.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format("Rectangle [width=%.2f, height=%.2f, area=%.2f, perimeter=%.2f]",
                width, height, area(), perimeter());
    }
}

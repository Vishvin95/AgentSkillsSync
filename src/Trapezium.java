/**
 * Represents a trapezium — a quadrilateral with exactly one pair of parallel sides.
 * Implements the {@link Shape} interface.
 *
 * <p>The shape is defined by two parallel sides ({@code a} and {@code b}), two
 * non-parallel legs ({@code c} and {@code d}), and the perpendicular height ({@code h})
 * between the parallel sides.
 *
 * <p>Area is computed as: {@code (a + b) / 2 × h}<br>
 * Perimeter is computed as: {@code a + b + c + d}
 */
public class Trapezium implements Shape {

    private final double a; // first parallel side
    private final double b; // second parallel side
    private final double c; // first non-parallel leg
    private final double d; // second non-parallel leg
    private final double h; // perpendicular height between the two parallel sides

    /**
     * Constructs a Trapezium with the given parallel sides, legs, and height.
     *
     * @param a the first parallel side (must be positive)
     * @param b the second parallel side (must be positive)
     * @param c the first non-parallel leg (must be positive)
     * @param d the second non-parallel leg (must be positive)
     * @param h the perpendicular height between the parallel sides (must be positive
     *          and less than both legs)
     * @throws IllegalArgumentException if any value is not positive, or if the height
     *                                  is not less than both legs
     */
    public Trapezium(final double a, final double b, final double c, final double d, final double h) {
        if (a <= 0 || b <= 0 || c <= 0 || d <= 0 || h <= 0) {
            throw new IllegalArgumentException(
                    String.format("All dimensions must be positive, got: a=%.2f, b=%.2f, c=%.2f, d=%.2f, h=%.2f",
                            a, b, c, d, h));
        }
        if (h >= c || h >= d) {
            throw new IllegalArgumentException(
                    String.format("Height must be less than both legs, got: h=%.2f, c=%.2f, d=%.2f", h, c, d));
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.h = h;
    }

    /**
     * Returns the first parallel side of this trapezium.
     *
     * @return parallel side a
     */
    public double getA() {
        return a;
    }

    /**
     * Returns the second parallel side of this trapezium.
     *
     * @return parallel side b
     */
    public double getB() {
        return b;
    }

    /**
     * Returns the first non-parallel leg of this trapezium.
     *
     * @return leg c
     */
    public double getC() {
        return c;
    }

    /**
     * Returns the second non-parallel leg of this trapezium.
     *
     * @return leg d
     */
    public double getD() {
        return d;
    }

    /**
     * Returns the perpendicular height between the two parallel sides.
     *
     * @return the height
     */
    public double getH() {
        return h;
    }

    /**
     * Calculates the area of the trapezium.
     *
     * <p>Formula: {@code (a + b) / 2 × h}
     *
     * @return the area
     */
    @Override
    public double area() {
        return (a + b) / 2.0 * h;
    }

    /**
     * Calculates the perimeter of the trapezium (a + b + c + d).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return a + b + c + d;
    }

    /**
     * Returns a human-readable description of this trapezium.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format(
                "Trapezium [a=%.2f, b=%.2f, c=%.2f, d=%.2f, h=%.2f, area=%.2f, perimeter=%.2f]",
                a, b, c, d, h, area(), perimeter());
    }
}

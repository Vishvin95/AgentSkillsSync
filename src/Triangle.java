/**
 * Represents a triangle defined by three side lengths.
 * Implements the {@link Shape} interface.
 *
 * <p>Area is computed using Heron's formula. All three sides must be positive
 * and must satisfy the triangle inequality.
 */
public class Triangle implements Shape {

    private final double a;
    private final double b;
    private final double c;

    /**
     * Constructs a Triangle with the given three side lengths.
     *
     * @param a the first side length (must be positive)
     * @param b the second side length (must be positive)
     * @param c the third side length (must be positive)
     * @throws IllegalArgumentException if any side is not positive, or if the sides do not
     *                                  form a valid triangle
     */
    public Triangle(final double a, final double b, final double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException(
                    String.format("All sides must be positive, got: a=%.2f, b=%.2f, c=%.2f", a, b, c));
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException(
                    String.format("Sides do not form a valid triangle: a=%.2f, b=%.2f, c=%.2f", a, b, c));
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    /**
     * Returns the first side length of this triangle.
     *
     * @return side a
     */
    public double getA() {
        return a;
    }

    /**
     * Returns the second side length of this triangle.
     *
     * @return side b
     */
    public double getB() {
        return b;
    }

    /**
     * Returns the third side length of this triangle.
     *
     * @return side c
     */
    public double getC() {
        return c;
    }

    /**
     * Calculates the area of the triangle using Heron's formula.
     *
     * <p>s = (a + b + c) / 2 &nbsp;→&nbsp; area = √(s(s−a)(s−b)(s−c))
     *
     * @return the area
     */
    @Override
    public double area() {
        final double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    /**
     * Calculates the perimeter of the triangle (a + b + c).
     *
     * @return the perimeter
     */
    @Override
    public double perimeter() {
        return a + b + c;
    }

    /**
     * Returns a human-readable description of this triangle.
     *
     * @return description string
     */
    @Override
    public String describe() {
        return String.format("Triangle [a=%.2f, b=%.2f, c=%.2f, area=%.2f, perimeter=%.2f]",
                a, b, c, area(), perimeter());
    }
}

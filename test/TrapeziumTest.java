import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Trapezium}.
 */
class TrapeziumTest {

    private static final double DELTA = 1e-9;

    // -----------------------------------------------------------------------
    // Construction & validation
    // -----------------------------------------------------------------------

    @Nested
    class Construction {

        @Test
        void constructor_validDimensions_createsInstance() {
            final Trapezium t = new Trapezium(6.0, 4.0, 3.0, 3.0, 2.0);
            assertEquals(6.0, t.getA(), DELTA);
            assertEquals(4.0, t.getB(), DELTA);
            assertEquals(3.0, t.getC(), DELTA);
            assertEquals(3.0, t.getD(), DELTA);
            assertEquals(2.0, t.getH(), DELTA);
        }

        @ParameterizedTest(name = "a={0}, b={1}, c={2}, d={3}, h={4} should throw")
        @CsvSource({
            "0.0, 4.0, 3.0, 3.0, 2.0",   // zero a
            "-1.0, 4.0, 3.0, 3.0, 2.0",  // negative a
            "6.0, 0.0, 3.0, 3.0, 2.0",   // zero b
            "6.0, 4.0, 0.0, 3.0, 2.0",   // zero c
            "6.0, 4.0, 3.0, 0.0, 2.0",   // zero d
            "6.0, 4.0, 3.0, 3.0, 0.0"    // zero h
        })
        void constructor_nonPositiveDimension_throwsIllegalArgumentException(
                final double a, final double b, final double c, final double d, final double h) {
            assertThrows(IllegalArgumentException.class, () -> new Trapezium(a, b, c, d, h));
        }

        @Test
        void constructor_heightEqualToLegC_throwsIllegalArgumentException() {
            // h == c is not valid
            assertThrows(IllegalArgumentException.class, () -> new Trapezium(6.0, 4.0, 2.0, 3.0, 2.0));
        }

        @Test
        void constructor_heightEqualToLegD_throwsIllegalArgumentException() {
            // h == d is not valid
            assertThrows(IllegalArgumentException.class, () -> new Trapezium(6.0, 4.0, 3.0, 2.0, 2.0));
        }

        @Test
        void constructor_heightGreaterThanLeg_throwsIllegalArgumentException() {
            assertThrows(IllegalArgumentException.class, () -> new Trapezium(6.0, 4.0, 1.0, 3.0, 2.0));
        }
    }

    // -----------------------------------------------------------------------
    // area()
    // -----------------------------------------------------------------------

    @Nested
    class Area {

        @Test
        void area_symmetricTrapezium_returnsExpected() {
            // a=6, b=4, h=3 → area = (6+4)/2 * 3 = 15.0
            final Trapezium t = new Trapezium(6.0, 4.0, 4.0, 4.0, 3.0);
            assertEquals(15.0, t.area(), DELTA);
        }

        @Test
        void area_equalParallelSides_returnsRectangleArea() {
            // a=b=5, h=3 → area = 5 * 3 = 15.0 (effectively a rectangle)
            final Trapezium t = new Trapezium(5.0, 5.0, 4.0, 4.0, 3.0);
            assertEquals(15.0, t.area(), DELTA);
        }

        @Test
        void area_unitDimensions_returnsOne() {
            // a=1, b=1, c=2, d=2, h=0.5 → area = (1+1)/2 * 0.5 = 0.5
            final Trapezium t = new Trapezium(1.0, 1.0, 2.0, 2.0, 0.5);
            assertEquals(0.5, t.area(), DELTA);
        }
    }

    // -----------------------------------------------------------------------
    // perimeter()
    // -----------------------------------------------------------------------

    @Nested
    class Perimeter {

        @Test
        void perimeter_givenDimensions_returnsSumOfAllSides() {
            // a=6, b=4, c=3, d=3 → perimeter = 16.0
            final Trapezium t = new Trapezium(6.0, 4.0, 3.0, 3.0, 2.0);
            assertEquals(16.0, t.perimeter(), DELTA);
        }

        @Test
        void perimeter_asymmetricLegs_returnsCorrectSum() {
            final Trapezium t = new Trapezium(8.0, 5.0, 4.0, 6.0, 3.0);
            assertEquals(23.0, t.perimeter(), DELTA);
        }
    }

    // -----------------------------------------------------------------------
    // describe()
    // -----------------------------------------------------------------------

    @Nested
    class Describe {

        @Test
        void describe_returnsStringContainingAllDimensions() {
            final Trapezium t = new Trapezium(6.0, 4.0, 3.0, 3.0, 2.0);
            final String description = t.describe();
            assertTrue(description.contains("Trapezium"));
            assertTrue(description.contains("a=6.00"));
            assertTrue(description.contains("b=4.00"));
            assertTrue(description.contains("c=3.00"));
            assertTrue(description.contains("d=3.00"));
            assertTrue(description.contains("h=2.00"));
        }

        @Test
        void describe_containsAreaAndPerimeter() {
            final Trapezium t = new Trapezium(6.0, 4.0, 4.0, 4.0, 3.0);
            final String description = t.describe();
            assertTrue(description.contains("area=15.00"));
            assertTrue(description.contains("perimeter=18.00"));
        }
    }

    // -----------------------------------------------------------------------
    // Shape interface contract
    // -----------------------------------------------------------------------

    @Test
    void trapezium_implementsShapeInterface() {
        final Shape shape = new Trapezium(6.0, 4.0, 3.0, 3.0, 2.0);
        assertTrue(shape.area() > 0);
        assertTrue(shape.perimeter() > 0);
        assertNotNull(shape.describe());
    }
}

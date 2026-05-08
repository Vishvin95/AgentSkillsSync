import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Rectangle}.
 */
class RectangleTest {

    private static final double DELTA = 1e-9;

    @Nested
    class Construction {

        @Test
        void constructor_validDimensions_createsInstance() {
            final Rectangle rectangle = new Rectangle(4.0, 6.0);

            assertEquals(4.0, rectangle.getWidth(), DELTA);
            assertEquals(6.0, rectangle.getHeight(), DELTA);
        }

        @ParameterizedTest(name = "width={0}, height={1} should throw")
        @CsvSource({
                "0.0, 5.0",
                "5.0, 0.0",
                "-1.0, 5.0",
                "5.0, -1.0",
                "-2.0, -3.0"
        })
        void constructor_nonPositiveDimension_throwsIllegalArgumentException(final double width,
                                                                             final double height) {
            assertThrows(IllegalArgumentException.class, () -> new Rectangle(width, height));
        }
    }

    @Nested
    class Area {

        @Test
        void area_givenWidthAndHeight_returnsProduct() {
            final Rectangle rectangle = new Rectangle(5.0, 7.0);
            assertEquals(35.0, rectangle.area(), DELTA);
        }
    }

    @Nested
    class Perimeter {

        @Test
        void perimeter_givenWidthAndHeight_returnsSumOfAllSides() {
            final Rectangle rectangle = new Rectangle(5.0, 7.0);
            assertEquals(24.0, rectangle.perimeter(), DELTA);
        }
    }

    @Nested
    class Describe {

        @Test
        void describe_returnsStringContainingAllDimensions() {
            final Rectangle rectangle = new Rectangle(5.0, 7.0);
            final String description = rectangle.describe();

            assertTrue(description.contains("Rectangle"));
            assertTrue(description.contains("width=5.00"));
            assertTrue(description.contains("height=7.00"));
            assertTrue(description.contains("area=35.00"));
            assertTrue(description.contains("perimeter=24.00"));
        }
    }

    @Test
    void rectangle_implementsShapeInterface() {
        final Shape shape = new Rectangle(5.0, 7.0);
        assertTrue(shape.area() > 0);
        assertTrue(shape.perimeter() > 0);
        assertNotNull(shape.describe());
    }
}

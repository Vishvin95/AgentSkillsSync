# Class Documentation

## Trapezium

**Package:** *(default package)*

**Description:**
Represents a trapezium — a quadrilateral with exactly one pair of parallel sides, defined by
two parallel sides (`a`, `b`), two non-parallel legs (`c`, `d`), and the perpendicular height
(`h`) between the parallel sides.

**Extends / Implements:**
- `Shape` — fulfils the contract for `area()`, `perimeter()`, and `describe()`

**Methods:**

| Method Signature | Description |
|------------------|-------------|
| `Trapezium(double a, double b, double c, double d, double h)` | Constructs a trapezium; validates all dimensions are positive and height is less than both legs |
| `double getA()` | Returns the first parallel side |
| `double getB()` | Returns the second parallel side |
| `double getC()` | Returns the first non-parallel leg |
| `double getD()` | Returns the second non-parallel leg |
| `double getH()` | Returns the perpendicular height between the parallel sides |
| `double area()` | Calculates area using `(a + b) / 2 × h` |
| `double perimeter()` | Calculates perimeter as `a + b + c + d` |
| `String describe()` | Returns a formatted string with all dimensions, area, and perimeter |

## Rectangle

**Package:** *(default package)*

**Description:**
Represents a rectangle defined by its width and height.

**Extends / Implements:**
- `Shape` — fulfils the contract for `area()`, `perimeter()`, and `describe()`

**Methods:**

| Method Signature | Description |
|------------------|-------------|
| `Rectangle(double width, double height)` | Constructs a rectangle and validates both dimensions are positive |
| `double getWidth()` | Returns the rectangle width |
| `double getHeight()` | Returns the rectangle height |
| `double area()` | Calculates area as `width × height` |
| `double perimeter()` | Calculates perimeter as `2 × (width + height)` |
| `String describe()` | Returns a formatted string with width, height, area, and perimeter |

# Skill: Coding Style

## Purpose
Defines the preferred coding style and formatting conventions for this project.
Apply these rules consistently across all source files.

---

## General Rules

- **Indentation**: 4 spaces (no tabs)
- **Line length**: Max 120 characters
- **Trailing whitespace**: Never allowed
- **Blank lines**: One blank line between methods; two between top-level declarations
- **Braces**: Always use braces for `if`, `for`, `while` blocks — even single-line ones

## Naming Conventions

| Element        | Convention         | Example                  |
|----------------|--------------------|--------------------------|
| Class          | PascalCase         | `ShapeCalculator`        |
| Interface      | PascalCase         | `Shape`                  |
| Method         | camelCase          | `calculateArea()`        |
| Variable       | camelCase          | `sideLength`             |
| Constant       | UPPER_SNAKE_CASE   | `MAX_RETRIES`            |
| Package        | lowercase          | `com.example.shapes`     |

## Comments & Javadoc

- Every `public` class and method must have a Javadoc comment
- Use `//` for inline implementation notes, not `/* */`
- Avoid restating what the code does — explain *why* when non-obvious

## Example

```java
/**
 * Calculates the area of a rectangle.
 *
 * @param width  the width (must be positive)
 * @param height the height (must be positive)
 * @return the computed area
 */
public double calculateArea(double width, double height) {
    if (width <= 0 || height <= 0) {
        throw new IllegalArgumentException("Dimensions must be positive");
    }
    return width * height;
}
```

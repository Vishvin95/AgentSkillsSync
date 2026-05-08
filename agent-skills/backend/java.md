# Skill: Java Backend Development

## Purpose
Guidelines and best practices for writing Java code in this project.
Targets **Java 21+** features and idioms.

---

## Language Preferences

### Use `final` liberally
Mark fields, parameters, and local variables `final` when they are not reassigned.
This signals immutability intent and helps catch accidental re-assignment.

```java
// Preferred
public class Square implements Shape {
    private final double side;
}
```

### Prefer records for pure data carriers
When a class only holds data with no behaviour, prefer a `record`:

```java
// Instead of a verbose POJO
public record Point(double x, double y) {}
```

### Validation at construction time
Always validate inputs in constructors and factory methods — fail fast with a clear message:

```java
if (radius <= 0) {
    throw new IllegalArgumentException("Radius must be positive, got: " + radius);
}
```

### Avoid raw types
Always parameterise generics:

```java
// Bad
List list = new ArrayList();

// Good
List<Shape> shapes = new ArrayList<>();
```

---

## Design Patterns

| Pattern        | When to use                                              |
|----------------|----------------------------------------------------------|
| Interface       | Define contracts (e.g. `Shape`)                         |
| Factory Method  | Centralise object creation with validation               |
| Strategy        | Swap algorithms at runtime (e.g. area calculation)       |
| Builder         | Construct objects with many optional parameters          |

---

## Testing Standards

- Use **JUnit 5** (`@Test`, `@ParameterizedTest`, `@Nested`)
- One assertion concept per test method
- Name tests as: `methodName_scenario_expectedOutcome`
- Extend contract tests for shared interface behaviour

```java
@Test
void area_unitSquare_returnsOne() {
    assertEquals(1.0, new Square(1.0).area(), 1e-9);
}
```

---

## Common Pitfalls

| Pitfall                          | Fix                                              |
|----------------------------------|--------------------------------------------------|
| Comparing doubles with `==`      | Use `Math.abs(a - b) < DELTA` or JUnit's delta   |
| `NullPointerException` on return | Return `Optional<T>` or validate before return   |
| Mutable public fields            | Always use `private final` + getter              |
| Catching `Exception` broadly     | Catch the most specific exception type           |

# Skill: Class Documentation

## Purpose
Whenever a new class is created, automatically create or update the `ClassDocs.md`
file in the project root with a basic description of the class, the behaviour
(interface or superclass) it extends/implements, and the methods available on it.

---

## Trigger

Any time a **new class** is created in the project.

---

## Workflow

1. After writing the new class file, locate or create `ClassDocs.md` in the
   project root.

2. Add (or update) an entry for the new class using the template below.

3. Do **not** modify any other part of `ClassDocs.md` — append or update only
   the section that belongs to the new class.

---

## Entry Template

```markdown
## ClassName

**Package:** `com.example.package`

**Description:**
One or two sentences explaining what the class represents or does.

**Extends / Implements:**
- `SuperclassOrInterface` — brief note on the contract fulfilled

**Methods:**

| Method Signature | Description |
|------------------|-------------|
| `returnType methodName(paramType param)` | What it does |
```

---

## Rules

- One `##` section per class — if the class already has an entry, update it in place.
- Keep descriptions concise (1–2 sentences each).
- List every `public` method; omit private/package-private helpers.
- If the class does not extend or implement anything (other than `Object`), write
  `None` in the **Extends / Implements** section.
- Preserve existing entries for other classes unchanged.

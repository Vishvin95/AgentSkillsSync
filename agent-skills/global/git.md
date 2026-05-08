# Skill: Git Workflow

## Purpose
Defines the Git branching strategy, commit message format, and PR conventions for this project.

---

## Branch Naming

```
<type>/<jira-ticket>-<short-description>
```

| Type       | When to use                          |
|------------|--------------------------------------|
| `feature/` | New functionality                    |
| `fix/`     | Bug fix                              |
| `refactor/`| Code restructure, no behaviour change|
| `chore/`   | Tooling, deps, config changes        |
| `docs/`    | Documentation only                   |

**Examples**
```
feature/PROJ-123-add-circle-shape
fix/PROJ-456-area-calculation-rounding
```

---

## Commit Message Format

```
<type>(<scope>): <short summary>

[optional body — explain the why, not the what]

[optional footer — e.g. Closes PROJ-123]
```

- **Summary line**: max 72 chars, imperative mood ("add", not "added")
- **Scope**: optional, the affected module or layer (e.g. `shapes`, `api`, `tests`)

**Examples**
```
feat(shapes): add Circle and Square implementations

Implements the Shape interface with area(), perimeter(),
and describe() for both shapes. Includes input validation.

Closes PROJ-101
```

```
fix(shapes): reject zero and negative side lengths in Square
```

---

## Pull Request Checklist

Before opening a PR ensure:

- [ ] Branch is up to date with `main`
- [ ] All tests pass locally
- [ ] New code has corresponding unit tests
- [ ] No debug logs or commented-out code left behind
- [ ] PR description explains *what* changed and *why*

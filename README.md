# AgentSkillsSync — Agent Skills Guide

This project uses a structured **agent-skills** system to give every AI coding assistant (Wibey, Cursor, Copilot, Windsurf) the same project-specific rules and knowledge — defined once, synced everywhere.

---

## Table of Contents

1. [How It Works — The Big Picture](#how-it-works)
2. [Project Structure](#project-structure)
3. [First-Time Setup](#first-time-setup)
4. [Using the Skills After Setup](#using-the-skills-after-setup)
5. [Adding a New Skill — Step-by-Step](#adding-a-new-skill)
6. [Worked Example: Adding `class-docs.md`](#worked-example-adding-class-docsmd)
7. [Skill File Format Reference](#skill-file-format-reference)
8. [Natural Language Commands](#natural-language-commands)
9. [Supported Agents & Output Locations](#supported-agents--output-locations)

---

## How It Works

```
agent-skills/            ← single source of truth (committed to git)
    global/              ← rules that apply to the whole project
    backend/             ← rules for a specific layer / tech
    commands/            ← shared natural-language trigger phrases

          │
          │  just tell Wibey: "Run tool sync in the project"
          ▼

CLAUDE.md                          ← Wibey / Claude reads this
.cursor/rules/*.mdc                ← Cursor reads these
.github/copilot-instructions.md    ← GitHub Copilot reads this
.windsurf/rules/*.md               ← Windsurf reads these
.wibey/commands/*.md               ← Wibey slash-command triggers (local)
```

`agent-skills/` is the **only place you ever edit rules**.  
The sync script pushes those rules to every agent's native format in one command.  
The generated files are gitignored — only `agent-skills/` is committed.

---

## Project Structure

```
AgentSkillsSync/
├── agent-skills/                  # ✅ Source of truth — commit this
│   ├── global/
│   │   ├── class-docs.md          # When & how to update ClassDocs.md
│   │   ├── coding-style.md        # Indentation, naming, Javadoc rules
│   │   └── git.md                 # Branching, commit messages, PR checklist
│   ├── backend/
│   │   └── java.md                # Java 21+ idioms and testing standards
│   └── commands/
│       └── sync-skills.md         # "Sync the skills" trigger phrase
│
├── tools/
│   └── sync_agent_skills.py       # The sync script
│
├── ClassDocs.md                   # Auto-maintained class registry (by class-docs skill)
├── src/                           # Java source files
└── test/                          # JUnit test files
```

> **Generated (gitignored) — do not edit manually:**
> `CLAUDE.md`, `.cursor/`, `.windsurf/`, `.github/copilot-instructions.md`, `.wibey/`

---

## First-Time Setup

After cloning the repo, open Wibey and say:

> **"Run tool sync in the project"**

That's it. Wibey will locate `tools/sync_agent_skills.py`, run it, and report the results. The script will:

1. Read every `.md` file inside `agent-skills/` (grouped by subfolder)
2. Read every command from `agent-skills/commands/`
3. Generate config files for all supported agents
4. Install Wibey commands into `.wibey/commands/` locally

**Expected output:**

```
ℹ  Loaded 4 skill(s) from agent-skills/
–  global/class-docs.md
–  global/coding-style.md
–  global/git.md
–  backend/java.md
ℹ  Loaded 1 command(s) from agent-skills/commands/
–  commands/sync-skills.md

→ Claude (Anthropic / Wibey)
✔  wrote → CLAUDE.md

→ Cursor
✔  wrote → .cursor/rules/global-class-docs.mdc
...

→ GitHub Copilot
✔  wrote → .github/copilot-instructions.md

→ Windsurf (Codeium)
✔  wrote → .windsurf/rules/global-class-docs.md
...

→ Wibey Commands (.wibey/commands/)
✔  wrote → .wibey/commands/sync-skills.md

Done.
```

---

## Using the Skills After Setup

Once setup is done, you never need to open a terminal again. Just tell Wibey in plain English — any of these phrases work:

> **"Run tool sync in the project"**  
> **"Sync the skills"**  
> **"Sync agent skills"**

Wibey finds `tools/sync_agent_skills.py`, runs it, and reports every file written.

### Variations you can ask for

| What you want | What to say |
|---------------|-------------|
| Sync everything | "Sync the skills" |
| Preview only, no files written | "Do a dry-run of the skill sync" |
| Sync one agent only | "Sync skills for Cursor only" |
| See supported agents | "List the supported agents for the sync tool" |

---

## Adding a New Skill — Step-by-Step

Follow these 3 steps every time you want to add a new rule or guideline:

### Step 1 — Create the Markdown skill file

Choose the right subfolder inside `agent-skills/`:

| Subfolder | Use for |
|-----------|---------|
| `global/` | Rules that apply to the entire project (docs, git, style) |
| `backend/` | Rules specific to backend / server-side code |
| `commands/` | Natural language trigger phrases (not a regular skill — see below) |

Create your file:

```
agent-skills/<subfolder>/<skill-name>.md
```

Write the skill in plain Markdown. See [Skill File Format Reference](#skill-file-format-reference) for the recommended structure.

### Step 2 — Trigger the sync

Tell Wibey:

> **"Run tool sync in the project"**

The script picks up the new file automatically — no registration or configuration needed.

### Step 3 — Commit the skill file

```bash
git add agent-skills/<subfolder>/<skill-name>.md
git commit -m "docs(skills): add <skill-name> skill"
```

> Only `agent-skills/` is committed. The generated files (CLAUDE.md, .cursor/, etc.) stay gitignored — teammates regenerate them locally by telling Wibey **"Run tool sync in the project"** after pulling.

---

## Worked Example: Adding `class-docs.md`

Imagine `agent-skills/global/class-docs.md` does not exist yet, and you want to add a skill that tells every AI agent: *"whenever a new class is created, update `ClassDocs.md` in the project root."*

Here is the exact flow from scratch.

---

### 1. Decide where the skill belongs

This rule applies to the whole project (not just backend or frontend), so it goes in:

```
agent-skills/global/class-docs.md
```

---

### 2. Create the skill file

Create `agent-skills/global/class-docs.md` with this content:

```markdown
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

\`\`\`markdown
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
\`\`\`

---

## Rules

- One `##` section per class — if the class already has an entry, update it in place.
- Keep descriptions concise (1–2 sentences each).
- List every `public` method; omit private/package-private helpers.
- If the class does not extend or implement anything (other than `Object`), write
  `None` in the **Extends / Implements** section.
- Preserve existing entries for other classes unchanged.
```

---

### 3. Verify the file is in the right place

Your `agent-skills/` folder should now look like this:

```
agent-skills/
├── global/
│   ├── class-docs.md       ← new file you just created
│   ├── coding-style.md
│   └── git.md
├── backend/
│   └── java.md
└── commands/
    └── sync-skills.md
```

---

### 4. Trigger the sync

Tell Wibey:

> **"Run tool sync in the project"**

Wibey runs `tools/sync_agent_skills.py` and automatically picks up the new file. You will see it listed:

```
ℹ  Loaded 4 skill(s) from agent-skills/
–  global/class-docs.md        ← picked up automatically
–  global/coding-style.md
–  global/git.md
–  backend/java.md
...
✔  wrote → CLAUDE.md
✔  wrote → .cursor/rules/global-class-docs.mdc
✔  wrote → .github/copilot-instructions.md
✔  wrote → .windsurf/rules/global-class-docs.md
Done.
```

---

### 5. Verify the skill was injected

Open `CLAUDE.md` (or any other generated file) and confirm the `class-docs` skill section is present:

```
<!-- skill: class-docs -->
# Skill: Class Documentation
...
```

---

### 6. Test the skill in action

Now, in your AI agent session, create a new class — for example, `Circle.java`. The agent should automatically:

- Create or open `ClassDocs.md` in the project root
- Add a `## Circle` section with the correct template filled in
- Leave all existing entries untouched

---

### 7. Commit the new skill

```bash
git add agent-skills/global/class-docs.md
git commit -m "docs(skills): add class-docs skill for auto ClassDocs.md maintenance"
```

Teammates pull the change and tell Wibey **"Run tool sync in the project"** once to get the skill in their local agent configs.

---

## Skill File Format Reference

Each skill file is plain Markdown. Use this structure as a template:

```markdown
# Skill: <Human-Readable Name>

## Purpose
One or two sentences explaining what this skill does and why it exists.

---

## Trigger  (optional)
When should the AI apply this skill? A specific event, file type, or phrase.

---

## Workflow  (optional)
Numbered steps the AI should follow.

---

## Rules
- Bullet-point constraints the AI must always respect.
- Be specific — vague rules produce inconsistent behaviour.

## Examples  (optional)
Show a before/after or a code snippet to make the expected output unambiguous.
```

**Tips for writing effective skills:**
- Start with `# Skill: <Name>` — the first line becomes the description in Cursor's `.mdc` format
- Be prescriptive, not descriptive — say *"always use"* not *"you might want to"*
- Add a **Trigger** section when the skill should only apply in specific situations
- Keep each file focused on one concern — split broad rules into multiple files

---

## Natural Language Commands

Files inside `agent-skills/commands/` are **commands**, not skills. They define trigger phrases that any agent should recognise and act on immediately.

**Format:**

```markdown
---
name: command-name
description: Trigger phrase(s) — what the user will say to invoke this
---

# Command Title

## Workflow
Steps the agent should execute when triggered.
```

**How to add a new command:**

1. Create `agent-skills/commands/<command-name>.md`
2. Add the `name` and `description` frontmatter fields
3. Write the workflow steps in the body
4. Tell Wibey: **"Run tool sync in the project"**
5. Commit the file

The command is then available to all agents natively, and installed into `.wibey/commands/` for Wibey's slash-command system.

---

## Supported Agents & Output Locations

| Agent | Output path | Format |
|-------|-------------|--------|
| **Wibey / Claude** | `CLAUDE.md` | Single merged Markdown file |
| **Cursor** | `.cursor/rules/<category>-<skill>.mdc` | One `.mdc` per skill with frontmatter |
| **GitHub Copilot** | `.github/copilot-instructions.md` | Single merged Markdown file |
| **Windsurf** | `.windsurf/rules/<category>-<skill>.md` | One `.md` per skill |
| **Wibey Commands** | `.wibey/commands/<command>.md` | Installed locally for trigger support |

> All output paths are listed in `.gitignore`. Never edit them by hand — always edit `agent-skills/` and tell Wibey **"Run tool sync in the project"**.

---

*🌀 Magic applied with [Wibey JetBrains Plugin](https://wibey.walmart.com/code) 🪄*

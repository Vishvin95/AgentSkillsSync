#!/usr/bin/env python3
"""
sync_agent_skills.py
────────────────────
Reads all Markdown skill files from agent-skills/ and syncs them into
the native configuration format expected by each supported AI coding agent.
Also installs shared slash commands from agent-skills/commands/ into
.wibey/commands/ so every team member gets them after running this script.

Supported agents
────────────────
  claude    →  CLAUDE.md                        (single merged file)
  cursor    →  .cursor/rules/<skill>.mdc        (one .mdc per skill, with frontmatter)
  copilot   →  .github/copilot-instructions.md  (single merged file)
  windsurf  →  .windsurf/rules/<skill>.md       (one .md per skill)

Shared commands
───────────────
  agent-skills/commands/*.md  →  .wibey/commands/  (local only, gitignored)

Usage
─────
  # Sync all agents + install commands
  python tools/sync_agent_skills.py

  # Sync a single agent (still installs commands)
  python tools/sync_agent_skills.py --agent cursor

  # Preview what would be written (no files touched)
  python tools/sync_agent_skills.py --dry-run

  # List all supported agents
  python tools/sync_agent_skills.py --list
"""

import argparse
import re
import sys
import textwrap
from dataclasses import dataclass
from pathlib import Path
from typing import Callable

# ──────────────────────────────────────────────────────────────────────────────
# ANSI colours (no external deps)
# ──────────────────────────────────────────────────────────────────────────────

RESET  = "\033[0m"
BOLD   = "\033[1m"
DIM    = "\033[2m"
GREEN  = "\033[32m"
YELLOW = "\033[33m"
CYAN   = "\033[36m"
RED    = "\033[31m"
BLUE   = "\033[34m"

def ok(msg: str)    -> str: return f"{GREEN}✔{RESET}  {msg}"
def warn(msg: str)  -> str: return f"{YELLOW}⚠{RESET}  {msg}"
def info(msg: str)  -> str: return f"{CYAN}ℹ{RESET}  {msg}"
def err(msg: str)   -> str: return f"{RED}✖{RESET}  {msg}"
def skip(msg: str)  -> str: return f"{DIM}–{RESET}  {DIM}{msg}{RESET}"
def head(msg: str)  -> str: return f"\n{BOLD}{BLUE}{msg}{RESET}"
def dry(msg: str)   -> str: return f"{YELLOW}[dry-run]{RESET} {msg}"


# ──────────────────────────────────────────────────────────────────────────────
# Skill loading
# ──────────────────────────────────────────────────────────────────────────────

@dataclass
class Skill:
    """A single skill file discovered inside agent-skills/."""
    path: Path          # absolute path to the .md file
    category: str       # top-level folder name, e.g. "global", "backend"
    name: str           # stem of the file, e.g. "coding-style"
    content: str        # raw Markdown content


COMMANDS_SUBDIR = "commands"  # agent-skills/commands/ — excluded from skill sync


@dataclass
class Command:
    """A shared natural-language command parsed from agent-skills/commands/."""
    name: str           # e.g. "sync-skills"
    description: str    # full description / trigger phrase text from frontmatter
    body: str           # Markdown body (workflow steps) after the frontmatter


def _parse_frontmatter(text: str) -> tuple[dict[str, str], str]:
    """
    Extract YAML-like key: value frontmatter between --- delimiters.
    Returns (fields_dict, body_text). No external deps — simple line parsing.
    """
    lines = text.strip().splitlines()
    if not lines or lines[0].strip() != "---":
        return {}, text

    fields: dict[str, str] = {}
    end = 1
    for i, line in enumerate(lines[1:], start=1):
        if line.strip() == "---":
            end = i + 1
            break
        if ":" in line:
            key, _, val = line.partition(":")
            fields[key.strip()] = val.strip()

    body = "\n".join(lines[end:]).strip()
    return fields, body


def load_commands(skills_root: Path) -> list[Command]:
    """
    Parse all .md files in agent-skills/commands/ and return Command objects.
    """
    commands_dir = skills_root / COMMANDS_SUBDIR
    if not commands_dir.exists():
        return []

    commands: list[Command] = []
    for md_file in sorted(commands_dir.glob("*.md")):
        text = md_file.read_text(encoding="utf-8")
        fields, body = _parse_frontmatter(text)
        commands.append(Command(
            name=fields.get("name", md_file.stem),
            description=fields.get("description", ""),
            body=body,
        ))
    return commands


def _commands_block(commands: list[Command]) -> str:
    """
    Build a 'Natural Language Commands' Markdown section to embed in every
    agent's config so they all understand shared trigger phrases.
    """
    if not commands:
        return ""

    lines = [
        "\n## Natural Language Commands\n",
        "When the user's message matches any trigger below, "
        "execute the described action immediately — no confirmation needed.\n",
    ]
    for cmd in commands:
        lines.append(f"\n### `{cmd.name}`\n")
        lines.append(f"**Trigger:** {cmd.description}\n")
        if cmd.body:
            lines.append(cmd.body)
        lines.append("")

    return "\n".join(lines)


def load_skills(skills_root: Path) -> list[Skill]:
    """
    Recursively discover all .md files under *skills_root* and return
    them as a sorted list of Skill objects (sorted by category, then name).
    The commands/ subfolder is intentionally excluded — it is handled
    separately by sync_commands().
    """
    skills: list[Skill] = []

    if not skills_root.exists():
        print(err(f"agent-skills directory not found: {skills_root}"))
        sys.exit(1)

    for md_file in sorted(skills_root.rglob("*.md")):
        try:
            relative = md_file.relative_to(skills_root)
        except ValueError:
            continue

        parts = relative.parts
        category = parts[0] if len(parts) > 1 else "general"

        # Skip the commands/ subfolder — not a skill for agents
        if category == COMMANDS_SUBDIR:
            continue

        name    = md_file.stem
        content = md_file.read_text(encoding="utf-8").strip()

        skills.append(Skill(path=md_file, category=category, name=name, content=content))

    return skills


def sync_commands(skills_root: Path, project_root: Path, dry_run: bool) -> None:
    """
    Copy all .md files from agent-skills/commands/ into .wibey/commands/.
    The destination is gitignored so it stays local; the source is committed
    so every team member gets the commands by running this script once.
    """
    commands_src = skills_root / COMMANDS_SUBDIR
    commands_dst = project_root / ".wibey" / "commands"

    if not commands_src.exists():
        return  # no commands defined yet — silently skip

    command_files = sorted(commands_src.glob("*.md"))
    if not command_files:
        return

    print(head("→ Wibey Commands (.wibey/commands/)"))

    for src_file in command_files:
        dst_file = commands_dst / src_file.name
        content  = src_file.read_text(encoding="utf-8")
        _write_file(dst_file, content, dry_run)


# ──────────────────────────────────────────────────────────────────────────────
# Writer helpers
# ──────────────────────────────────────────────────────────────────────────────

HEADER_BANNER = """\
<!--
  AUTO-GENERATED — do not edit manually.
  Source: agent-skills/
  Script: tools/sync_agent_skills.py
-->
"""

def _write_file(path: Path, content: str, dry_run: bool) -> None:
    """Create parent dirs and write *content* to *path* (or just print if dry_run)."""
    if dry_run:
        print(dry(f"would write → {path}"))
        return
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(content, encoding="utf-8")
    print(ok(f"wrote → {path}"))


def _merged_markdown(skills: list[Skill], title: str) -> str:
    """
    Combine all skills into a single Markdown document, grouped by category.
    Used by agents that expect one flat file (Claude, Copilot).
    """
    sections: dict[str, list[Skill]] = {}
    for skill in skills:
        sections.setdefault(skill.category, []).append(skill)

    lines = [HEADER_BANNER, f"# {title}\n"]

    for category, cat_skills in sections.items():
        lines.append(f"\n## {category.capitalize()}\n")
        for skill in cat_skills:
            lines.append(f"\n<!-- skill: {skill.name} -->\n")
            lines.append(skill.content)
            lines.append("")   # blank line between skills

    return "\n".join(lines)


def _cursor_frontmatter(skill: Skill) -> str:
    """
    Wrap skill content in Cursor's .mdc format:
    https://docs.cursor.com/context/rules-for-ai
    """
    description = skill.content.splitlines()[0].lstrip("#").strip()
    return textwrap.dedent(f"""\
        ---
        description: {description}
        globs:
        alwaysApply: false
        ---

        {skill.content}
        """)


# ──────────────────────────────────────────────────────────────────────────────
# Per-agent writers
# ──────────────────────────────────────────────────────────────────────────────

CLAUDE_ONBOARDING = """\
## First-time Setup

After cloning this repo, run the sync script **once** to install shared agent
commands locally:

```bash
python3 tools/sync_agent_skills.py
```

After that, just say **"Sync the skills"** in any AI coding agent session
(Wibey, Cursor, Copilot, etc.) — the installed command handles everything
from that point on. No need to touch the script directly again.

> `agent-skills/` is the single source of truth for all guidelines and commands.
> The sync script distributes them to each agent's native format automatically.

"""


def write_claude(
    skills: list[Skill], commands: list[Command], project_root: Path, dry_run: bool
) -> None:
    """Merge all skills + commands into CLAUDE.md at the project root."""
    skills_content = _merged_markdown(skills, title="Project Skills & Guidelines")
    body = skills_content.replace(HEADER_BANNER, "")
    content = HEADER_BANNER + CLAUDE_ONBOARDING + body + _commands_block(commands)
    _write_file(project_root / "CLAUDE.md", content, dry_run)


def write_cursor(
    skills: list[Skill], commands: list[Command], project_root: Path, dry_run: bool
) -> None:
    """Write one .mdc file per skill + a commands.mdc into .cursor/rules/."""
    rules_dir = project_root / ".cursor" / "rules"
    for skill in skills:
        filename = f"{skill.category}-{skill.name}.mdc"
        _write_file(rules_dir / filename, _cursor_frontmatter(skill), dry_run)
    if commands:
        cmd_content = textwrap.dedent(f"""\
            ---
            description: Natural language commands — trigger phrases the agent should recognise and act on
            globs:
            alwaysApply: true
            ---

            {_commands_block(commands)}
            """)
        _write_file(rules_dir / "commands.mdc", cmd_content, dry_run)


def write_copilot(
    skills: list[Skill], commands: list[Command], project_root: Path, dry_run: bool
) -> None:
    """Merge all skills + commands into .github/copilot-instructions.md."""
    content = _merged_markdown(skills, title="Copilot Instructions")
    content += _commands_block(commands)
    _write_file(project_root / ".github" / "copilot-instructions.md", content, dry_run)


def write_windsurf(
    skills: list[Skill], commands: list[Command], project_root: Path, dry_run: bool
) -> None:
    """Write one .md file per skill + a commands.md into .windsurf/rules/."""
    rules_dir = project_root / ".windsurf" / "rules"
    for skill in skills:
        filename = f"{skill.category}-{skill.name}.md"
        _write_file(rules_dir / filename, skill.content, dry_run)
    if commands:
        _write_file(rules_dir / "commands.md", _commands_block(commands), dry_run)


# ──────────────────────────────────────────────────────────────────────────────
# Agent registry
# ──────────────────────────────────────────────────────────────────────────────

@dataclass
class AgentConfig:
    key: str
    label: str
    description: str
    output_summary: str
    writer: Callable[[list[Skill], list[Command], Path, bool], None]


AGENTS: dict[str, AgentConfig] = {
    "claude": AgentConfig(
        key="claude",
        label="Claude (Anthropic / Wibey)",
        description="Generates CLAUDE.md at the project root — a single merged guidelines file.",
        output_summary="CLAUDE.md",
        writer=write_claude,
    ),
    "cursor": AgentConfig(
        key="cursor",
        label="Cursor",
        description="Generates one .mdc rule file per skill + commands.mdc in .cursor/rules/.",
        output_summary=".cursor/rules/<category>-<skill>.mdc + commands.mdc",
        writer=write_cursor,
    ),
    "copilot": AgentConfig(
        key="copilot",
        label="GitHub Copilot",
        description="Generates .github/copilot-instructions.md as a single merged file.",
        output_summary=".github/copilot-instructions.md",
        writer=write_copilot,
    ),
    "windsurf": AgentConfig(
        key="windsurf",
        label="Windsurf (Codeium)",
        description="Generates one .md rule file per skill + commands.md in .windsurf/rules/.",
        output_summary=".windsurf/rules/<category>-<skill>.md + commands.md",
        writer=write_windsurf,
    ),
}


# ──────────────────────────────────────────────────────────────────────────────
# CLI
# ──────────────────────────────────────────────────────────────────────────────

def cmd_list() -> None:
    print(head("Supported agents"))
    for agent in AGENTS.values():
        print(f"\n  {BOLD}{agent.key:<12}{RESET} {agent.label}")
        print(f"  {DIM}{'':12} Output : {agent.output_summary}{RESET}")
        print(f"  {DIM}{'':12} {agent.description}{RESET}")
    print()


def cmd_sync(
    agent_keys: list[str],
    project_root: Path,
    skills_root: Path,
    dry_run: bool,
) -> None:
    if dry_run:
        print(warn("Dry-run mode — no files will be written.\n"))

    # Load skills and commands once
    skills   = load_skills(skills_root)
    commands = load_commands(skills_root)

    if not skills:
        print(warn("No skill files found in agent-skills/. Nothing to sync."))
        return

    print(info(f"Loaded {len(skills)} skill(s) from {skills_root.relative_to(project_root)}/"))
    for s in skills:
        print(skip(f"{s.category}/{s.name}.md"))

    if commands:
        print(info(f"Loaded {len(commands)} command(s) from agent-skills/commands/"))
        for c in commands:
            print(skip(f"commands/{c.name}.md"))

    for key in agent_keys:
        agent = AGENTS[key]
        print(head(f"→ {agent.label}"))
        agent.writer(skills, commands, project_root, dry_run)

    # Install commands into .wibey/commands/ for Wibey-native trigger support
    sync_commands(skills_root, project_root, dry_run)

    print(f"\n{BOLD}Done.{RESET}" if not dry_run else f"\n{BOLD}Dry-run complete — no files written.{RESET}")


def main() -> None:
    parser = argparse.ArgumentParser(
        prog="sync_agent_skills",
        description="Sync agent-skills/ to AI agent configuration formats.",
        formatter_class=argparse.RawDescriptionHelpFormatter,
        epilog=textwrap.dedent("""\
            Examples:
              python tools/sync_agent_skills.py
              python tools/sync_agent_skills.py --agent cursor
              python tools/sync_agent_skills.py --dry-run
              python tools/sync_agent_skills.py --list
        """),
    )
    parser.add_argument(
        "--agent", "-a",
        metavar="NAME",
        help=f"Sync only this agent. Choices: {', '.join(AGENTS)}",
    )
    parser.add_argument(
        "--dry-run", "-n",
        action="store_true",
        help="Preview what would be written without touching any files.",
    )
    parser.add_argument(
        "--list", "-l",
        action="store_true",
        help="List all supported agents and exit.",
    )

    args = parser.parse_args()

    # Resolve paths relative to this script's location (tools/)
    script_dir   = Path(__file__).resolve().parent
    project_root = script_dir.parent
    skills_root  = project_root / "agent-skills"

    if args.list:
        cmd_list()
        return

    if args.agent:
        if args.agent not in AGENTS:
            print(err(f"Unknown agent '{args.agent}'. Run --list to see supported agents."))
            sys.exit(1)
        agent_keys = [args.agent]
    else:
        agent_keys = list(AGENTS.keys())

    cmd_sync(agent_keys, project_root, skills_root, dry_run=args.dry_run)


if __name__ == "__main__":
    main()

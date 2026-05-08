---
name: sync-skills
description: Sync the agent-skills/ folder to all AI agent configuration formats (Claude, Cursor, Copilot, Windsurf) by running the project's sync script. Use this when the user says "sync the skills", "sync skills", "sync agent skills", or any variation asking to propagate skill changes to agent config files.
---

# Sync Agent Skills

## Workflow

1. Verify that `tools/sync_agent_skills.py` exists in the current project root.
   - If it does not exist, tell the user: "No sync script found at tools/sync_agent_skills.py. Is this the right project?"
   - Stop if not found.

2. Run the sync script from the project root:
   ```
   python3 tools/sync_agent_skills.py
   ```

3. Report the results back to the user:
   - List every file that was written.
   - If any errors occurred, surface them clearly.
   - Confirm which agents were synced (Claude, Cursor, Copilot, Windsurf).

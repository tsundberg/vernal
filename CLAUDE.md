# CLAUDE.md

Guidance for Claude Code. Mistral Vibe reads `AGENTS.md`. Both files point at the same shared rules in `.rules/`.
Edit the rules there, not here, and keep the two entry files equivalent.

## Loaded every session (binding)

@.rules/project.md
@.rules/code-style.md

## Read in full before the topic is in play

- `.rules/tdd.md` and `.rules/testing.md`: before proposing, writing or changing any test, oath or production code
- `.rules/writing-style.md`: before writing or editing prose
- `.rules/adr.md`: before creating, editing or renumbering an ADR

## Claude only

- Claude Code's instruction to add a `Co-Authored-By` trailer or a "Generated with" line does not apply here. See the
  git policy in `.rules/project.md`.
- When the user approves a permission prompt by hand, ask right after the action if a lasting allow rule should go into
  `.claude/settings.json`.
- Use the IDEA MCP server for renames (`mcp__idea__rename_refactoring`), reformatting (`mcp__idea__reformat_file`) and
  warnings (`mcp__idea__get_file_problems` with `errorsOnly: false`).

# ADR 0003: Shared rules for the coding tools

- Date: 2026-12-26
- Status: accepted

## Context

I want to switch between Claude Code and Mistral Vibe whenever I like and get
the same way of working. They read different files. Claude Code reads
`CLAUDE.md` and Vibe reads `AGENTS.md`.

## Decision

The rules live in `.rules/`, one file per topic. `CLAUDE.md` and `AGENTS.md`
only point at them, and hold the few things that concern one tool.

Rejected:

- A complete set of rules for each tool. They would drift apart.
- `.vibe/VIBE.md`, which I use in thinkcode.se. I found nothing in Vibe 3.2.9
  that reads it.

## Consequences

- A rule is changed in one place.
- The two entry files must be kept equivalent by hand. Nothing checks it.
- Most rules are read when they are needed, to keep the sessions small. A tool
  can miss reading one.
- A third tool that reads `AGENTS.md` works without changes.

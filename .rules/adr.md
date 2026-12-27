# ADRs

Architecture Decision Records live in `docs/adr/`, one file per decision,
numbered sequentially and gapless: `0001-short-title.md`.

## When to write one

Write an ADR when a decision could be reversed independently of others and
costs real effort to reverse: language, framework, documentation tool,
project layout. Not for naming, formatting or other small choices.

## Format

- File: `docs/adr/NNNN-short-title.md`, next free number.
- Sections: Context, Decision, Consequences. Status and date at the top.
- Voice: first person, terse, plain sentences. No em dashes. Say what was
  decided and why, including what was considered and rejected.

## Habits

- Accepted ADRs are not edited. A new decision gets a new ADR that
  supersedes the old one. Ask the user before editing an accepted ADR.
- If a decision is dropped before it is adopted, delete its ADR and renumber
  so the list stays gapless.
- When an ADR is added, removed or renumbered, find and update every link
  that points at it. Find them mechanically, not from memory:
  `grep -rnE "[0-9]{4}-[a-z0-9-]+\.md" --include="*.md" .` from the repo root.
  Cause: a search for `docs/adr` missed the link in `docs/yahoo-finance.md`.
- The README lists every ADR. Add, remove or renumber the entry in the same
  commit as the ADR.
- If a decision in conversation contradicts an existing ADR, stop and flag
  it. Do not quietly work around it.

## Agent help

- When the user makes a decision that qualifies, offer to write the ADR:
  "want an ADR for this?" Draft it in the format above and present it for
  approval before saving.
- Draft in the user's voice: first person, short sentences, no em dashes.
- After adding, removing or renumbering an ADR, run the grep above, fix the
  links it finds, and say what you changed.

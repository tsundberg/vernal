# ADR 0002: Varar oaths as the specification

- Date: 2026-12-26
- Status: accepted

## Context

The rules for what to buy and sell must be easy to read, and I must be able to
trust them with my own money. A description next to the code drifts away from
it, and nobody notices.

## Decision

The rules are written as oaths in `varar/`. Varar makes them executable and
checks that the code does what they say. A new behavior starts with an oath.
Unit tests cover the details.

Rejected:

- Only unit tests. They are hard to read as a description of the rules.
- A description in the README. It can't fail when the code changes.

## Consequences

- The step definitions only translate between the oath and the production code.
  If they calculate anything, the oath tests the test.
- Varar ignores text that no step matches. An oath can look tested without being
  tested, so I want to see each one fail before I trust it.
- `varar.lock` is committed, and its diff is read after each change to an oath.
- Surefire must be 3.5.4 or later. Version 3.5.3 gave a green build when an oath
  was false.
- Varar is young, and its API can change. It is pinned to 0.10.1 in `pom.xml`.

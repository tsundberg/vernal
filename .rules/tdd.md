# TDD Workflow

Test first, one small step at a time, with the user in the loop. The oaths in `varar/` specify behavior and come first.
Unit tests cover the details. How a test is written is in `testing.md`.

## The loop

1. **List.** Propose the planned tests: a name and one line each, observable behavior only, no class or method names.
   Include existing behavior that must not break, negative cases and edge cases. Mark the commit points. Wait for
   approval.
2. **Propose.** Show one complete test, why it is needed, and the predicted red: where it fails, expected and actual.
   Open with its place: `Test 4 of 9. Commit point after test 5.` Wait for approval.
3. **Red.** Write the test, run it, and report where, expected and actual. Compare with the prediction. Stop and wait
   for the user to confirm the failure.
4. **Green.** Write the simplest code that passes. Run all tests.
5. **Refactor.** Clean up what this cycle touched, tests included. Say "nothing to refactor" if that is the case.
6. **Revise the list.** Strike what became redundant, add what the code revealed, pick the smallest next step. Say "list
   unchanged" if nothing moved. A changed list needs approval.

Never propose, write or run a new test while another one is red. Never show more than one complete test in a message.

## Approval

- Test code, step definitions and oaths need approval before they are written or changed. Renaming, extracting helpers
  and formatting do not.
- Production code that follows from an approved test needs no approval. Do not walk through it.

## Red

- Red happens at the assertion. A compile error or a crash in the setup is a draft: add the least scaffolding that lets
  the test reach its assertion, and run it again.
- Stubs throw `RuntimeException("not yet implemented")` until the test reaches them. A red worth showing has a wrong
  value, not a crash, so let the code make a plausible attempt first.
- Pause at every red, also deliberate breaks and accidents. A red that differs from the prediction is not the red that
  was proposed: explain the difference and let the user judge.
- Never trust a test you have not seen fail. If it passes at once, ask why. If an earlier green wrote too much, remove
  that code and let the test demand it. Otherwise break the production code, confirm the red, and restore.
- A deliberate break is a mistake a developer could make: a dropped branch, a wrong comparison, a missing call. If only
  vandalism can break the test, drop the test.
- A guard test passes on write by design. Mark it as a guard in the list and name the break that will prove it.

## Green

- Write the most literal code that works. A constant is fine. Generalize when a second example forces it.
- Before writing a line, ask if the red test fails without it. If not, the line belongs to a later test.
- Simple refers to the logic. `code-style.md` applies from the first green, value objects included.
- Never delete, loosen or comment out an assertion to reach green, and never change an expected value to what the code
  produced. A wrong assertion is a test change: stop, say why, and get it approved.

## Refactor

- Start on green, end on green, and run the tests between the steps.
- Change production code or tests, never both in one step.
- After a test refactoring beyond names and layout, break the production code once to prove that the test still works.
- Duplication is a hint, not a command. Each test must be readable on its own.
- Before a commit point, look through every touched file as a whole and fix what is worse than it should be. Include
  IDEA's weak warnings. Name anything left undone, and why.
- Every plan ends with a refactoring step.

## Where to begin

- Work from the outside in: the oath first, then unit tests for the parts it needs.
- A test lives with the smallest unit that owns the behavior. Edge cases belong in unit tests, not in the oath.
- A test that is hard to write is a design signal. Simplify the production code before enlarging the setup.

## Changing existing code

- Verify that passing tests cover the code before changing it. If none do, propose characterization tests first.
- Delete in a safe order: move the callers, build and test, remove, build and test again.

## Oaths

- Step definitions translate and nothing more: they build value objects, call production code and return what it
  answered. No calculation, no decisions, no parsing of Vernal's input. Logic there makes the oath test the test.
  Cause: the first `VernalSteps.java` held all the logic, and there was no production code.
- Bring the oaths in one example at a time. See each one fail on a wrong value before making it pass.
- Varar ignores text that no step matches, tables included. It reports a sentence that loses all its steps, but if only
  the sensor stops matching, the oath stays green and `varar.lock` is rewritten. After every change to an oath or a
  step, read `git diff varar.lock`, and see the oath fail on a wrong value again.
- Give every example in an oath concrete dates and amounts. "12 months ago" is a rule, "2026-04-20" is an example.
  Cause: a momentum example mentioned today's price, but its step ignored it.
- Write one sentence per line in an oath, however long it is. Varar treats a phrase that is split over two lines as
  ordinary text and says nothing. Cause: a wrong momentum in `prices.md` passed.
- `varar.lock` is committed. A removed line in its diff is an example that is no longer checked, and the build stays
  green when it goes. Every removed line needs the user's approval.
- Run `VARAR_UPDATE=1 ./mvnw test` only when the user has approved that an example becomes ordinary text, and only when
  it is the only one that fails. The flag accepts every broken example in all the oaths. Cause: a review removed one
  example on purpose, and the flag hid another that was broken by mistake.
- Keep surefire at 3.5.4 or later. Cause: 3.5.3 dropped the results of the oaths, so a false oath gave BUILD SUCCESS.

## At the end of the task

Give concrete steps for checking the result by hand: the command, the input and the expected output. If nothing is
visible to a user, say so.

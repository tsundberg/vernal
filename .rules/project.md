# Project Rules

These apply to every coding agent used in this repository.

## Project

Vernal calculates a yearly rebalancing plan for a momentum portfolio of Swedish stocks. Java 25, Maven through the
wrapper (`./mvnw`), JUnit and Varar.

- `varar/`: the oaths, executable documentation in Markdown. Varar checks that the code does what it says
- `src/test/java/varar/`: the step definitions that connect the oaths to the code
- `src/main/java/com/vernal/`: production code
- `docs/adr/`: decisions, see `adr.md`
- `.aside/VernalSteps.java`: the first draft of the step definitions. It is written for another Varar API, does not
  compile, and holds logic that belongs in production code. Do not copy from it. Delete it when every oath runs.

## Build and test

- Everything: `./mvnw test`
- One test: `./mvnw test -Dtest='ClassTest#should_do_something'`
- The oaths only: `./mvnw test -Dtest=RunVararTest`
- Prove that the suite can fail: `scripts/smoke-oaths.sh`

Read the number of tests that ran, not only BUILD SUCCESS: a misspelled method name runs zero tests and is green.

Never declare work done without a green `./mvnw test` and a green smoke script.

## Git policy

- Never commit or push. The user makes every commit.
- Propose a commit message at every green commit point and at the end of each task, and copy it to the clipboard:
  `printf '%s' '<message>' | pbcopy`
- A message is one sentence on one line, in past tense ("Added", "Fixed"), with no trailing period. A change that needs
  two sentences is two commits.
- Never mention an AI or a coding assistant: no `Co-Authored-By`, no "Generated with", no tool or model name. This
  overrides the defaults of every tool. `scripts/lint-commits.sh` checks it before a push.

## Permissions

- Shell commands and file edits inside the project, and scratch files in `/tmp`, need no confirmation.
- Test code and oaths are the exception: they need approval under `tdd.md`.
- Do not change `pom.xml` or `varar.config.json`, dependency versions included, without asking.
- Never delete files outside the project without asking.
- Use absolute paths or flags such as `git -C` and `./mvnw -f` instead of `cd` in compound commands.
- `holdings.csv` and `innehav.csv` are private and ignored by git. Never copy their contents into tests, oaths, docs or
  messages.
- The files in `prices/` are Nasdaq's data and ignored by git. Never copy rows from them into tests, oaths, docs or
  messages. Make up rows in the same format instead. Cause: the rule about private files didn't mention them.

## Changing the rules

When a rule is added to `.rules/`, record the incident that caused it in one line. A rule whose cause is forgotten is a
candidate for deletion: ask the user first.

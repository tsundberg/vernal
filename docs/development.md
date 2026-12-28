# Development

This page is for you who want to build or change Vernal. What the program does is described in the
[oaths](../varar/vernal.md).

## Getting started

You need a Java Development Kit, JDK, version 25. You don't need to install Maven. The wrapper, `mvnw`, downloads the
right version the first time you use it.

Check your Java version and run the tests from the project directory:

```sh
java -version
./mvnw test
```

Look at the number of tests and not only at `BUILD SUCCESS`. A build that didn't run any tests is also green.

Set up the Git hook once per clone:

```sh
git config core.hooksPath scripts/hooks
```

It checks the commit messages before each push. They should not mention any AI tool.

## Where things are

- `varar/` - the oaths
- `src/test/java/varar/` - the steps that connect the oaths to the code
- `src/main/java/com/vernal/` - the production code
- `docs/adr/` - the decisions and why I made them
- `.rules/` - the rules for how we work
- `.aside/` - an oath and an early draft that are waiting for their turn

## Working test first

Vernal is developed using Test-Driven Development, TDD. An oath describes the behavior, and unit tests take care of the
details. Write one test, see it fail for the right reason, make it pass and clean up. Then pick the next one. The
complete workflow is in [tdd.md](../.rules/tdd.md), and [testing.md](../.rules/testing.md) shows what a test should look
like.

Run a single unit test, or only the oaths:

```sh
./mvnw test -Dtest='ClassTest#should_do_something'
./mvnw test -Dtest=RunVararTest
```

## Working with the oaths

Varar connects a sentence in an oath to a step with the same wording. There are two things to watch out for.

A sentence without a matching step is ignored. It looks like a promise that Varar checks, but it isn't. Change a value
in the oath and see it fail before you trust it.

A sentence can also lose the step that checks the result and still pass. `varar.lock` is then rewritten without a
warning. Read `git diff varar.lock` each time you have changed an oath or a step, and commit the file together with the
change.

You can remove an example, or rewrite it so that no step matches, and the build is still green. The only trace is a line
that disappears from `varar.lock`. Look for removed lines in the diff and make sure that you meant to remove each one.

If an example is still in the oath but no step matches it any more, the build fails with a `DriftFailure`. That is
usually a mistake in a step, so fix the step. If the sentence should be ordinary text from now on, accept it with

```sh
VARAR_UPDATE=1 ./mvnw test
```

Be careful with this one. It accepts every broken example in all the oaths, not only the one you are working on. Run
`./mvnw test` first and check that yours is the only one that fails.

## Prices

The prices come from files that you download from Nasdaq. How to do it and what is in the files is described in
[nasdaq-files.md](nasdaq-files.md).

## Can the tests fail?

```sh
scripts/smoke-oaths.sh
```

The script copies the project to a temporary directory, breaks an oath and then the production code, and expects the
build to fail both times. The mistake it makes in the production code is defined at the top of the script. It has to be
updated when that code changes.

## Coding tools

I use Claude Code and Mistral Vibe, and they follow the same rules. Claude Code reads `CLAUDE.md` and Vibe reads
`AGENTS.md`. Both point at `.rules/`, so that is where a rule should be changed. Vibe only reads the settings in
`.vibe/` if you trust the directory when it asks.

## Upgrading

The versions of JUnit, AssertJ, Varar and the Maven plugins are defined in `pom.xml`, and the version of Maven in
`.mvn/wrapper/maven-wrapper.properties`. Upgrade one thing at a time and run both the tests and the smoke script
afterwards. Keep the Surefire plugin at 3.5.4 or later. With 3.5.3, the build was green when an oath was false.

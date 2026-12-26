# Code Style

## Structure

- One level of abstraction per method. Methods stay under 15 lines, 16 if a split would hurt. Tests are exempt.
- More than four parameters is a prompt to look for the concept they share, record components included.
- Always use braces, also for one-line `if` statements.
- No ternary operators, in tests either. Use `if` and `else`.
- Prefer positive conditions: `isEligible(stock)` over `!isExcluded(stock)`.
- No reflection in production code.
- At most 120 characters per line.

## Names

- No abbreviated identifiers.
- A class name does not repeat its package.
- Declare variables with the interface type: `List`, not `ArrayList`.

## No inline calls as arguments

Extract a named variable before passing it on. This applies to tests too.

```java
// Bad
plan.add(new SellOrder(holding.ticker(), holding.shares()));

// Good
Ticker ticker = holding.ticker();
Shares shares = holding.shares();
SellOrder sellOrder = new SellOrder(ticker, shares);
plan.add(sellOrder);
```

Exempt: calls inside a lambda, fluent chains such as `assertThat(actual).isEqualTo(expected)`, and calls with only
literals as arguments.

## Value objects

- Public methods take and return domain types such as `Ticker`, `Isin`, `Money` and `Shares`, never bare primitives,
  their boxed types, `String` or `BigDecimal`. The value objects themselves are where the bare types live.
- Domain records hold value objects, not bare types.
- Give each role its own type, also inside a calculation: `PriceOneMonthAgo`, not `Price`. Two parameters of the same
  type can be swapped without a compile error. Put the arithmetic in the value objects. Cause: `Momentum.between` took
  two `Price` and calculated with bare `BigDecimal`.
- Amounts and prices use `BigDecimal` inside, never `double` or `float`. State the rounding where it happens.

## Errors and output

- Never swallow an exception. Handle it, or wrap and rethrow it. Do not both log and rethrow.
- Methods without an implementation throw `RuntimeException("not yet implemented")`, never a plausible value.
- No `System.out` or `System.err` in production code, except in the one class that prints the plan for the user.
- Never log the user's holdings or amounts.

## Text and comments

- Use text blocks for long strings.
- A comment says why, in full. Issue numbers belong in the commit message.

## Warnings

The goal is zero IDEA warnings in the files a change touches, weak ones included. Fix the cause. Do not suppress a
warning without the user's approval. List false warnings with the reason.

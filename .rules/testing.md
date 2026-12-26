# Testing

How a test is written. The workflow is in `tdd.md`.

## Shape

```java
@Test
void should_buy_only_whole_shares() {
    Money price = new Money("292.50");
    Money shortfall = new Money("20000.00");
    Shares expected = new Shares(68);

    Shares actual = price.sharesFor(shortfall);

    assertThat(actual).isEqualTo(expected);
}
```

- Arrange, act and assert, separated by blank lines. The asserted value is named `actual`, never `result`.
- Names are `should_<behavior>`, in English, and say what can be observed, not which method is called.
- Test methods are package-private.
- One behavior per test. The name alone tells the reader what broke.
- No `if`, `switch`, ternary or loop in a test.
- Use `@ParameterizedTest` from the third case of the same shape. Cases that expect different shapes are separate tests.
- Only the setup this test needs. No shared `@BeforeEach` that some of the tests ignore.

## Assertions

- AssertJ, not JUnit's `assertEquals` or `assertThrows`.
- Every test asserts something observable. "It does not throw" is not an assertion.
- Work out the expected value by hand from the requirement. Never copy it from what the code produced. If that is hard,
  the example is too big. A characterization test is the exception: say that the value is observed.
- Check the message of an exception, not only its type:

```java
assertThatThrownBy(() ->
        new Isin("not valid")
    )
    .isInstanceOf(IllegalArgumentException.class)
    .hasMessageContaining("not valid");
```

- A value object that validates is tested with the full set of invalid values: `@NullAndEmptySource`, blanks, and each
  boundary.

## Test doubles

- No mocking framework. Use real objects.
- Fake only the thinnest class that talks to something outside Vernal, such as a source of stock prices. Write the fake
  by hand. It may stay for good.
- Never call Yahoo during development or in the build: not from a test, an oath, a script or the shell. Only the user
  calls it, by running Vernal. The class that talks to Yahoo takes a ticker and returns the answer as text, and nothing
  more. Replace it with a stub that returns a short, handwritten answer. Ask first if the real service must be checked.
- A stub for a Vernal class that does not exist yet is a stepping stone. The feature is not done while it remains.

## Edge cases to consider

Propose the relevant ones with every test list, and let the user pick.

- **Money:** rounding, a price of zero, a shortfall smaller than one share, a value exactly on the target
- **Ranking:** equal momentum at the cut-off, fewer than ten eligible stocks, negative momentum
- **Dates:** a weekend or holiday one or twelve months ago, a stock listed less than a year ago, a leap day
- **Holdings file:** missing, header only, blank lines, an unknown or repeated ticker, negative or fractional shares
- **Stock data:** a missing price, a stock split during the year, an ISIN that is missing or not Swedish
- **Running twice:** the same input gives the same plan

# Vernal

A calm, yearly momentum guide for Swedish equities.

Once a year, in the spring, I want to know which stocks to sell and which to buy. Vernal is the program that will tell
me. It ranks the Swedish companies in OMX Stockholm 30 by their return during the last year, dividends included, picks
the ten best and spreads the money equally between them. The result is a list of orders that I can place at my bank.
Then I leave the portfolio alone until next spring.

The method is called momentum investing. It is simple enough to do in a spreadsheet, but it is also easy to make a
mistake when you only do it once a year. I prefer a program with tests.

Vernal is not ready to use yet. The rules are written down, and I am implementing them one example at a time. I build it
for my own portfolio, so don't see it as financial advice.

## Documentation

- [The rebalancing plan](varar/vernal.md) - which stocks Vernal considers, how it ranks them and how it calculates what
  to buy and sell
- [Prices and dividends](varar/prices.md) - how Vernal finds the prices and adds the dividends

The documentation is written as oaths. An oath is an ordinary Markdown document that the code has promised to keep.
[Varar](https://varar.dev) makes the documentation executable and checks that the code does what it says. If the code
breaks an oath, the build fails. Only the examples that are implemented are checked so far. They are listed in
[varar.lock](varar.lock).

## Development

How to build, test and change Vernal is described in the [development guide](docs/development.md).

## Decisions

- [ADR 0001: Java and Maven](docs/adr/0001-java-and-maven.md)
- [ADR 0002: Varar oaths as the specification](docs/adr/0002-varar-oaths-as-the-specification.md)
- [ADR 0003: Shared rules for the coding tools](docs/adr/0003-shared-rules-for-the-coding-tools.md)
- [ADR 0004: Prices from Yahoo Finance](docs/adr/0004-prices-from-yahoo-finance.md), superseded by ADR 0005
- [ADR 0005: Prices from files I download](docs/adr/0005-prices-from-files.md)

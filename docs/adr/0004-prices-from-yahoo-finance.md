# ADR 0004: Prices from Yahoo Finance

- Date: 2026-12-26
- Status: superseded by [ADR 0005](0005-prices-from-files.md)

## Context

Vernal needs three closing prices for each stock, about 90 prices in total. I
don't want to look them up by hand each spring.

## Decision

Vernal fetches the prices from Yahoo Finance. If that doesn't work, it can read
them from a CSV file that I fill in myself.

The prices 1 and 12 months ago are found by calendar date. It is the last
closing price on or before the same date.

Rejected:

- Börsdata. It is Swedish and has an official API, but I would have to pay for a
  subscription that I use once a year. It is the first alternative if Yahoo
  stops working.
- EODHD. It covers Stockholm. I couldn't confirm that the free plan is enough.
- Marketstack. It has a free plan, but I couldn't confirm that it covers
  Stockholm.
- Stooq. It blocks programs from reading the prices.
- Counting 21 and 252 trading days. Stockholm has fewer than 252 trading days in
  a year, so the prices end up on the wrong dates.

## Consequences

- It is free and needs no account or key.
- It is not an official service. It can change or disappear without notice, and
  I may not find out until next spring.
- Yahoo answers in JSON and Java has no JSON parser, so Vernal needs a library.
- Only one small class knows about Yahoo. The tests use a fake and never call it.
- The details are in `docs/yahoo-finance.md`, and must be updated if Yahoo
  changes.

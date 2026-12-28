# ADR 0005: Prices from files I download

- Date: 2026-12-28
- Status: accepted
- Supersedes: ADR 0004

## Context

ADR 0004 says that Vernal fetches the prices from Yahoo Finance. Yahoo's terms
don't allow programs to collect data without permission, and there is no
exception for personal use. Nothing that calls Yahoo has been built yet.

## Decision

Vernal doesn't fetch anything. I download one CSV file for each stock from
Nasdaq's website, by hand, and Vernal reads the files.

I write the dividends in a file of my own, since Nasdaq's files don't have them.

The prices are still found by calendar date, as in ADR 0004.

Rejected:

- Yahoo Finance, because of the terms.
- Asking Yahoo for permission. I don't expect an answer.
- Fetching from Nasdaq with a program. It is probably not allowed either.
- Börsdata. It has an official API, but I would have to pay for a subscription
  that I use once a year.

## Consequences

- I download about 30 files each spring.
- I have to look up the dividends. If I miss one, the momentum is too low.
- Vernal needs no JSON library and no network.
- The files are Nasdaq's data. They are ignored by git and never copied into
  tests or oaths.
- The file doesn't say which stock it belongs to. Only its name does.

# Fetching prices from Yahoo Finance

Vernal needs three closing prices for each stock: the latest one, the one from 1 month ago and the one from 12 months
ago. One request to Yahoo Finance returns enough history for all three. Why I chose Yahoo is described in
[ADR 0004](adr/0004-prices-from-yahoo-finance.md).

This is not an official service and I haven't found any documentation from Yahoo. What you read here was checked against
the real service on 2026-12-26. If something stops working, start by comparing the answer with this page.

## The request

```text
GET https://query1.finance.yahoo.com/v8/finance/chart/VOLV-B.ST?range=2y&interval=1d&events=div
User-Agent: Vernal/0.1
```

- The ticker is the same as in the oaths. `.ST` means Stockholm.
- `range=2y` returned 500 trading days. It is more than we need, but it is one of the ranges that Yahoo says are valid.
- `interval=1d` gives one price per trading day.
- `events=div` asks for the dividends.
- No key and no login is needed.
- The `User-Agent` header is needed. Java's `HttpClient` was refused with status 429 when I didn't set it.

Wait 150 milliseconds between the requests. 27 requests in a row worked with that delay.

## The answer

The answer is JSON. This example only has three of the trading days and the fields that matter:

```json
{
  "chart": {
    "result": [
      {
        "meta": {
          "currency": "SEK",
          "symbol": "VOLV-B.ST",
          "exchangeTimezoneName": "Europe/Stockholm"
        },
        "timestamp": [1766476800, 1795420800, 1798012800],
        "indicators": {
          "quote": [
            {
              "close": [291.8999938964844, 321.0, 353.20001220703125]
            }
          ]
        }
      }
    ],
    "error": null
  }
}
```

The first timestamp belongs to the first closing price, and so on. A timestamp is the number of seconds since 1970 and
points at the opening of the exchange that day. Use the time zone Europe/Stockholm to get the date.

An unknown ticker gives status 404, `result` is `null` and `error` has a description.

## Finding the right prices

1. Pair each timestamp with its closing price.
2. Remove the pairs where the price is `null`. I haven't seen any, but a missing price must not be used as a price.
3. Round the prices to two decimals. 353.20001220703125 is 353.20.
4. Pick the prices by date:
   - today: the last price
   - 1 month ago: the last price on or before the same date one month earlier
   - 12 months ago: the last price on or before the same date twelve months earlier

These are the prices for Volvo B on 23 December 2026:

| Price | Date | Closing price (SEK) |
| :--- | :--- | ---: |
| 12 months ago | 2025-12-23 | 291.90 |
| 1 month ago | 2026-11-23 | 321.00 |
| Today | 2026-12-23 | 353.20 |

The momentum is 9.97 % on price alone. Volvo B paid 13.00 SEK in dividends between the first two dates, and with them it
is 14.42 %.

Don't count trading days instead of using dates. Stockholm had 249 trading days in 2025 and not the 252 you often see.
Counting 252 prices back gives other dates, and the momentum for the same stock becomes 6.39 % on price alone.

A stock without a price 12 months ago can't be ranked. Leave it out and tell the user why.

## Splits and dividends

The closing prices are adjusted for splits. Saab was split 4:1 in May 2024, and the prices before the split are already
divided by four. We don't have to do anything about it.

They are not adjusted for dividends. The dividends are in `events.dividends`, next to `indicators`. Each one has an
`amount` in SEK and a `date`, which is a timestamp like the ones for the prices:

```json
{
  "events": {
    "dividends": {
      "1775718000": {"amount": 13.0, "date": 1775718000}
    }
  }
}
```

Vernal adds them to the price. The rules are in [Prices and dividends](../varar/prices.md). Yahoo also has a series that
is adjusted for dividends, `adjclose`, and we don't use it.

## Not checked yet

- What the last price is while the exchange is open. Run Vernal after closing until we know.
- If the date of a dividend always is the first day a buyer doesn't get it. I have only looked at Volvo B.
- What the answer looks like for a stock without dividends.
- Yahoo's terms of use.

## Yahoo is only called when you run Vernal

Nothing calls Yahoo during development or in the build. The tests would be slow, they would fail when Yahoo is down, and
the prices change every day.

The code that talks to Yahoo is one small class. It takes a ticker and returns the answer as text, and does nothing
else. The tests replace it with a stub that returns a short, handwritten answer. Everything after that, reading the JSON
and picking the prices, is our own code and is tested for real.

The drawback is that a green build doesn't say anything about Yahoo. If they change the service, you will notice when
you run Vernal. That is why it must stop with a clear error message when it doesn't understand the answer.

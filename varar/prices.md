# Prices and dividends

Vernal needs to know how much a stock has given its owner during a year, except for the last month.
That is the change in price and the dividends.

## Finding the prices

The price 1 or 12 months ago is the last closing price on or before the same date.
The exchange is closed on weekends and holidays, so it may be a few days earlier.

`EXAMPLE.ST` has these closing prices:

| Date | Closing price (SEK) |
| :--- | ---: |
| 2026-04-17 | 199.00 |
| 2026-04-20 | 200.00 |
| 2027-03-19 | 210.00 |
| 2027-03-22 | 215.00 |
| 2027-04-20 | 220.00 |

On 2027-04-20, the price 12 months ago is 200.00 SEK, the price 1 month ago is 210.00 SEK and the price today is 220.00 SEK.
The price 1 month ago is from Friday 19 March, since 20 March is a Saturday.

## Adding the dividends

The dividends between the two prices are added to the price 1 month ago.
A dividend on the same day as the first price is not included, because the price has already dropped when the exchange opens that day.
A dividend on the same day as the last price is included, for the same reason.
The dividends keep all their decimals.

The stock has these dividends:

| Date | Dividend (SEK) |
| :--- | ---: |
| 2026-04-20 | 3.00 |
| 2026-05-05 | 6.00 |
| 2026-11-05 | 4.00 |
| 2027-04-08 | 5.00 |

With prices of 200.00 SEK and 210.00 SEK from 2026-04-20 to 2027-03-19, the dividends are 10.00 SEK and the momentum is 10.00 %.

A stock with the same prices and no dividends has a momentum of 5.00 %.

## Stocks that can't be ranked

A stock with its first closing price on 2026-09-01 is left out on 2027-04-20, with the message "No price 12 months ago".

## Reading a file from Nasdaq

The prices come from files that you download from Nasdaq, one for each stock.
A price can have more than two decimals, and a price can be missing.
Vernal rounds to two decimals and skips the days without a price.

The file for a stock has these rows:

```text
sep=;
Date;Bid;Ask;Opening price;High price;Low price;Closing price;Average price;Total volume;Turnover;Trades
2027-04-20;219.90;220.10;218.00;221.00;217.50;220.00;219.4125;"100100";"21,963,191.25";"1250"
2027-03-22;;;;;;;;;;
2027-03-19;209.90;210.10;208.00;211.00;207.50;209.996;209.5000;"80000";"16,760,000.00";950
```

The closing price on 2027-03-19 is 210.00 SEK and there is no closing price on 2027-03-22.

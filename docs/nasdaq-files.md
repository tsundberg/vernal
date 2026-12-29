# Downloading the prices from Nasdaq

Vernal needs three closing prices for each stock: the latest one, the one from 1 month ago and the one from 12 months
ago. You download them yourself, one file for each stock. Why I chose files is described in
[ADR 0005](adr/0005-prices-from-files.md).

Vernal can't read the files yet. This is what I know about them so far.

## Download the files

1. Open [Nasdaq's page for the European markets](https://www.nasdaq.com/european-market-activity) and search for the
   stock. Choose the one with prices in SEK. Telia, for example, is also listed in Helsinki, with prices in EUR.
2. Choose `5Y` above the chart. `1Y` may be too short, since Vernal can need a price from a few days before the date 12
   months ago.
3. Click `CSV` and put the file in the directory `prices/`. Keep the name of the file. It is the only thing that says
   which stock it is.

You don't need an account. Download all the files on the same day, after the exchange has closed.

Nasdaq's terms allow personal, non-commercial use. The files are theirs, so don't share them. Git ignores `prices/`.

## What is in a file

The prices in this example are made up:

```text
sep=;
Date;Bid;Ask;Opening price;High price;Low price;Closing price;Average price;Total volume;Turnover;Trades
2027-04-20;219.90;220.10;218.00;221.00;217.50;220.00;219.4125;"100100";"21,963,191.25";"1250"
2027-04-19;216.90;217.10;215.00;218.00;214.50;217.00;216.2000;"80000";"17,296,000.00";950
```

There is one row for each trading day, with the newest first. Vernal only needs `Date` and `Closing price`.

Numbers of 1000 or more have quotes, smaller ones don't.

The prices are adjusted for splits. Saab was split 4:1 in May 2024, and the prices before the split are already divided
by four.

## Dividends

The files don't have any dividends. You have to look them up and write them in a file of your own. Use the first day
when a buyer doesn't get the dividend, not the day when it is paid. If you miss one, the momentum is too low.

Write the amount in SEK. Some companies set their dividend in another currency. Hexagon's was EUR 0.14 in 2026. Use the
exchange rate from the first day without the dividend.

If the stock has been split after the dividend, divide the dividend in the same way as the prices. Saab paid 3.20 SEK in
April 2024, before the 4:1 split. Write 0.80 SEK.

How Vernal uses the dividends is described in [Prices and dividends](../varar/prices.md).

## Not checked yet

- If there is a row for today while the exchange is open, and what its closing price is.
- A stock that costs 1000 SEK or more. Its closing price probably has quotes.
- Other stocks than Volvo B and Saab B.

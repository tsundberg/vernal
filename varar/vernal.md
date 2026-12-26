# Vernal — Annual OMXS30 Momentum Rebalancer

Vernal calculates an annual spring rebalancing plan and generates a concrete buy and sell list for a passive 10-stock momentum portfolio.

## 1. Stock Universe and Tax Residency

Vernal selects candidates from the **OMX Stockholm 30** index, excluding companies domiciled outside Sweden (any ISIN not starting with `SE`) to avoid foreign withholding tax on dividends.

| Ticker | Company | ISIN | Eligible |
| :--- | :--- | :--- | :--- |
| VOLV-B.ST | Volvo B | SE0000115446 | yes |
| INVE-B.ST | Investor B | SE0015811963 | yes |
| ATCO-A.ST | Atlas Copco A | SE0017486889 | yes |
| AZN.ST | AstraZeneca | GB0009895292 | no |
| ABB.ST | ABB | CH0012221716 | no |
| NDA-SE.ST | Nordea Bank | FI4000297767 | no |

## 2. 12–1 Momentum Calculation

To avoid short-term mean-reversion pullbacks, momentum is measured as the percentage return, dividends included, from **12 months ago to 1 month ago**.
The price 1 or 12 months ago is the last closing price on or before the same calendar date.
How the prices are found and the dividends are added is described in [Prices and dividends](prices.md).
Today's price is used only to calculate share quantities and order amounts, never for ranking.

When the plan is made on 2027-04-20 and the price is 140.00 SEK, a stock with a closing price of 100.00 SEK on 2026-04-20 and 135.00 SEK on 2027-03-19 has a 12–1 momentum of 35.00 %.

When the plan is made on 2027-04-20 and the price is 250.00 SEK, a stock with a closing price of 200.00 SEK on 2026-04-20 and 220.00 SEK on 2027-03-19 has a 12–1 momentum of 10.00 %.

## 3. Portfolio Rebalancing Rules

At each annual review, all eligible Swedish OMXS30 stocks are ranked descending by 12–1 momentum and the **top 10 stocks** are selected.
Total capital is distributed equally across these 10 positions.

* **Sell rule:** Existing holdings that drop out of the top 10 are sold completely.
* **Buy and top-up rule:** New entrants to the top 10 are bought up to the target allocation.
  Existing holdings remaining in the top 10 are topped up if their current market value is below the target allocation.
* **Hold rule:** Existing holdings remaining in the top 10 whose current market value already equals or exceeds the target allocation are left untouched without trimming excess shares.
* **Rounding rule:** Share quantities to buy are always rounded down (`floor`) to whole shares so order costs never exceed available cash.

The current portfolio holds 100 shares of VOLV-B.ST priced at 300.00 SEK and 50 shares of ERIC-B.ST priced at 80.00 SEK, with a new cash deposit of 66000.00 SEK.
VOLV-B.ST remains in the top 10 while ERIC-B.ST drops out of the top 10.

The retained holdings value is 30000.00 SEK, the sell proceeds are 4000.00 SEK, the total portfolio value is 100000.00 SEK, and the target allocation per stock across 10 positions is 10000.00 SEK.

The sell list contains a sell order for 50 shares of ERIC-B.ST and the buy list contains no buy order for VOLV-B.ST.

## 4. Buy Order Quantity Calculation

For any stock eligible to be bought or topped up, the shortfall is calculated as `target allocation - current market value`.

| Current shares | Current price (SEK) | Target allocation (SEK) | Shares to buy | Order amount (SEK) |
| :--- | :--- | :--- | :--- | :--- |
| 0 | 292.50 | 10000.00 | 34 | 9945.00 |
| 30 | 150.00 | 10000.00 | 36 | 5400.00 |
| 80 | 300.00 | 10000.00 | 0 | 0.00 |
| 0 | 500.00 | 450.00 | 0 | 0.00 |

## 5. CSV Input Parsing

Vernal reads current holdings from a CSV file with columns `ticker` and `shares`.
If the file is missing or contains only the header row, Vernal treats the account as empty with 0.00 SEK in existing holdings.

Loading holdings from CSV:
```csv
ticker,shares
INVE-B.ST,50
SWED-A.ST,30
```

The loaded portfolio contains 50 shares of INVE-B.ST and 30 shares of SWED-A.ST.


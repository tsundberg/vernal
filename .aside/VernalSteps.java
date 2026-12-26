package varar;

import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public final class VernalSteps implements StepDefinitions<VernalSteps.Ctx> {

    public record Ctx(
            BigDecimal price12MonthsAgo,
            BigDecimal price1MonthAgo,
            BigDecimal priceToday,
            Map<String, Integer> holdings,
            Map<String, BigDecimal> prices,
            BigDecimal newDeposit,
            BigDecimal retainedValue,
            BigDecimal sellProceeds,
            BigDecimal totalValue,
            BigDecimal targetAllocation,
            Map<String, Integer> sellOrders,
            Map<String, Integer> buyOrders
    ) implements State {
        public Ctx {
            holdings = Map.copyOf(holdings);
            prices = Map.copyOf(prices);
            sellOrders = Map.copyOf(sellOrders);
            buyOrders = Map.copyOf(buyOrders);
        }
    }

    @Override
    public Ctx initialState() {
        return new Ctx(
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                Map.of(),
                Map.of(),
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                BigDecimal.ZERO,
                Map.of(),
                Map.of()
        );
    }

    @Override
    public void register(Steps<Ctx> s) {
        // Section 1: Stock Universe table
        s.table(
                "Ticker | Company | ISIN | Eligible",
                (ctx, row) -> {
                    String isin = row.get("ISIN");
                    boolean eligible = isin != null && isin.startsWith("SE");
                    row.assertCell("Eligible", eligible ? "yes" : "no");
                }
        );

        // Section 2: 12-1 Momentum actions and sensors
        s.action(
                "A stock with a closing price of {bigdecimal} SEK 12 months ago and {bigdecimal} SEK 1 month ago",
                (ctx, p12, p1) -> new Ctx(
                        p12, p1, p1,
                        ctx.holdings(), ctx.prices(), ctx.newDeposit(),
                        ctx.retainedValue(), ctx.sellProceeds(), ctx.totalValue(),
                        ctx.targetAllocation(), ctx.sellOrders(), ctx.buyOrders()
                )
        );

        s.action(
                "A stock with a closing price of {bigdecimal} SEK 12 months ago, {bigdecimal} SEK 1 month ago, and {bigdecimal} SEK today",
                (ctx, p12, p1, pToday) -> new Ctx(
                        p12, p1, pToday,
                        ctx.holdings(), ctx.prices(), ctx.newDeposit(),
                        ctx.retainedValue(), ctx.sellProceeds(), ctx.totalValue(),
                        ctx.targetAllocation(), ctx.sellOrders(), ctx.buyOrders()
                )
        );

        s.sensor(
                "has a 12–1 momentum of {bigdecimal} %",
                (ctx, expected) -> ctx.price1MonthAgo()
                        .subtract(ctx.price12MonthsAgo())
                        .divide(ctx.price12MonthsAgo(), 6, RoundingMode.HALF_UP)
                        .multiply(new BigDecimal("100"))
                        .setScale(2, RoundingMode.HALF_UP)
        );

        // Section 3: Portfolio Rebalancing actions and sensors
        s.action(
                "The current portfolio holds {int} shares of {word} priced at {bigdecimal} SEK and {int} shares of {word} priced at {bigdecimal} SEK, with a new cash deposit of {bigdecimal} SEK",
                (ctx, shares1, ticker1, price1, shares2, ticker2, price2, deposit) -> new Ctx(
                        ctx.price12MonthsAgo(), ctx.price1MonthAgo(), ctx.priceToday(),
                        Map.of(ticker1, shares1, ticker2, shares2),
                        Map.of(ticker1, price1, ticker2, price2),
                        deposit,
                        ctx.retainedValue(), ctx.sellProceeds(), ctx.totalValue(),
                        ctx.targetAllocation(), ctx.sellOrders(), ctx.buyOrders()
                )
        );

        s.action(
                "{word} remains in the top 10 while {word} drops out of the top 10",
                (ctx, keptTicker, droppedTicker) -> {
                    BigDecimal retained = ctx.prices().get(keptTicker)
                            .multiply(BigDecimal.valueOf(ctx.holdings().get(keptTicker)))
                            .setScale(2, RoundingMode.HALF_UP);
                    int droppedShares = ctx.holdings().get(droppedTicker);
                    BigDecimal proceeds = ctx.prices().get(droppedTicker)
                            .multiply(BigDecimal.valueOf(droppedShares))
                            .setScale(2, RoundingMode.HALF_UP);
                    BigDecimal total = retained.add(proceeds).add(ctx.newDeposit())
                            .setScale(2, RoundingMode.HALF_UP);
                    BigDecimal target = total.divide(BigDecimal.TEN, 2, RoundingMode.HALF_UP);

                    Map<String, Integer> sells = Map.of(droppedTicker, droppedShares);
                    Map<String, Integer> buys = new HashMap<>();
                    if (retained.compareTo(target) < 0) {
                        int qty = target.subtract(retained)
                                .divideToIntegralValue(ctx.prices().get(keptTicker))
                                .intValue();
                        if (qty > 0) {
                            buys.put(keptTicker, qty);
                        }
                    }

                    return new Ctx(
                            ctx.price12MonthsAgo(), ctx.price1MonthAgo(), ctx.priceToday(),
                            ctx.holdings(), ctx.prices(), ctx.newDeposit(),
                            retained, proceeds, total, target, sells, buys
                    );
                }
        );

        s.sensor("The retained holdings value is {bigdecimal} SEK", (ctx, expected) -> ctx.retainedValue());
        s.sensor("the sell proceeds are {bigdecimal} SEK", (ctx, expected) -> ctx.sellProceeds());
        s.sensor("the total portfolio value is {bigdecimal} SEK", (ctx, expected) -> ctx.totalValue());
        s.sensor("the target allocation per stock across 10 positions is {bigdecimal} SEK", (ctx, expected) -> ctx.targetAllocation());
        s.sensor("The sell list contains a sell order for {int} shares of {word}", (ctx, expectedQty, ticker) -> ctx.sellOrders().getOrDefault(ticker, 0));
        s.sensor("the buy list contains no buy order for {word}", (ctx, ticker) -> !ctx.buyOrders().containsKey(ticker));

        // Section 4: Buy Order Quantity table
        s.table(
                "Current shares | Current price (SEK) | Target allocation (SEK) | Shares to buy | Order amount (SEK)",
                (ctx, row) -> {
                    int currentShares = Integer.parseInt(row.get("Current shares"));
                    BigDecimal price = new BigDecimal(row.get("Current price (SEK)"));
                    BigDecimal target = new BigDecimal(row.get("Target allocation (SEK)"));

                    BigDecimal currentValue = price.multiply(BigDecimal.valueOf(currentShares));
                    BigDecimal shortfall = target.subtract(currentValue);
                    int sharesToBuy = shortfall.compareTo(BigDecimal.ZERO) > 0
                            ? shortfall.divideToIntegralValue(price).intValue()
                            : 0;
                    BigDecimal orderAmount = price.multiply(BigDecimal.valueOf(sharesToBuy))
                            .setScale(2, RoundingMode.HALF_UP);

                    row.assertCell("Shares to buy", String.valueOf(sharesToBuy));
                    row.assertCell("Order amount (SEK)", orderAmount.toPlainString());
                }
        );

        // Section 5: CSV Input Parsing doc string
        s.action(
                "Loading holdings from CSV:",
                (ctx, csvContent) -> {
                    Map<String, Integer> parsed = new HashMap<>();
                    String[] lines = csvContent.strip().split("\\R");
                    for (int i = 1; i < lines.length; i++) {
                        String line = lines[i].strip();
                        if (!line.isEmpty()) {
                            String[] parts = line.split(",");
                            parsed.put(parts[0].strip(), Integer.parseInt(parts[1].strip()));
                        }
                    }
                    return new Ctx(
                            ctx.price12MonthsAgo(), ctx.price1MonthAgo(), ctx.priceToday(),
                            parsed, ctx.prices(), ctx.newDeposit(),
                            ctx.retainedValue(), ctx.sellProceeds(), ctx.totalValue(),
                            ctx.targetAllocation(), ctx.sellOrders(), ctx.buyOrders()
                    );
                }
        );

        s.sensor(
                "The loaded portfolio contains {int} shares of {word} and {int} shares of {word}",
                (ctx, qty1, ticker1, qty2, ticker2) ->
                        ctx.holdings().getOrDefault(ticker1, 0) == qty1
                                && ctx.holdings().getOrDefault(ticker2, 0) == qty2
        );
    }
}


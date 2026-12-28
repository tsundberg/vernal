package varar;

import com.vernal.ClosingPrice;
import com.vernal.ClosingPrices;
import com.vernal.Price;
import com.vernal.Ticker;
import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

public final class PriceSteps implements StepDefinitions<PriceSteps.Context> {

    public record Context(ClosingPrices closingPrices,
                          LocalDate today) implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context(null, null));

        steps.param("ticker", Pattern.compile("[A-Z0-9-]+[.]ST"), groups -> new Ticker(groups[0]));

        steps.stimulus(
                "`{ticker}` has these closing prices:",
                (Context _, Ticker ticker, List<List<String>> table) -> {
                    List<ClosingPrice> all = table.stream().skip(1).map(PriceSteps::closingPrice).toList();
                    ClosingPrices closingPrices = new ClosingPrices(ticker, all);
                    return new Context(closingPrices, null);
                });

        steps.stimulus(
                "On {date}",
                (Context context, LocalDate today) -> {
                    ClosingPrices closingPrices = context.closingPrices();
                    Objects.requireNonNull(closingPrices, "no closing prices before this date");
                    return new Context(closingPrices, today);
                });

        steps.sensor(
                "the price 12 months ago is {bigdecimal} SEK",
                (Context context, BigDecimal _) ->
                        context.closingPrices().twelveMonthsBefore(context.today()).price().kronor());

        steps.sensor(
                "the price 1 month ago is {bigdecimal} SEK",
                (Context context, BigDecimal _) ->
                        context.closingPrices().oneMonthBefore(context.today()).price().kronor());

        steps.sensor(
                "the price today is {bigdecimal} SEK",
                (Context context, BigDecimal _) ->
                        context.closingPrices().on(context.today()).price().kronor());
    }

    private static ClosingPrice closingPrice(List<String> row) {
        LocalDate date = LocalDate.parse(row.get(0));
        BigDecimal kronor = new BigDecimal(row.get(1));
        Price price = new Price(kronor);
        return new ClosingPrice(date, price);
    }
}

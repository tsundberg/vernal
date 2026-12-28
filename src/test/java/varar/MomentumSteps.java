package varar;

import com.vernal.ClosingPrice;
import com.vernal.ClosingPrices;
import com.vernal.DividendsPaid;
import com.vernal.Momentum;
import com.vernal.Price;
import com.vernal.PriceOneMonthAgo;
import com.vernal.PriceTwelveMonthsAgo;
import com.vernal.Ticker;
import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public final class MomentumSteps implements StepDefinitions<MomentumSteps.Context> {

    private static final Ticker EXAMPLE = new Ticker("EXAMPLE.ST");

    public record Context(ClosingPrice today,
                          Momentum momentum) implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context(null, null));

        steps.stimulus(
                "When the plan is made on {date} and the price is {bigdecimal} SEK",
                (Context _, LocalDate date, BigDecimal kronor) -> new Context(closingPrice(date, kronor), null));

        steps.stimulus(
                "a stock with a closing price of {bigdecimal} SEK on {date} and {bigdecimal} SEK on {date}",
                (Context context, BigDecimal first, LocalDate firstDate, BigDecimal second, LocalDate secondDate) -> {
                    ClosingPrice start = closingPrice(firstDate, first);
                    ClosingPrice end = closingPrice(secondDate, second);
                    ClosingPrices closingPrices = new ClosingPrices(EXAMPLE, List.of(start, end, context.today()));
                    Momentum momentum = momentumOn(context.today().date(), closingPrices);
                    return new Context(context.today(), momentum);
                });

        steps.sensor(
                "has a 12–1 momentum of {bigdecimal} %",
                (Context context, BigDecimal _) -> context.momentum().percent().value());
    }

    private static ClosingPrice closingPrice(LocalDate date, BigDecimal kronor) {
        Price price = new Price(kronor);
        return new ClosingPrice(date, price);
    }

    private static Momentum momentumOn(LocalDate today, ClosingPrices closingPrices) {
        PriceTwelveMonthsAgo twelveMonthsAgo = closingPrices.twelveMonthsBefore(today);
        PriceOneMonthAgo oneMonthAgo = closingPrices.oneMonthBefore(today);
        return Momentum.between(twelveMonthsAgo, oneMonthAgo, DividendsPaid.NONE);
    }
}

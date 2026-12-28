package varar;

import com.vernal.ClosingPrice;
import com.vernal.Dividend;
import com.vernal.Dividends;
import com.vernal.DividendsPaid;
import com.vernal.Momentum;
import com.vernal.Money;
import com.vernal.Price;
import com.vernal.PriceOneMonthAgo;
import com.vernal.PriceTwelveMonthsAgo;
import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

public final class DividendSteps implements StepDefinitions<DividendSteps.Context> {

    public record Context(
            Dividends dividends,
            PriceTwelveMonthsAgo twelveMonthsAgo,
            PriceOneMonthAgo oneMonthAgo,
            DividendsPaid paid) implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context(null, null, null, null));

        steps.param("date", Pattern.compile("\\d{4}-\\d{2}-\\d{2}"), groups -> LocalDate.parse(groups[0]));

        steps.stimulus(
                "The stock has these dividends:",
                (Context _, List<List<String>> table) -> {
                    List<Dividend> all = table.stream().skip(1).map(DividendSteps::dividend).toList();
                    Dividends dividends = new Dividends(all);
                    return new Context(dividends, null, null, null);
                });

        steps.stimulus(
                "With prices of {bigdecimal} SEK and {bigdecimal} SEK from {date} to {date}",
                (Context context, BigDecimal start, BigDecimal end, LocalDate first, LocalDate last) -> {
                    Price firstPrice = new Price(start);
                    Price secondPrice = new Price(end);
                    ClosingPrice firstClosing = new ClosingPrice(first, firstPrice);
                    ClosingPrice lastClosing = new ClosingPrice(last, secondPrice);
                    PriceTwelveMonthsAgo twelveMonthsAgo = new PriceTwelveMonthsAgo(firstClosing);
                    PriceOneMonthAgo oneMonthAgo = new PriceOneMonthAgo(lastClosing);
                    DividendsPaid paid = context.dividends().between(twelveMonthsAgo, oneMonthAgo);
                    return new Context(context.dividends(), twelveMonthsAgo, oneMonthAgo, paid);
                });

        steps.stimulus(
                "A stock with the same prices and no dividends",
                (Context context) -> {
                    List<Dividend> none = List.of();
                    Dividends dividends = new Dividends(none);
                    PriceTwelveMonthsAgo twelveMonthsAgo = context.twelveMonthsAgo();
                    PriceOneMonthAgo oneMonthAgo = context.oneMonthAgo();
                    DividendsPaid paid = dividends.between(twelveMonthsAgo, oneMonthAgo);
                    return new Context(dividends, twelveMonthsAgo, oneMonthAgo, paid);
                });

        steps.sensor(
                "the dividends are {bigdecimal} SEK",
                (Context context, BigDecimal _) -> context.paid().amount().kronor());

        steps.sensor(
                "the momentum is {bigdecimal} %",
                (Context context, BigDecimal _) -> momentumOf(context).percent().value());

        steps.sensor(
                "has a momentum of {bigdecimal} %",
                (Context context, BigDecimal _) -> momentumOf(context).percent().value());
    }

    private static Momentum momentumOf(Context context) {
        PriceTwelveMonthsAgo twelveMonthsAgo = context.twelveMonthsAgo();
        PriceOneMonthAgo oneMonthAgo = context.oneMonthAgo();
        DividendsPaid paid = context.paid();
        return Momentum.between(twelveMonthsAgo, oneMonthAgo, paid);
    }

    private static Dividend dividend(List<String> row) {
        LocalDate date = LocalDate.parse(row.get(0));
        BigDecimal kronor = new BigDecimal(row.get(1));
        Money amount = new Money(kronor);
        return new Dividend(date, amount);
    }
}

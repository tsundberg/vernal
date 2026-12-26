package varar;

import com.vernal.Dividend;
import com.vernal.Dividends;
import com.vernal.Momentum;
import com.vernal.Money;
import com.vernal.Price;
import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.regex.Pattern;

public final class DividendSteps implements StepDefinitions<DividendSteps.Context> {

    public record Context(Dividends dividends, Price twelveMonthsAgo, Price oneMonthAgo, Money paid) implements State {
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
                    Money paid = context.dividends().between(first, last);
                    Price twelveMonthsAgo = new Price(start);
                    Price oneMonthAgo = new Price(end);
                    return new Context(context.dividends(), twelveMonthsAgo, oneMonthAgo, paid);
                });

        steps.stimulus(
                "A stock with the same prices and no dividends",
                (Context context) -> new Context(
                        context.dividends(), context.twelveMonthsAgo(), context.oneMonthAgo(), Money.ZERO));

        steps.sensor(
                "the dividends are {bigdecimal} SEK",
                (Context context, BigDecimal _) -> context.paid().kronor());

        steps.sensor(
                "the momentum is {bigdecimal} %",
                (Context context, BigDecimal _) -> momentumOf(context).percent());

        steps.sensor(
                "has a momentum of {bigdecimal} %",
                (Context context, BigDecimal _) -> momentumOf(context).percent());
    }

    private static Momentum momentumOf(Context context) {
        Price twelveMonthsAgo = context.twelveMonthsAgo();
        Price oneMonthAgo = context.oneMonthAgo();
        Money paid = context.paid();
        return Momentum.between(twelveMonthsAgo, oneMonthAgo, paid);
    }

    private static Dividend dividend(List<String> row) {
        LocalDate date = LocalDate.parse(row.get(0));
        BigDecimal kronor = new BigDecimal(row.get(1));
        Money amount = new Money(kronor);
        return new Dividend(date, amount);
    }
}

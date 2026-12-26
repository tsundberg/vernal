package varar;

import com.vernal.Momentum;
import com.vernal.Price;
import dev.varar.State;
import dev.varar.StepDefinitions;
import dev.varar.Steps;

import java.math.BigDecimal;

public final class MomentumSteps implements StepDefinitions<MomentumSteps.Context> {

    public record Context(Momentum momentum) implements State {
    }

    @Override
    public void register(Steps<Context> steps) {
        steps.state(() -> new Context(null));

        steps.stimulus(
                "A stock with a closing price of {bigdecimal} SEK 12 months ago and {bigdecimal} SEK 1 month ago",
                (Context _, BigDecimal first, BigDecimal second) -> momentumBetween(first, second));

        steps.stimulus(
                "A stock with a closing price of {bigdecimal} SEK 12 months ago, {bigdecimal} SEK 1 month ago, "
                        + "and {bigdecimal} SEK today",
                (Context _, BigDecimal first, BigDecimal second, BigDecimal _) -> momentumBetween(first, second));

        steps.sensor(
                "has a 12–1 momentum of {bigdecimal} %",
                (Context context, BigDecimal _) -> context.momentum().percent());
    }

    private static Context momentumBetween(BigDecimal first, BigDecimal second) {
        Price twelveMonthsAgo = new Price(first);
        Price oneMonthAgo = new Price(second);
        Momentum momentum = Momentum.between(twelveMonthsAgo, oneMonthAgo);
        return new Context(momentum);
    }
}

package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MomentumTest {

    @Test
    void should_round_half_a_hundredth_of_a_percent_up() {
        Price startPrice = new Price(new BigDecimal("800.00"));
        Price endPrice = new Price(new BigDecimal("801.00"));
        PriceTwelveMonthsAgo twelveMonthsAgo = new PriceTwelveMonthsAgo(startPrice);
        PriceOneMonthAgo oneMonthAgo = new PriceOneMonthAgo(endPrice);
        Percent roundedUp = new Percent(new BigDecimal("0.13"));
        Momentum expected = new Momentum(roundedUp);

        Momentum actual = Momentum.between(twelveMonthsAgo, oneMonthAgo, DividendsPaid.NONE);

        assertThat(actual).isEqualTo(expected);
    }
}

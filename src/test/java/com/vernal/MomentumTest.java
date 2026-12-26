package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class MomentumTest {

    @Test
    void should_round_half_a_hundredth_of_a_percent_up() {
        Price startPrice = new Price(new BigDecimal("800.00"));
        Price endPrice = new Price(new BigDecimal("801.00"));
        LocalDate startDate = LocalDate.of(2026, 4, 20);
        LocalDate endDate = LocalDate.of(2027, 3, 19);
        ClosingPrice startClosing = new ClosingPrice(startDate, startPrice);
        ClosingPrice endClosing = new ClosingPrice(endDate, endPrice);
        PriceTwelveMonthsAgo twelveMonthsAgo = new PriceTwelveMonthsAgo(startClosing);
        PriceOneMonthAgo oneMonthAgo = new PriceOneMonthAgo(endClosing);
        Percent roundedUp = new Percent(new BigDecimal("0.13"));
        Momentum expected = new Momentum(roundedUp);

        Momentum actual = Momentum.between(twelveMonthsAgo, oneMonthAgo, DividendsPaid.NONE);

        assertThat(actual).isEqualTo(expected);
    }
}

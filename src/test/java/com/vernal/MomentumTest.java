package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MomentumTest {

    @Test
    void should_round_half_a_hundredth_of_a_percent_up() {
        Price twelveMonthsAgo = new Price(new BigDecimal("800.00"));
        Price oneMonthAgo = new Price(new BigDecimal("801.00"));
        Momentum expected = new Momentum(new BigDecimal("0.13"));

        Momentum actual = Momentum.between(twelveMonthsAgo, oneMonthAgo);

        assertThat(actual).isEqualTo(expected);
    }
}

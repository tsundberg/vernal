package com.vernal;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PriceTest {

    @ParameterizedTest
    @ValueSource(strings = {"0.00", "-0.01", "-292.50"})
    void should_reject_a_price_of_zero_or_less(BigDecimal kronor) {
        assertThatThrownBy(() ->
                new Price(kronor)
            )
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("must be more than zero")
            .hasMessageContaining(kronor.toPlainString());
    }
}

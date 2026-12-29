package com.vernal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

class MoneyTest {

    @ParameterizedTest
    @CsvSource({
            "0, 0.00",
            "7, 7.00",
            "7.5, 7.50"
    })
    void should_have_at_least_two_decimals(BigDecimal kronor, BigDecimal expected) {
        Money money = new Money(kronor);

        BigDecimal actual = money.kronor();

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_drop_zeros_after_the_second_decimal() {
        BigDecimal kronor = new BigDecimal("10.000");
        BigDecimal expected = new BigDecimal("10.00");
        Money money = new Money(kronor);

        BigDecimal actual = money.kronor();

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_keep_all_decimals() {
        BigDecimal kronor = new BigDecimal("31.450327");
        Money money = new Money(kronor);

        BigDecimal actual = money.kronor();

        assertThat(actual).isEqualTo(kronor);
    }
}

package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DividendsTest {

    @Test
    void should_count_a_dividend_on_the_last_day() {
        LocalDate firstDay = LocalDate.of(2026, 4, 20);
        LocalDate lastDay = LocalDate.of(2027, 3, 19);
        Money amount = new Money(new BigDecimal("4.00"));
        Dividend dividend = new Dividend(lastDay, amount);
        List<Dividend> all = List.of(dividend);
        Dividends dividends = new Dividends(all);
        DividendsPaid expected = new DividendsPaid(amount);

        DividendsPaid actual = dividends.between(firstDay, lastDay);

        assertThat(actual).isEqualTo(expected);
    }
}

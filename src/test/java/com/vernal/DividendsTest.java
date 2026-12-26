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
        PriceTwelveMonthsAgo start = twelveMonthsAgo(firstDay);
        PriceOneMonthAgo end = oneMonthAgo(lastDay);
        Money amount = new Money(new BigDecimal("4.00"));
        Dividend dividend = new Dividend(lastDay, amount);
        List<Dividend> all = List.of(dividend);
        Dividends dividends = new Dividends(all);
        DividendsPaid expected = new DividendsPaid(amount);

        DividendsPaid actual = dividends.between(start, end);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_keep_all_decimals_of_a_dividend() {
        LocalDate firstDay = LocalDate.of(2026, 4, 20);
        LocalDate spring = LocalDate.of(2026, 5, 5);
        LocalDate autumn = LocalDate.of(2026, 11, 5);
        LocalDate lastDay = LocalDate.of(2027, 3, 19);
        PriceTwelveMonthsAgo start = twelveMonthsAgo(firstDay);
        PriceOneMonthAgo end = oneMonthAgo(lastDay);
        Money amount = new Money(new BigDecimal("31.450327"));
        Dividend springDividend = new Dividend(spring, amount);
        Dividend autumnDividend = new Dividend(autumn, amount);
        List<Dividend> all = List.of(springDividend, autumnDividend);
        Dividends dividends = new Dividends(all);
        Money sum = new Money(new BigDecimal("62.900654"));
        DividendsPaid expected = new DividendsPaid(sum);

        DividendsPaid actual = dividends.between(start, end);

        assertThat(actual).isEqualTo(expected);
    }

    private static PriceTwelveMonthsAgo twelveMonthsAgo(LocalDate date) {
        ClosingPrice closingPrice = closingPriceOn(date);
        return new PriceTwelveMonthsAgo(closingPrice);
    }

    private static PriceOneMonthAgo oneMonthAgo(LocalDate date) {
        ClosingPrice closingPrice = closingPriceOn(date);
        return new PriceOneMonthAgo(closingPrice);
    }

    private static ClosingPrice closingPriceOn(LocalDate date) {
        Price price = new Price(new BigDecimal("200.00"));
        return new ClosingPrice(date, price);
    }
}

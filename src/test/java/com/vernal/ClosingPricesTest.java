package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ClosingPricesTest {

    @Test
    void should_find_the_latest_price_when_the_prices_are_not_in_order() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate monday = LocalDate.of(2027, 4, 19);
        LocalDate tuesday = LocalDate.of(2027, 4, 20);
        Price mondayPrice = new Price(new BigDecimal("215.00"));
        Price tuesdayPrice = new Price(new BigDecimal("220.00"));
        ClosingPrice mondayClosing = new ClosingPrice(monday, mondayPrice);
        ClosingPrice tuesdayClosing = new ClosingPrice(tuesday, tuesdayPrice);
        List<ClosingPrice> newestFirst = List.of(tuesdayClosing, mondayClosing);
        ClosingPrices closingPrices = new ClosingPrices(ticker, newestFirst);
        PriceToday expected = new PriceToday(tuesdayPrice);

        PriceToday actual = closingPrices.on(tuesday);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_count_calendar_months_back_from_a_leap_day() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate leapDay = LocalDate.of(2028, 2, 29);
        LocalDate friday = LocalDate.of(2027, 2, 26);
        LocalDate monday = LocalDate.of(2027, 3, 1);
        Price fridayPrice = new Price(new BigDecimal("200.00"));
        Price mondayPrice = new Price(new BigDecimal("205.00"));
        ClosingPrice fridayClosing = new ClosingPrice(friday, fridayPrice);
        ClosingPrice mondayClosing = new ClosingPrice(monday, mondayPrice);
        List<ClosingPrice> all = List.of(fridayClosing, mondayClosing);
        ClosingPrices closingPrices = new ClosingPrices(ticker, all);
        PriceTwelveMonthsAgo expected = new PriceTwelveMonthsAgo(fridayClosing);

        PriceTwelveMonthsAgo actual = closingPrices.twelveMonthsBefore(leapDay);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_count_one_calendar_month_back_after_a_month_with_31_days() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate today = LocalDate.of(2027, 4, 22);
        LocalDate oneMonthAgo = LocalDate.of(2027, 3, 22);
        LocalDate thirtyDaysAgo = LocalDate.of(2027, 3, 23);
        Price monthPrice = new Price(new BigDecimal("210.00"));
        Price thirtyDaysPrice = new Price(new BigDecimal("215.00"));
        ClosingPrice monthClosing = new ClosingPrice(oneMonthAgo, monthPrice);
        ClosingPrice thirtyDaysClosing = new ClosingPrice(thirtyDaysAgo, thirtyDaysPrice);
        List<ClosingPrice> all = List.of(monthClosing, thirtyDaysClosing);
        ClosingPrices closingPrices = new ClosingPrices(ticker, all);
        PriceOneMonthAgo expected = new PriceOneMonthAgo(monthClosing);

        PriceOneMonthAgo actual = closingPrices.oneMonthBefore(today);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_count_one_calendar_month_back_after_february() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate today = LocalDate.of(2027, 3, 22);
        LocalDate oneMonthAgo = LocalDate.of(2027, 2, 22);
        LocalDate fridayBefore = LocalDate.of(2027, 2, 19);
        Price monthPrice = new Price(new BigDecimal("210.00"));
        Price fridayPrice = new Price(new BigDecimal("205.00"));
        ClosingPrice monthClosing = new ClosingPrice(oneMonthAgo, monthPrice);
        ClosingPrice fridayClosing = new ClosingPrice(fridayBefore, fridayPrice);
        List<ClosingPrice> all = List.of(fridayClosing, monthClosing);
        ClosingPrices closingPrices = new ClosingPrices(ticker, all);
        PriceOneMonthAgo expected = new PriceOneMonthAgo(monthClosing);

        PriceOneMonthAgo actual = closingPrices.oneMonthBefore(today);

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void should_reject_two_prices_for_the_same_date() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate friday = LocalDate.of(2027, 3, 19);
        LocalDate monday = LocalDate.of(2027, 3, 22);
        Price price = new Price(new BigDecimal("210.00"));
        Price otherPrice = new Price(new BigDecimal("215.00"));
        ClosingPrice fridayClosing = new ClosingPrice(friday, price);
        ClosingPrice mondayClosing = new ClosingPrice(monday, price);
        ClosingPrice otherFridayClosing = new ClosingPrice(friday, otherPrice);
        List<ClosingPrice> all = List.of(fridayClosing, mondayClosing, otherFridayClosing);

        assertThatThrownBy(() ->
                new ClosingPrices(ticker, all)
            )
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("more than one closing price")
            .hasMessageContaining("EXAMPLE.ST")
            .hasMessageContaining("2027-03-19");
    }

    @Test
    void should_reject_the_same_closing_price_twice() {
        Ticker ticker = new Ticker("EXAMPLE.ST");
        LocalDate friday = LocalDate.of(2027, 3, 19);
        Price price = new Price(new BigDecimal("210.00"));
        ClosingPrice closingPrice = new ClosingPrice(friday, price);
        List<ClosingPrice> all = List.of(closingPrice, closingPrice);

        assertThatThrownBy(() ->
                new ClosingPrices(ticker, all)
            )
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("more than one closing price")
            .hasMessageContaining("EXAMPLE.ST")
            .hasMessageContaining("2027-03-19");
    }
}

package com.vernal;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ClosingPricesTest {

    @Test
    void should_find_the_latest_price_when_the_prices_are_not_in_order() {
        LocalDate monday = LocalDate.of(2027, 4, 19);
        LocalDate tuesday = LocalDate.of(2027, 4, 20);
        Price mondayPrice = new Price(new BigDecimal("215.00"));
        Price tuesdayPrice = new Price(new BigDecimal("220.00"));
        ClosingPrice mondayClosing = new ClosingPrice(monday, mondayPrice);
        ClosingPrice tuesdayClosing = new ClosingPrice(tuesday, tuesdayPrice);
        List<ClosingPrice> newestFirst = List.of(tuesdayClosing, mondayClosing);
        ClosingPrices closingPrices = new ClosingPrices(newestFirst);
        PriceToday expected = new PriceToday(tuesdayPrice);

        PriceToday actual = closingPrices.on(tuesday);

        assertThat(actual).isEqualTo(expected);
    }
}

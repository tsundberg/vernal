package com.vernal;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PriceOneMonthAgo(ClosingPrice closingPrice) {

    public Price price() {
        return closingPrice.price();
    }

    LocalDate date() {
        return closingPrice.date();
    }

    public EndValue plus(DividendsPaid dividends) {
        BigDecimal paid = dividends.amount().kronor();
        BigDecimal sum = price().kronor().add(paid);
        Money amount = new Money(sum);
        return new EndValue(amount);
    }
}

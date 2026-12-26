package com.vernal;

import java.math.BigDecimal;

public record PriceOneMonthAgo(Price price) {

    public EndValue plus(DividendsPaid dividends) {
        BigDecimal paid = dividends.amount().kronor();
        BigDecimal sum = price.kronor().add(paid);
        Money amount = new Money(sum);
        return new EndValue(amount);
    }
}

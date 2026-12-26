package com.vernal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Change(Money amount) {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    public Percent of(PriceTwelveMonthsAgo start) {
        BigDecimal startKronor = start.price().kronor();
        BigDecimal value = amount.kronor().multiply(HUNDRED).divide(startKronor, 2, RoundingMode.HALF_UP);
        return new Percent(value);
    }
}

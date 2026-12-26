package com.vernal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Momentum(BigDecimal percent) {

    private static final BigDecimal HUNDRED = new BigDecimal("100");

    public static Momentum between(Price twelveMonthsAgo, Price oneMonthAgo) {
        BigDecimal start = twelveMonthsAgo.kronor();
        BigDecimal end = oneMonthAgo.kronor();
        BigDecimal change = end.subtract(start);
        BigDecimal percent = change.multiply(HUNDRED).divide(start, 2, RoundingMode.HALF_UP);
        return new Momentum(percent);
    }
}

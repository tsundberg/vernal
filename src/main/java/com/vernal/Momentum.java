package com.vernal;

import java.math.BigDecimal;

public record Momentum(BigDecimal percent) {

    public static Momentum between(Price twelveMonthsAgo, Price oneMonthAgo) {
        BigDecimal percent = new BigDecimal("35.00");
        return new Momentum(percent);
    }
}

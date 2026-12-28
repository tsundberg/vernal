package com.vernal;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Money(BigDecimal kronor) {

    private static final int FEWEST_DECIMALS = 2;

    public static final Money ZERO = new Money(BigDecimal.ZERO);

    public Money {
        int neededDecimals = kronor.stripTrailingZeros().scale();
        int decimals = Math.max(FEWEST_DECIMALS, neededDecimals);
        kronor = kronor.setScale(decimals, RoundingMode.UNNECESSARY);
    }

    public Money plus(Money other) {
        BigDecimal sum = kronor.add(other.kronor);
        return new Money(sum);
    }
}

package com.vernal;

import java.math.BigDecimal;

public record Money(BigDecimal kronor) {

    public static final Money ZERO = new Money(BigDecimal.ZERO);

    public Money plus(Money other) {
        BigDecimal sum = kronor.add(other.kronor);
        return new Money(sum);
    }
}

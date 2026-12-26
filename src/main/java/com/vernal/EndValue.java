package com.vernal;

import java.math.BigDecimal;

public record EndValue(Money amount) {

    public Change minus(PriceTwelveMonthsAgo start) {
        BigDecimal startKronor = start.price().kronor();
        BigDecimal difference = amount.kronor().subtract(startKronor);
        Money changed = new Money(difference);
        return new Change(changed);
    }
}

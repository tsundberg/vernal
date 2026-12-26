package com.vernal;

import java.math.BigDecimal;

public record Price(BigDecimal kronor) {

    public Price {
        if (kronor.signum() <= 0) {
            throw new IllegalArgumentException("A price must be more than zero, but was " + kronor.toPlainString());
        }
    }
}

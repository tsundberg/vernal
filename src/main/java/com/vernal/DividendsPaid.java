package com.vernal;

public record DividendsPaid(Money amount) {

    public static final DividendsPaid NONE = new DividendsPaid(Money.ZERO);
}

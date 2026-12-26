package com.vernal;

import java.time.LocalDate;

public record PriceTwelveMonthsAgo(ClosingPrice closingPrice) {

    public Price price() {
        return closingPrice.price();
    }

    LocalDate date() {
        return closingPrice.date();
    }
}

package com.vernal;

import java.time.LocalDate;
import java.util.List;

public record ClosingPrices(List<ClosingPrice> all) {

    public PriceTwelveMonthsAgo twelveMonthsBefore(LocalDate today) {
        LocalDate day = today.minusMonths(12);
        Price price = lastPriceOnOrBefore(day);
        return new PriceTwelveMonthsAgo(price);
    }

    public PriceOneMonthAgo oneMonthBefore(LocalDate today) {
        LocalDate day = today.minusMonths(1);
        Price price = lastPriceOnOrBefore(day);
        return new PriceOneMonthAgo(price);
    }

    public PriceToday on(LocalDate today) {
        Price price = lastPriceOnOrBefore(today);
        return new PriceToday(price);
    }

    private Price lastPriceOnOrBefore(LocalDate day) {
        return all.stream()
                .filter(closingPrice -> closingPrice.isOnOrBefore(day))
                .map(ClosingPrice::price)
                .reduce((_, later) -> later)
                .orElseThrow();
    }
}

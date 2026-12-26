package com.vernal;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

public record ClosingPrices(List<ClosingPrice> all) {

    public PriceTwelveMonthsAgo twelveMonthsBefore(LocalDate today) {
        LocalDate day = today.minusMonths(12);
        ClosingPrice closingPrice = lastOnOrBefore(day);
        return new PriceTwelveMonthsAgo(closingPrice);
    }

    public PriceOneMonthAgo oneMonthBefore(LocalDate today) {
        LocalDate day = today.minusMonths(1);
        ClosingPrice closingPrice = lastOnOrBefore(day);
        return new PriceOneMonthAgo(closingPrice);
    }

    public PriceToday on(LocalDate today) {
        ClosingPrice closingPrice = lastOnOrBefore(today);
        Price price = closingPrice.price();
        return new PriceToday(price);
    }

    private ClosingPrice lastOnOrBefore(LocalDate day) {
        Comparator<ClosingPrice> byDate = Comparator.comparing(ClosingPrice::date);
        return all.stream()
                .filter(closingPrice -> closingPrice.isOnOrBefore(day))
                .max(byDate)
                .orElseThrow();
    }
}

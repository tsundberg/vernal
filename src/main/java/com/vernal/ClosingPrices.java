package com.vernal;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public record ClosingPrices(Ticker ticker,
                            List<ClosingPrice> all) {

    public ClosingPrices {
        rejectRepeatedDates(ticker, all);
    }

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

    private static void rejectRepeatedDates(Ticker ticker, List<ClosingPrice> all) {
        Set<LocalDate> dates = new HashSet<>();
        for (ClosingPrice closingPrice : all) {
            LocalDate date = closingPrice.date();
            boolean isRepeated = !dates.add(date);
            if (isRepeated) {
                throw new IllegalArgumentException(
                        "There is more than one closing price for " + ticker.symbol() + " on " + date);
            }
        }
    }
}

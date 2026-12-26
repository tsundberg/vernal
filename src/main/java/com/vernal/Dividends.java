package com.vernal;

import java.util.List;

public record Dividends(List<Dividend> all) {

    public DividendsPaid between(PriceTwelveMonthsAgo start, PriceOneMonthAgo end) {
        Money sum = all.stream()
                .filter(dividend -> dividend.isAfter(start.date()))
                .filter(dividend -> dividend.isOnOrBefore(end.date()))
                .map(Dividend::amount)
                .reduce(Money.ZERO, Money::plus);
        return new DividendsPaid(sum);
    }
}

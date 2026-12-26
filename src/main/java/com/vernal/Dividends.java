package com.vernal;

import java.time.LocalDate;
import java.util.List;

public record Dividends(List<Dividend> all) {

    public DividendsPaid between(LocalDate first, LocalDate last) {
        Money sum = all.stream()
                .filter(dividend -> dividend.date().isAfter(first))
                .filter(dividend -> dividend.date().isBefore(last))
                .map(Dividend::amount)
                .reduce(Money.ZERO, Money::plus);
        return new DividendsPaid(sum);
    }
}

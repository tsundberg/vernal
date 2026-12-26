package com.vernal;

public record Momentum(Percent percent) {

    public static Momentum between(PriceTwelveMonthsAgo start, PriceOneMonthAgo end, DividendsPaid dividends) {
        EndValue endValue = end.plus(dividends);
        Change change = endValue.minus(start);
        Percent percent = change.of(start);
        return new Momentum(percent);
    }
}

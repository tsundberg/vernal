package com.vernal;

import java.time.LocalDate;

public record Dividend(LocalDate date,
                       Money amount) {

    boolean isAfter(LocalDate day) {
        return date.isAfter(day);
    }

    boolean isOnOrBefore(LocalDate day) {
        return !date.isAfter(day);
    }
}

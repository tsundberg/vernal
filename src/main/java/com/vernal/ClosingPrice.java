package com.vernal;

import java.time.LocalDate;

public record ClosingPrice(LocalDate date,
                           Price price) {

    boolean isOnOrBefore(LocalDate day) {
        return !date.isAfter(day);
    }
}

package com.vernal;

import java.time.LocalDate;

public record Dividend(LocalDate date,
                       Money amount) {
}

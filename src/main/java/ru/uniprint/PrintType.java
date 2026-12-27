package ru.uniprint;

import java.math.BigDecimal;

public enum PrintType {
    BW(5),
    COLOR(15),
    WIDE(50);

    private final BigDecimal rate;

    PrintType(int rublesPerPage) {
        rate = BigDecimal.valueOf(rublesPerPage);
    }

    BigDecimal cost(int pages) {
        return rate.multiply(BigDecimal.valueOf(pages));
    }
}

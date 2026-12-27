package ru.uniprint;

import java.math.BigDecimal;

public record PrintOrder(PrintType type, int pages, String customer,
                         boolean urgent, boolean delivery, BigDecimal total) {
}

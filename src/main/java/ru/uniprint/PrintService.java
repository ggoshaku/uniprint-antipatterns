package ru.uniprint;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PrintService {
    private static final BigDecimal STUDENT_DISCOUNT = new BigDecimal("0.10");
    private static final BigDecimal URGENT_FEE = BigDecimal.valueOf(100);
    private static final BigDecimal DELIVERY_FEE = BigDecimal.valueOf(200);

    private final List<PrintOrder> history;

    public PrintService() {
        this(new ArrayList<>());
    }

    PrintService(List<PrintOrder> history) {
        this.history = history;
    }

    public String submit(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {
        if (pages < 1 || pages > 500) {
            throw new IllegalArgumentException("Число страниц должно быть от 1 до 500");
        }
        if (type == null) {
            throw new IllegalArgumentException("Не указан тип печати");
        }
        PrintType printType = PrintType.valueOf(type);
        if (!"STAFF".equals(customer) && !"STUDENT".equals(customer)) {
            throw new IllegalArgumentException("Неизвестная категория: " + customer);
        }

        BigDecimal total = calculateTotal(printType, pages, customer, urgent, delivery);
        history.add(new PrintOrder(printType, pages, customer, urgent, delivery, total));
        return "OK:" + total;
    }

    private BigDecimal calculateTotal(PrintType type, int pages, String customer,
                                      boolean urgent, boolean delivery) {
        BigDecimal total = type.cost(pages);
        if (customer.equals("STUDENT")) {
            total = total.subtract(total.multiply(STUDENT_DISCOUNT));
        }
        if (urgent) {
            total = total.add(URGENT_FEE);
        }
        if (delivery) {
            total = total.add(DELIVERY_FEE);
        }
        return total.setScale(2);
    }

    public List<PrintOrder> history() {
        return List.copyOf(history);
    }

    public void clearHistory() {
        history.clear();
    }
}
